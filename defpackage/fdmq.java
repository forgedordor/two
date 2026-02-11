package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fdmq implements Runnable {
    private final fdjq a;
    private final fdis b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fdmq(fdjq fdjqVar, fdis fdisVar) {
        this.a = fdjqVar;
        this.b = fdisVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        this.b.g(this.a, fctx.a);
    }
}
