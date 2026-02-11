package defpackage;

import com.sun.jna.Library;
import com.sun.jna.Native;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eqaw {
    public static final eqax a;
    private static final Class c = eqax.class;
    public final eqay b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        Library libraryLoad = Native.load("zinnia_jni", (Class<Library>) eqax.class);
        libraryLoad.getClass();
        a = (eqax) libraryLoad;
        Native.getNativeSize(eqay.class);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eqaw(eqay eqayVar) {
        eqayVar.getClass();
        this.b = eqayVar;
        eqba eqbaVar = eqba.a;
        eqaz.a(eqayVar.result);
        eqbq eqbqVar = eqbq.a;
        eqbp.a(eqayVar.context);
    }
}
