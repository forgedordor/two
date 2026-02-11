package defpackage;

import android.os.Bundle;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dsgr implements dsgp {
    private static final eksp a = eksp.c("GnpSdk");
    private final dxmn b;
    private final dxml c;
    private final dxkt d;
    private final fcsu e;
    private final dxkw f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dsgr(dxmn dxmnVar, dxml dxmlVar, dxkt dxktVar, dxkw dxkwVar, fcsu fcsuVar) {
        dxmnVar.getClass();
        dxktVar.getClass();
        dxkwVar.getClass();
        fcsuVar.getClass();
        this.b = dxmnVar;
        this.c = dxmlVar;
        this.d = dxktVar;
        this.f = dxkwVar;
        this.e = fcsuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.dsgp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(dxhe dxheVar, evkh evkhVar, evdg evdgVar, fcxy fcxyVar) throws Throwable {
        dsgq dsgqVar;
        if (fcxyVar instanceof dsgq) {
            dsgqVar = (dsgq) fcxyVar;
            int i = dsgqVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dsgqVar.c = i - Integer.MIN_VALUE;
            } else {
                dsgqVar = new dsgq(this, fcxyVar);
            }
        }
        dsgq dsgqVar2 = dsgqVar;
        Object objB = dsgqVar2.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dsgqVar2.c;
        if (i2 == 0) {
            fctl.b(objB);
            eksp ekspVar = a;
            ekspVar.o().q("Handling a sync instruction in the InAppPushHandlerImpl.");
            if (!((Boolean) this.e.b()).booleanValue()) {
                ekspVar.o().q("Can't handle sync instruction as GrowthKit is disabled.");
                return fctx.a;
            }
            int i3 = evkhVar.b;
            evkg evkgVarB = evkg.b(i3);
            if (evkgVarB == null) {
                evkgVarB = evkg.UNKNOWN_INSTRUCTION;
            }
            if (evkgVarB != evkg.SYNC) {
                eksl ekslVar = (eksl) ekspVar.i();
                evkg evkgVarB2 = evkg.b(i3);
                if (evkgVarB2 == null) {
                    evkgVarB2 = evkg.UNKNOWN_INSTRUCTION;
                }
                ekslVar.t("Received unsupported in-app sync instruction type - %s.", evkgVarB2);
                return fctx.a;
            }
            ekspVar.o().q("Payload has SYNC instruction.");
            dxkt dxktVar = this.d;
            dxku dxkuVarB = this.f.b(13);
            dxkuVarB.b(dxheVar);
            dxkuVarB.a(evdgVar);
            ((dxkx) dxkuVarB).t = 4;
            dxktVar.a(dxkuVarB);
            Bundle bundle = new Bundle();
            bundle.putString("GNP_ACCOUNT_TO_SYNC", dxgh.a(dxnd.a(dxheVar.s())));
            ekspVar.o().q("Scheduling an inAppSyncJob in the InAppPushHandlerImpl.");
            dxmn dxmnVar = this.b;
            dxml dxmlVar = this.c;
            dsgqVar2.c = 1;
            objB = dxmm.b(dxmnVar, dxmlVar, dxheVar, bundle, dsgqVar2, 8);
            if (objB == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objB);
        }
        return fctx.a;
    }
}
