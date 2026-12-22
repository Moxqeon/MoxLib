package extensions.org.bukkit.inventory.ItemStack;

import manifold.ext.rt.api.ExtensionSource;
import org.moxqeon.bukkit.util.ItemUtil;

@ExtensionSource(source = ItemUtil.class)
public final class ItemStackExtension {
    private ItemStackExtension() {
        throw new UnsupportedOperationException("Utility class");
    }
}
