package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fhcn implements Runnable {
    final /* synthetic */ fcxy a;
    final /* synthetic */ Exception b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fhcn(fcxy fcxyVar, Exception exc) {
        this.a = fcxyVar;
        this.b = exc;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        fcym.c(this.a).w(fctl.a(this.b));
    }
}
