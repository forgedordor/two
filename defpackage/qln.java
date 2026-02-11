package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class qln implements Runnable {
    final qlo a;
    final Runnable b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public qln(qlo qloVar, Runnable runnable) {
        this.a = qloVar;
        this.b = runnable;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.b.run();
            qlo qloVar = this.a;
            synchronized (qloVar.b) {
                qloVar.a();
            }
        } catch (Throwable th) {
            qlo qloVar2 = this.a;
            synchronized (qloVar2.b) {
                qloVar2.a();
                throw th;
            }
        }
    }
}
