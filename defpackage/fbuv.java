package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fbuv implements fclz {
    public final fclz a;
    public boolean b = false;
    public int c = 0;
    private final Runnable d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fbuv(fclz fclzVar, Runnable runnable) {
        this.a = fclzVar;
        this.d = runnable;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fclz
    public final fcmd a(fcmc fcmcVar) {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Runnable b() {
        if (this.b && this.c == 0) {
            return this.d;
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fclz
    public final void c() {
        throw null;
    }
}
