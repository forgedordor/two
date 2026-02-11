package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class lyy implements AutoCloseable, fdjx {
    private final fcyh a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public lyy(fcyh fcyhVar) {
        fcyhVar.getClass();
        this.a = fcyhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.AutoCloseable
    public final void close() {
        fdlw.d(this.a, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdjx
    public final fcyh hE() {
        return this.a;
    }
}
