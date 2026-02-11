package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class aoju implements cqto {
    final /* synthetic */ aojv a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aoju(aojv aojvVar) {
        this.a = aojvVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cqto
    public final void fJ() {
        aojv aojvVar = this.a;
        aojvVar.d = auvw.m(aojvVar.b, null, new aojt(aojvVar, null), 3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cqto
    public final void fK() {
        aojv aojvVar = this.a;
        fdlr fdlrVar = aojvVar.d;
        if (fdlrVar != null) {
            fdlrVar.t(null);
        }
        aojvVar.d = null;
        aojvVar.f().set(aojm.INELIGIBLE);
    }
}
