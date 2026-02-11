package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fcci implements Runnable {
    final /* synthetic */ int a;
    final /* synthetic */ fccv b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fcci(fccv fccvVar, int i) {
        this.a = i;
        this.b = fccvVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        this.b.f.k(this.a);
    }
}
