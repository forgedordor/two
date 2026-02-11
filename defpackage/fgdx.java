package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fgdx implements Runnable {
    final /* synthetic */ fggp a;
    final /* synthetic */ int b;
    final /* synthetic */ long c;
    final /* synthetic */ int d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fgdx(fggp fggpVar, int i, long j, int i2) {
        this.a = fggpVar;
        this.b = i;
        this.c = j;
        this.d = i2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        this.a.onRttObservation(this.b, this.c, this.d);
    }
}
