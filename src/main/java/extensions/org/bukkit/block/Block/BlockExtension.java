package extensions.org.bukkit.block.Block;

import manifold.ext.rt.api.Extension;
import manifold.ext.rt.api.ExtensionSource;
import manifold.ext.rt.api.This;
import org.bukkit.block.Block;
import org.moxqeon.bukkit.util.BlockUtil;

@ExtensionSource(source = BlockUtil.class)
public final class BlockExtension {
    private BlockExtension(){
        throw new UnsupportedOperationException("Utility class");
    }
}