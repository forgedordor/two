package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class defc implements Runnable {
    final /* synthetic */ defn a;
    final /* synthetic */ defd b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public defc(defd defdVar, defn defnVar) {
        this.a = defnVar;
        this.b = defdVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        defd defdVar = this.b;
        synchronized (defdVar.a) {
            defe defeVar = defdVar.b;
            Exception excH = this.a.h();
            dclh.m(excH);
            defeVar.d(excH);
        }
    }
}
