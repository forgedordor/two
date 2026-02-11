package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class czkm implements Runnable {
    final /* synthetic */ czkq a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public czkm(czkq czkqVar) {
        this.a = czkqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        czkq czkqVar = this.a;
        if (czkqVar.g == 8) {
            return;
        }
        czkqVar.g(false);
        czkqVar.i = czkqVar.k;
        czkqVar.j = czkqVar.l;
        czkqVar.g = 0;
        czkqVar.k(czkqVar.i, czkqVar.j);
        czkqVar.o = false;
    }
}
