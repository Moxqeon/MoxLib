package extensions.org.bukkit.entity.Player;

import manifold.ext.rt.api.ExtensionSource;
import org.moxqeon.bukkit.util.PlayerUtil;

@ExtensionSource(source = PlayerUtil.class)
public final class PlayerExtension {
    private PlayerExtension() {
        throw new UnsupportedOperationException("Utility class");

    }
}
