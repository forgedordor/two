package defpackage;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import org.whispersystems.curve25519.Curve25519;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eezm {
    public static final /* synthetic */ int a = 0;
    private static final Map b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        new HashSet(Arrays.asList(Curve25519.NATIVE, "unity"));
        b = new HashMap();
        new eeza("PlayCoreVersion");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static synchronized Map a() {
        Map map;
        map = b;
        map.put(Curve25519.JAVA, 20002);
        return map;
    }
}
