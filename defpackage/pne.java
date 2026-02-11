package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class pne extends pmy {
    final pnf a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public pne(pnf pnfVar) {
        this.a = pnfVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.pmy, defpackage.pmq
    public final void b(pmx pmxVar) {
        pnf pnfVar = this.a;
        int i = pnfVar.w - 1;
        pnfVar.w = i;
        if (i == 0) {
            pnfVar.x = false;
            pnfVar.s();
        }
        pmxVar.I(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.pmy, defpackage.pmq
    public final void e(pmx pmxVar) {
        pnf pnfVar = this.a;
        if (pnfVar.x) {
            return;
        }
        pnfVar.B();
        pnfVar.x = true;
    }
}
