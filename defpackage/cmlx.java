package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cmlx implements cdfg {
    public final fcsu a;
    private final fdjx b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cmlx(fcsu fcsuVar, fdjx fdjxVar) {
        fcsuVar.getClass();
        fdjxVar.getClass();
        this.a = fcsuVar;
        this.b = fdjxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final Object e(cmla cmlaVar, fcxy fcxyVar) {
        return ((cmlb) this.a.b()).l(cmlaVar, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final cdff f(String str, String str2) {
        cdew cdewVar = new cdew();
        cdewVar.b(str);
        if (str2 == null) {
            str2 = "";
        }
        cdewVar.c(str2);
        return cdewVar.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) {
        cmlt cmltVar;
        cmmh cmmhVar;
        Object objE;
        cmmh cmmhVar2;
        cmmh cmmhVar3;
        if (fcxyVar instanceof cmlt) {
            cmltVar = (cmlt) fcxyVar;
            int i = cmltVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cmltVar.c = i - Integer.MIN_VALUE;
            } else {
                cmltVar = new cmlt(this, fcxyVar);
            }
        }
        Object objE2 = cmltVar.a;
        Object obj = fcyl.a;
        int i2 = cmltVar.c;
        if (i2 == 0) {
            fctl.b(objE2);
            cmla cmlaVar = cmla.a;
            cmltVar.c = 1;
            objE2 = e(cmlaVar, cmltVar);
            if (objE2 != obj) {
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                cmmhVar2 = cmltVar.e;
                cmmhVar3 = cmltVar.d;
                fctl.b(objE2);
                cmmh cmmhVar4 = (cmmh) objE2;
                cdff[] cdffVarArr = new cdff[6];
                cdffVarArr[0] = f("default_call_sim_subscription_id", String.valueOf(cmmhVar3 == null ? new Integer(cmmhVar3.d) : null));
                cdffVarArr[1] = f("default_call_sim_loggable_guid", cmmhVar3 == null ? cmmhVar3.p : null);
                cdffVarArr[2] = f("default_sms_sim_subscription_id", String.valueOf(cmmhVar2 == null ? new Integer(cmmhVar2.d) : null));
                cdffVarArr[3] = f("default_sms_sim_loggable_guid", cmmhVar2 == null ? cmmhVar2.p : null);
                cdffVarArr[4] = f("default_data_sim_subscription_id", String.valueOf(cmmhVar4 == null ? new Integer(cmmhVar4.d) : null));
                cdffVarArr[5] = f("default_data_sim_loggable_guid", cmmhVar4 != null ? cmmhVar4.p : null);
                return fcva.g(cdffVarArr);
            }
            cmmhVar = cmltVar.d;
            fctl.b(objE2);
            cmmh cmmhVar5 = (cmmh) objE2;
            cmla cmlaVar2 = cmla.c;
            cmltVar.d = cmmhVar;
            cmltVar.e = cmmhVar5;
            cmltVar.c = 3;
            objE = e(cmlaVar2, cmltVar);
            if (objE != obj) {
                cmmhVar2 = cmmhVar5;
                objE2 = objE;
                cmmhVar3 = cmmhVar;
                cmmh cmmhVar42 = (cmmh) objE2;
                cdff[] cdffVarArr2 = new cdff[6];
                cdffVarArr2[0] = f("default_call_sim_subscription_id", String.valueOf(cmmhVar3 == null ? new Integer(cmmhVar3.d) : null));
                cdffVarArr2[1] = f("default_call_sim_loggable_guid", cmmhVar3 == null ? cmmhVar3.p : null);
                cdffVarArr2[2] = f("default_sms_sim_subscription_id", String.valueOf(cmmhVar2 == null ? new Integer(cmmhVar2.d) : null));
                cdffVarArr2[3] = f("default_sms_sim_loggable_guid", cmmhVar2 == null ? cmmhVar2.p : null);
                cdffVarArr2[4] = f("default_data_sim_subscription_id", String.valueOf(cmmhVar42 == null ? new Integer(cmmhVar42.d) : null));
                cdffVarArr2[5] = f("default_data_sim_loggable_guid", cmmhVar42 != null ? cmmhVar42.p : null);
                return fcva.g(cdffVarArr2);
            }
            return obj;
        }
        fctl.b(objE2);
        cmmh cmmhVar6 = (cmmh) objE2;
        cmla cmlaVar3 = cmla.b;
        cmltVar.d = cmmhVar6;
        cmltVar.c = 2;
        Object objE3 = e(cmlaVar3, cmltVar);
        if (objE3 != obj) {
            cmmhVar = cmmhVar6;
            objE2 = objE3;
            cmmh cmmhVar52 = (cmmh) objE2;
            cmla cmlaVar22 = cmla.c;
            cmltVar.d = cmmhVar;
            cmltVar.e = cmmhVar52;
            cmltVar.c = 3;
            objE = e(cmlaVar22, cmltVar);
            if (objE != obj) {
            }
        }
        return obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cdfg
    public final eiju b() {
        return auvw.c(this.b, fcyi.a, fdjz.a, new cmlv(this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cdfg
    public final /* synthetic */ eiju c() {
        return cdfd.c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cdfg
    public final eiju d() {
        return auvw.c(this.b, fcyi.a, fdjz.a, new cmlw(this, null));
    }
}
