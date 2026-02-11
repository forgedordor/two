package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class pp implements oo {
    final /* synthetic */ ps a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public pp(ps psVar) {
        this.a = psVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.oo
    public final void a(oc ocVar, boolean z) {
        if (ocVar instanceof ox) {
            ocVar.a().i(false);
        }
        oo ooVar = this.a.e;
        if (ooVar != null) {
            ooVar.a(ocVar, z);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.oo
    public final boolean b(oc ocVar) {
        ps psVar = this.a;
        if (ocVar == psVar.c) {
            return false;
        }
        psVar.n = ((ox) ocVar).m.a;
        oo ooVar = psVar.e;
        if (ooVar != null) {
            return ooVar.b(ocVar);
        }
        return false;
    }
}
