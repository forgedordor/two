package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class czrf extends fcyz implements fdat {
    final /* synthetic */ czrg a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public czrf(czrg czrgVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.a = czrgVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((czrf) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00d4  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fctl.b(obj);
        czrg czrgVar = this.a;
        boolean z = true;
        if (dfpi.z()) {
            if (((cjzq) czrgVar.j.b()).a().equals(ckbz.TOGGLE_STATE_USER_DISABLED)) {
                czrg.a.n().q("Not showing Legal FYI: Global Toggle User Disabled");
            } else if (((cpdm) czrgVar.e.b()).f()) {
                czrg.a.n().q("Not showing Legal FYI: ToS already accepted");
            } else if (((crqv) czrgVar.d.b()).q("should_show_rcs_default_on_prompt", false)) {
                cjxj cjxjVarA = czrgVar.k.a();
                if (cjxjVarA.equals(cjxj.LEGAL_FYI_SEEN)) {
                    czrg.a.n().t("Not showing Legal FYI: consent state is set to %s", cjxjVarA);
                } else {
                    for (dggn dggnVar : ((cmlb) czrgVar.i.b()).o()) {
                        cjxjVarA.getClass();
                        etsz etszVarC = ((cebq) czrgVar.h.b()).c(dggo.a(dggnVar).a);
                        if (!etszVarC.t) {
                            czrg.a.n().q("Not showing Legal FYI for SIM: Feature flag is disabled");
                        } else if (!etszVarC.n) {
                            czrg.a.n().q("Not showing Legal FYI for SIM: showGoogleTos is false");
                        } else {
                            if (!etszVarC.s || cjxjVarA != cjxj.OOB_CONSENT || !((chza) czrgVar.f.a()).v(dggnVar).equals(enwr.AVAILABLE)) {
                                break;
                            }
                            czrg.a.n().q("Not showing Legal FYI for SIM: already provisioned with OOB flow.");
                        }
                    }
                }
            } else {
                czrg.a.n().q("Not showing Legal FYI: the show bit is not set");
            }
            z = false;
        } else {
            if (((cjzq) czrgVar.j.b()).a().equals(ckbz.TOGGLE_STATE_USER_DISABLED)) {
                czrg.a.n().q("Not showing Legal FYI: Global Toggle User Disabled");
            } else if (!dfpi.G()) {
                czrg.a.n().q("Not showing Legal FYI: Feature flag is disabled");
            } else if (!dfar.b()) {
                czrg.a.n().q("Not showing Legal FYI: Not RCS eligible");
            } else if (((cpdm) czrgVar.e.b()).f()) {
                czrg.a.n().q("Not showing Legal FYI: ToS already accepted");
            } else if (((crqv) czrgVar.d.b()).q("should_show_rcs_default_on_prompt", false)) {
                cjxj cjxjVarA2 = czrgVar.k.a();
                if (dfpi.J() && cjxjVarA2.equals(cjxj.OOB_CONSENT)) {
                    chza chzaVar = (chza) czrgVar.f.a();
                    String strL = ((dhes) czrgVar.g.b()).l();
                    strL.getClass();
                    if (chzaVar.v(new dggp(strL)).equals(enwr.AVAILABLE)) {
                        czrg.a.n().q("Not showing RCS Default On because user was already provisioned with OOB flow.");
                    }
                } else if (cjxjVarA2.equals(cjxj.LEGAL_FYI_SEEN)) {
                    czrg.a.n().t("Not showing RCS Default On because consent state is set: %s", cjxjVarA2);
                }
            } else {
                czrg.a.n().q("Not showing RCS Default On because the show bit is not set");
            }
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new czrf(this.a, fcxyVar);
    }
}
