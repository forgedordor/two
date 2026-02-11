package defpackage;

import java.util.Set;

/* compiled from: PG */
/* loaded from: classes8.dex */
final class ckhl extends fcyz implements fdat {
    int a;
    final /* synthetic */ ckhm b;
    final /* synthetic */ dggn c;
    final /* synthetic */ ewjm d;
    final /* synthetic */ enxe e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ckhl(ckhm ckhmVar, dggn dggnVar, ewjm ewjmVar, enxe enxeVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = ckhmVar;
        this.c = dggnVar;
        this.d = ewjmVar;
        this.e = enxeVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((ckhl) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0123, code lost:
    
        if (r10 == r0) goto L41;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0126  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        cmmh cmmhVar;
        Object objF;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            ckhm ckhmVar = this.b;
            if (ckhmVar.f.a()) {
                ((eksl) ckhm.a.h()).I("scheduleProvisioningForRcsProvisioningId: rcsProvisioningId: %s operationTrigger: %s bugle trigger event: %s", dhiz.SIM_ID.c(dggo.a(this.c).a), this.d, this.e);
            } else {
                ((eksl) ckhm.a.h()).I("scheduleProvisioningForRcsProvisioningId: rcsProvisioningId: %s operationTrigger: %s bugle trigger event: %s", this.c, this.d, this.e);
            }
            cmlb cmlbVar = (cmlb) ckhmVar.c.b();
            this.a = 1;
            obj = cmlbVar.t();
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        fctl.b(obj);
        if (i != 1) {
            if (i == 2) {
            }
            return fctx.a;
        }
        cmmhVar = (cmmh) obj;
        if (cmmhVar == null) {
            String str = cmmhVar.c;
            str.getClass();
            if (str.length() == 0) {
                ((eksl) ckhm.a.h()).t("No SimSubscriptionInfo for rcsProvisioningId: %s", this.c);
            } else {
                ckhm ckhmVar2 = this.b;
                ewjm ewjmVar = this.d;
                enxe enxeVar = this.e;
                this.a = 3;
                String str2 = cmmhVar.c;
                str2.getClass();
                int i2 = cmmhVar.d;
                dhki dhkiVarA = ckhmVar2.e.a(i2);
                dhkiVarA.getClass();
                int iOrdinal = dhkiVarA.ordinal();
                if (iOrdinal != 1) {
                    if (iOrdinal != 2) {
                        ((eksl) ckhm.a.j()).t("RcsProvisioningTrigger: Provisioning Engine version is unknown due to temporary Telephony platform unavailability. %s", dhkiVarA.name());
                    } else {
                        ((eksl) ckhm.a.h()).t("RcsProvisioningTrigger: DR is active, initializing DR provisioning. %s", dhkiVarA.name());
                        ((ckhg) ckhmVar2.d.b()).k(str2, enxeVar);
                    }
                    objF = fctx.a;
                } else {
                    ((eksl) ckhm.a.h()).t("RcsProvisioningTrigger: Single Registration Provisioning Engine is active, initializing SR provisioning. %s", dhkiVarA.name());
                    objF = ckhmVar2.f(i2, ewjmVar, this);
                    if (objF != fcylVar) {
                        objF = fctx.a;
                    }
                }
                if (objF != fcylVar) {
                    objF = fctx.a;
                }
            }
        }
        return fctx.a;
        dggn dggnVar = this.c;
        if (!((Set) obj).contains(dggnVar)) {
            ((ekrd) ckhm.b.j().h("com/google/android/apps/messaging/shared/rcsprovisioning/RcsProvisioningSchedulerMediatorImpl$scheduleProvisioningForRcsProvisioningId$1", "invokeSuspend", 97, "RcsProvisioningSchedulerMediatorImpl.kt")).t("RcsProvisioningId %s, is not eligible for provisioning.", dhiz.SIM_ID.c(dggo.a(dggnVar).a));
            return fctx.a;
        }
        cmlb cmlbVar2 = (cmlb) this.b.c.b();
        this.a = 2;
        obj = cmlbVar2.w(dggnVar);
        if (obj != fcylVar) {
            cmmhVar = (cmmh) obj;
            if (cmmhVar == null) {
            }
            return fctx.a;
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new ckhl(this.b, this.c, this.d, this.e, fcxyVar);
    }
}
