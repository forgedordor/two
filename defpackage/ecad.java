package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ecad {
    public static final Class a;
    public static final boolean b;
    private static final Class c;
    private static final Class d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        if (ecat.a(ecaf.a)) {
            a = a("com.google.android.libraries.stitch.debug.poke.stetho.StethoInitializer");
            c = a("com.google.android.libraries.stitch.debug.poke.ui.PokeActivity");
            d = a("com.google.android.libraries.stitch.debug.poke.provider.PokeContentProvider");
        } else {
            a = null;
            c = null;
            d = null;
        }
        boolean z = true;
        if (a == null && c == null && d == null) {
            z = false;
        }
        b = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static Class a(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }
}
