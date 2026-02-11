package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class llp {
    public final fduf a = fdvf.a(lmz.a);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final lmv a() {
        return (lmv) this.a.c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(lmv lmvVar) {
        fduf fdufVar;
        Object objC;
        lmv lmvVar2;
        lmvVar.getClass();
        do {
            fdufVar = this.a;
            objC = fdufVar.c();
            lmvVar2 = (lmv) objC;
            if ((lmvVar2 instanceof lmk) || fdbq.f(lmvVar2, lmz.a)) {
                lmvVar2 = lmvVar;
            } else if (lmvVar2 instanceof ljt) {
                if (lmvVar.c > ((ljt) lmvVar2).c) {
                }
            } else if (!(lmvVar2 instanceof lmf)) {
                throw new fctg();
            }
        } while (!fdufVar.g(objC, lmvVar2));
    }
}
