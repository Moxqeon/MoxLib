# MoxLib

MoxLib 是一个面向 **Minecraft 服务端**的双平台（Bukkit / Paper 与 BungeeCord）工具库与插件框架。
它以「高内聚、低耦合」为设计目标，将跨平台公共逻辑、平台特定实现、以及可插拔的功能模块彻底分离，
为上层业务插件提供统一、稳定、可复用的基础设施。

- **当前版本**：1.2.6
- **运行环境**：Java 21、Paper（及其分支）1.20.4+、BungeeCord 1.21-R0.4
- **作者**：Moxqeon
- **构建**：Gradle + Shadow（Manifold 注解处理）

---

## 设计理念

MoxLib 的核心难题是「一份代码，跑在两类完全不同的服务端上」。
为此它通过 **平台抽象 + 依赖倒置** 解耦：

```
              ┌──────────────────────────────┐
              │        MoxLib (核心入口)        │  ← 共享逻辑唯一入口，只依赖抽象
              │     implements PlatformPlugin  │
              └───────────────┬──────────────┘
                              │ getAccessor() 按平台分发
              ┌───────────────┴──────────────┐
              ▼                               ▼
   ┌──────────────────┐            ┌──────────────────┐
   │  MoxBukkit       │            │  MoxBungee       │  ← 平台实现，各自装配本平台模块
   │  (Paper 主类)     │            │  (Bungee 主类)    │
   └────────┬─────────┘            └────────┬─────────┘
            │  通过 module/bridge 双向通信   │
            └───────────────┬──────────────┘
                            ▼
              ┌──────────────────────────────┐
              │     Bridge (插件消息桥接)        │  ← 跨端通道，HMAC 签名校验
              └──────────────────────────────┘
```

- **高层不依赖低层**：`MoxLib` 只面向 `Platform` / `PlatformPlugin` 抽象编程，不直接 `import` 任何平台类。
- **平台实现集中收敛**：所有 Bukkit / Bungee 专属代码被限制在 `org.moxqeon.bukkit` 与 `org.moxqeon.bungee` 两个包内。
- **模块可插拔**：每个功能模块（计分板、持久化、脚本、线程……）都是独立的「管理器 + 实现」对，按需装配、互不引用。

---

## 模块总览

| 分层 | 包路径 | 职责 |
| --- | --- | --- |
| 平台抽象 | `org.moxqeon.platform` | 屏蔽 Bukkit / Bungee 差异的抽象层 |
| 核心入口 | `org.moxqeon.MoxLib` | 共享逻辑统一入口，装配 BridgeManager |
| Bukkit 主类 | `org.moxqeon.bukkit.MoxBukkit` | Paper 插件主类，装配 Bukkit 侧模块 |
| Bungee 主类 | `org.moxqeon.bungee.MoxBungee` | Bungee 插件主类，装配桥接监听器 |
| 跨端通信 | `org.moxqeon.module.bridge` | 基于插件消息通道的双向桥接 |
| Bukkit 功能模块 | `org.moxqeon.bukkit.module.*` | 计分板 / 持久化 / 脚本 / 线程 / 资源包 / 伤害 |
| Bukkit 通用 API | `org.moxqeon.bukkit.api.*` | 本地化 / 可序列化复合对象 / 注册表 |
| Bukkit 监听器 | `org.moxqeon.bukkit.listener` | 背包 / 物品 / 计分板生命周期监听 |
| 状态修复 | `org.moxqeon.bukkit.fix` | 玩家着地状态修复（基于 packetevents） |
| 自定义事件 | `org.moxqeon.bukkit.event` | 对外派发的业务事件 |
| 脚本引擎 | `org.moxqeon.module.script` | JavaScript 引擎桥接 |
| 网络 | `org.moxqeon.module.websocket` | WebSocket 客户端 |
| 通用工具 | `org.moxqeon.util` | MC 颜色格式化、字符宽度、字符串列表 |
| 扩展方法 | `extensions.**` | 基于 Manifold 的静态扩展方法 |

---

## 各模块详解

### 1. 平台抽象层 —— `org.moxqeon.platform`

对双平台差异做最小化抽象，使共享代码无需 `switch` 平台分支。

- **`Platform`**：平台枚举（`BUKKIT` / `BUNGEE`），以静态持有者记录当前运行平台，并提供 `check()` 运行期校验。
- **`PlatformPlugin`**：所有平台插件的统一契约，抽象出 `getDataFolder()`、`getConfigFile()`、`getLogger()`。
- **`PlatformPluginSupplier<P>`**：对平台插件实例的延迟访问抽象（继承 `Supplier<P>`），避免在未加载平台时触发类初始化。

> 设计要点：核心库只面向这三个类型编程，从而做到「共享逻辑零平台耦合」。

### 2. 核心入口 —— `org.moxqeon.MoxLib`

实现 `PlatformPlugin`，是所有平台共享逻辑的唯一装配点：

- 创建数据目录 `plugins/MoxLib`，首次加载时落盘 `config.yml`。
- 按平台（`BUKKIT` / `BUNGEE`）获取对应日志记录器。
- 初始化 `BridgeManager`（跨端通信入口）。
- 通过静态方法 `MoxLib.instance()` 对外提供全局单例。

### 3. 跨端桥接 —— `org.moxqeon.module.bridge`

通过 **Minecraft 插件消息通道** 在 Bukkit 服务端与 BungeeCord 代理之间收发结构化数据，并使用 **HMAC 签名**防止伪造。

- **`Bridge`**：抽象基类。定义 `sendPack(BridgePack)` 与 `registerChannel(channel, handler)`；提供反射式工厂 `createBridge(...)`，以及 `encodePack` / `decodePack` 的 HMAC 签名与验签逻辑（算法与密钥来自配置）。
- **`BridgePack`**：传输载荷，封装 `channel`、`data`、`timestamp`。
- **`BridgeManager`**：根据当前平台通过反射实例化对应的桥接实现。
- **`BridgeBukkit` / `BridgeBungee`**：平台实现。通道命名规范为 `bridge:<channel>`（小写字段）；Bukkit 侧借助在线玩家发送插件消息，Bungee 侧在 `PluginMessageEvent` 中验签后分发给已注册的通道处理器。

> 前置条件：Bukkit 端需在 `spigot.yml` 中开启 `settings.bungeecord: true`。

### 4. Bukkit 功能模块 —— `org.moxqeon.bukkit.module.*`

每个模块都是「管理器 + 实现对象」的自洽单元，彼此不互相依赖：

#### 4.1 计分板 `scoreboard`
- **`ScoreboardManager`**：以 `UUID` 为键维护每个玩家当前显示的计分板（线程安全 `ConcurrentHashMap`）。
- **`Scoreboard`**：基于 FastBoard 的侧栏封装，支持标题、多行内容的增量更新与显示 / 隐藏控制（最多 15 行）。

#### 4.2 持久化 `persistent`
对 `PersistentDataContainer` 数据类型的扩展，使任意对象可作为「方块 / 实体 / 玩家」的持久元数据存储：
- **`PersistentBoolean`**：布尔值以字节（0/1）存储（已弃用，MC 1.19.4 起官方支持）。
- **`PersistentJsonObject` / `PersistentJsonArray`**：JSON 对象 / 数组以 Base64 字符串存储。
- **`PersistentJsonType<T>`**：泛型基类，将任意对象序列化为 JSON 再 Base64 存储。
- **`SimplePersistentDataType<T>`**：基于 `StringSerializable` 的字符串化存储抽象。
- **`PersistentJsonTypeManager`**：按类注册与获取自定义 JSON 持久化类型。

#### 4.3 脚本 `script`
- **`JavaScriptEventExecutor`**：将 Bukkit 事件转发给 JavaScript 函数处理，支持优先级与 `ignoreCancelled`，并可一键向插件注册。

#### 4.4 线程 `thread`
- **`SimpleTaskManager`**：基于 `ThreadPoolExecutor` 的异步任务管理器，可从配置节读取线程池大小与保活时间，并提供 `waitForDone()` 等待全部任务完成。

#### 4.5 资源包 `resource`
- **`ResourcePack` / `ResourcePackMeta`**：描述资源包（压缩包容器 + 描述、格式版本、兼容范围）的数据模型。
- **`ResourcePackManager`**：预留的资源包管理入口（占位实现）。

#### 4.6 伤害 `damage`
- **`DamageManager`**：监听实体伤害事件，对低于浮点极小阈值（~1.4E-45）的伤害做统一处理。

### 5. Bukkit 通用 API —— `org.moxqeon.bukkit.api.*`

#### 5.1 本地化 `lang`
- **`Language`**：加载各插件的 `lang.yml`，基于 **MiniMessage** 将语言键解析为 Adventure `Component`；支持注册特殊文本转换器。
- **`ComponentTransformer`**：对本地化结果做自定义转换（占位符替换、动态渲染）的接口。
- **`JSComponentTransformer`**：由 JavaScript 函数驱动的转换器，实现脚本化文本渲染。

#### 5.2 上下文 `context`
- **`LanguageContext`**：本地化上下文（插件 + 语言键），实现统一的 `Context` 取值协议。
- **`PlayerContext`**：在语言上下文基础上附加玩家 `UUID` 占位符变量。

#### 5.3 可序列化复合对象 `compound`
- **`LocationCompound`**：在字符串与 `Location`（世界 + XYZ + pitch/yaw）之间双向序列化。
- **`PotionCompound`**：在字符串与 `PotionEffect`（类型 + 时长 + 等级 + 环境 + 粒子）之间双向序列化。

#### 5.4 注册表 `manager`
- **`Manager<T>` / `SimpleManager<T>`**：基于 `NamespacedKey` 的线程安全注册表抽象，便于业务侧注册「命名键 → 对象」。

#### 5.5 常量与枚举
- **`Constructor`**：便捷创建 `NamespacedKey` 与 Adventure `Key`（支持驼峰转蛇形）。
- **`CommandSenderType`**：命令执行身份（`PLAYER` / `CONSOLE` / `OP`）。
- **`SlotType`**：装备槽位（主手 / 副手 / 四护甲），提供到 `EquipmentSlot` 的转换。
- **`FoodLevelChangeType`**：饥饿值变化方向（`UP` / `DOWN`）。

### 6. 监听器 —— `org.moxqeon.bukkit.listener`

- **`InventoryClickListener`**：非 OP 玩家点击背包后异步刷新背包，避免客户端与服务端物品不同步。
- **`ItemPickUpListener`**：玩家拾取物品后异步刷新背包。
- **`ScoreboardListener`**：玩家加入 / 退出时自动为其创建 / 清理计分板。

### 7. 状态修复 —— `org.moxqeon.bukkit.fix`

- **`OnGroundFix`**：基于 **packetevents** 监听玩家移动数据包，修正客户端上报的着地状态并写入持久化容器；同时按游戏周期向外派发 `PlayerLandEvent`。
- **`OnGroundFixEx`**：对外暴露「判断玩家当前是否着地」的便捷查询。

### 8. 自定义事件 —— `org.moxqeon.bukkit.event`

- **`PlayerLandEvent`**：携带玩家着地前后位置（`from` / `to`）的玩家事件，供上层业务监听「落地」时机。

### 9. 脚本引擎桥接 —— `org.moxqeon.module.script`

- **`SimpleProxyEngine<T>`**：对底层脚本引擎的薄封装，便于以 Java 类型安全地调用脚本对象。

### 10. 网络 —— `org.moxqeon.module.websocket`

- **`SimpleWebSocketClient`**：基于 Java-WebSocket 的客户端抽象，内置连接打开日志与 Ping / Pong 帧自动响应。

### 11. 通用工具 —— `org.moxqeon.util`

- **`MCStringUtil`**：MC 颜色码（`&` / `&#RRGGBB`）格式化、标准图形宽度计算、以及基于 Unicode 私用区字符的文本偏移（用于排版微调）。
- **`MCListUtil`**：字符串列表的批量格式化 / 原始文本转换。

### 12. Manifold 扩展方法 —— `extensions.**`

借助 Manifold 的 `@ExtensionSource` 机制，把工具类的静态方法「嫁接」为目标类型的实例方法，调用更符合直觉：

- **`String`** ← `MCStringUtil`
- **`Player`** ← `PlayerUtil`
- **`Block`** ← `BlockUtil`
- **`Action`** ← `ActionUtil`

---

## 依赖说明

| 依赖 | 作用 | 引入方式 |
| --- | --- | --- |
| Paper API | Bukkit 平台能力 | compileOnly |
| BungeeCord API | Bungee 平台能力 | compileOnly |
| packetevents | 底层数据包监听（着地修复） | Bukkit 必需（`depend`） |
| FastBoard | 高性能计分板渲染 | implementation（随包打包） |
| item-nbt-api | 物品 NBT 读写 | api（对外暴露） |
| MoxUtil | 作者自用基础工具库 | api（对外暴露） |
| Java-WebSocket | WebSocket 客户端 | api |
| Adventure / MiniMessage | 文本组件与格式 | compileOnly |
| MythicMobs | 神话生物适配 | compileOnly（软依赖） |
| PlaceholderAPI | 占位符解析 | compileOnly |

---

## 构建与发布

```bash
# 本地构建（生成 shadowJar）
./gradlew clean shadowJar

# 发布到本地 Maven 仓库
./gradlew publishToMavenLocal
```

- **产物**：`build/libs/MoxLib-<version>-all.jar`（含依赖）与 `MoxLib-<version>.jar`（纯库）。
- **CI**：推送符合 `*.*.*` 格式的标签时，GitHub Actions 自动执行 `clean shadowJar` 并创建 Release；另有 Javadoc 工作流。
- **分发**：支持通过 **JitPack**（`com.github.Moxqeon:MoxLib:<tag>`）以源码形式依赖，`jitpack.yml` 指定使用 OpenJDK 21。

---

## 配置文件

首次启动会在 `plugins/MoxLib/config.yml` 生成默认配置，用于桥接签名：

```yaml
Bukkit:
  Bridge:
    Algorithm: "SHA_256"   # HMAC 算法
    Secret: "MoxLibBridgeSecret"   # 桥接密钥（生产环境请修改）

Bungee:
  Bridge:
    Algorithm: "SHA_256"
    Secret: "MoxLibBridgeSecret"
```

> 注意：Bukkit 与 Bungee 两端的 `Algorithm` 与 `Secret` 必须保持一致，否则验签失败会被拒绝接收。

---

## 快速开始（作为依赖库使用）

以 JitPack 为例：

```groovy
repositories {
    maven { url = 'https://jitpack.io' }
}

dependencies {
    compileOnly 'com.github.Moxqeon:MoxLib:1.2.6'
}
```

典型入口示例：

```java
// 获取全局单例（自动适配当前平台）
MoxLib lib = MoxLib.instance();

// 跨端收发（Bukkit / Bungee 通用 API）
Bridge bridge = lib.getBridgeManager().getBridge();
bridge.registerChannel("mychannel", pack -> {
    // 处理来自另一端的 BridgePack
});
```

---

## 许可与贡献

- 遵循插件源码既有约定（详见各源文件包结构与注释）。
- 提交 Issue / Pull Request 前，请保持「平台抽象不被污染、模块之间不互相耦合」的设计原则。