package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class qza implements Runnable {
    final /* synthetic */ qzo a;
    final /* synthetic */ qzb b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public qza(qzb qzbVar, qzo qzoVar) {
        this.a = qzoVar;
        this.b = qzbVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() throws InterruptedException {
        try {
            this.b.a.put(this.a);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }
}
