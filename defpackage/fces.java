package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fces implements Runnable {
    final /* synthetic */ fcbc a;
    final /* synthetic */ boolean b;
    final /* synthetic */ fcfd c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fces(fcfd fcfdVar, fcbc fcbcVar, boolean z) {
        this.a = fcbcVar;
        this.b = z;
        this.c = fcfdVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        this.c.o.c(this.a, this.b);
    }
}
