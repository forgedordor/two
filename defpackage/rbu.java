package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class rbu implements rrm {
    final /* synthetic */ rbv a;
    private final rsg b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public rbu(rbv rbvVar, rsg rsgVar) {
        this.a = rbvVar;
        this.b = rsgVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.rrm
    public final void a(boolean z) {
        if (z) {
            synchronized (this.a) {
                rsg rsgVar = this.b;
                for (rte rteVar : rvk.h(rsgVar.a)) {
                    if (!rteVar.l() && !rteVar.k()) {
                        rteVar.c();
                        if (rsgVar.c) {
                            rsgVar.b.add(rteVar);
                        } else {
                            rteVar.b();
                        }
                    }
                }
            }
        }
    }
}
