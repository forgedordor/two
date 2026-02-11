package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class evuc {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final evtz a(Object obj) {
        return ((evua) obj).a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean b(Object obj) {
        return !((evub) obj).b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final Object c(Object obj, Object obj2) {
        evub evubVarA = (evub) obj;
        evub evubVar = (evub) obj2;
        if (!evubVar.isEmpty()) {
            if (!evubVarA.b) {
                evubVarA = evubVarA.a();
            }
            evubVarA.b();
            if (!evubVar.isEmpty()) {
                evubVarA.putAll(evubVar);
            }
        }
        return evubVarA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final Object d() {
        return evub.a.a();
    }
}
