package extensions.org.bukkit.event.block.Action;

import manifold.ext.rt.api.ExtensionSource;
import org.moxqeon.bukkit.util.ActionUtil;

@ExtensionSource(source = ActionUtil.class)
public final class ActionExtension {
    private ActionExtension() {
        throw new UnsupportedOperationException("Utility class");
    }
}
