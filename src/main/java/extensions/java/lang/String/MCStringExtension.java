package extensions.java.lang.String;

import manifold.ext.rt.api.ExtensionSource;
import org.moxqeon.util.MCStringUtil;

@ExtensionSource(source = MCStringUtil.class)
public final class MCStringExtension {
    private MCStringExtension() {
        throw new UnsupportedOperationException("Utility class");
    }
}
