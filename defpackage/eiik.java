package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eiik {
    public final eifn a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private eiik(eifn eifnVar) {
        this.a = eifnVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static eiik b() {
        return new eiik(eidc.e());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static eiik c() {
        return new eiik(eidc.j);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static Runnable d(eiik eiikVar, Runnable runnable) {
        eifn eifnVar = eiikVar.a;
        eifnVar.getClass();
        long j = eiid.a;
        eifnVar.getClass();
        return new eihs(eifnVar, runnable);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void e(eiik eiikVar) {
        eidc.g(eiikVar.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static eiik g() {
        return new eiik(eidc.c());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eifp a() {
        eifn eifnVar = this.a;
        final eifn eifnVarC = eidc.c();
        eidc.g(eifnVar);
        return new eifp() { // from class: eiij
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eifp, java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
                eidc.g(eifnVarC);
            }
        };
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean f() {
        return this.a == null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        eifn eifnVar = this.a;
        return eifnVar == null ? "null ref" : eifnVar.toString();
    }
}
