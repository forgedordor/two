package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class cvgr extends fcyz implements fdat {
    int a;
    final /* synthetic */ dggn b;
    final /* synthetic */ cvgs c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cvgr(dggn dggnVar, cvgs cvgsVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = dggnVar;
        this.c = cvgsVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cvgr) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x008a, code lost:
    
        if (defpackage.fdxs.c(r7, r6) == r0) goto L18;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i != 0) {
            if (i == 1) {
            }
            ((chtr) this.c.f.b()).j(this.b, true);
            return fctx.a;
        }
        ekrd ekrdVar = (ekrd) cvgs.a.e().h("com/google/android/apps/messaging/ui/appsettings/rcssettings/RcsStatusUiAdapter$updateRcsChatsSimLevelToggle$1", "invokeSuspend", 261, "RcsStatusUiAdapter.kt");
        dggn dggnVar = this.b;
        ekrdVar.E("updateRcsChatsSimLevelToggle: %s, enabled: %s", cvgb.a(dggnVar), true);
        eiju eijuVarF = ((cjzq) this.c.e.b()).f(dggnVar, ckcc.PER_SIM_TOGGLE_STATE_ENABLED);
        this.a = 1;
        if (fdxs.c(eijuVarF, this) != fcylVar) {
        }
        return fcylVar;
        cvgs cvgsVar = this.c;
        dggn dggnVar2 = this.b;
        etsz etszVarC = ((cebq) cvgsVar.h.b()).c(dggo.a(dggnVar2).a);
        if (etszVarC.t && etszVarC.n) {
            cvgsVar.k.f(true);
        }
        ((cvdg) cvgsVar.g.b()).a(dggnVar2);
        eiju eijuVarE = ((cjyi) cvgsVar.i.b()).e(dggnVar2);
        this.a = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new cvgr(this.b, this.c, fcxyVar);
    }
}
