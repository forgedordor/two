package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fcjh implements Runnable {
    final /* synthetic */ fcji a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fcjh(fcji fcjiVar) {
        this.a = fcjiVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        fckp fckpVar = this.a.f;
        fckpVar.G = true;
        fcap fcapVar = fckpVar.C;
        fckc fckcVar = fckpVar.A;
        fcapVar.a(fckcVar.a, fckcVar.b, fckcVar.c);
    }
}
