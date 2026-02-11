package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class deez implements Runnable {
    final /* synthetic */ defn a;
    final /* synthetic */ defa b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public deez(defa defaVar, defn defnVar) {
        this.a = defnVar;
        this.b = defaVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        defa defaVar = this.b;
        synchronized (defaVar.a) {
            defaVar.b.a(this.a);
        }
    }
}
