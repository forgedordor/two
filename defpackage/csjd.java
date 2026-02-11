package defpackage;

import androidx.car.app.hardware.info.EnergyProfile;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class csjd {
    private static final ekrg c = ekrg.c("com/google/android/apps/messaging/shared/util/spam/international/CrossCountryConversationHider");
    public final fcsu a;
    public final fcyh b;
    private final fcsu d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public csjd(fcsu fcsuVar, fcsu fcsuVar2, fcyh fcyhVar) {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcyhVar.getClass();
        this.d = fcsuVar;
        this.a = fcsuVar2;
        this.b = fcyhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0150, code lost:
    
        if (r13 == r1) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x016e, code lost:
    
        if (r13 != r1) goto L82;
     */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x019f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(csch cschVar, fcxy fcxyVar) {
        csjb csjbVar;
        csch cschVar2;
        String str;
        String str2;
        csch cschVar3;
        csoc csocVar;
        csny csnyVar;
        fdkf fdkfVarG;
        Object objD;
        crtm crtmVar;
        if (fcxyVar instanceof csjb) {
            csjbVar = (csjb) fcxyVar;
            int i = csjbVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                csjbVar.d = i - Integer.MIN_VALUE;
            } else {
                csjbVar = new csjb(this, fcxyVar);
            }
        }
        Object objA = csjbVar.b;
        fcyl fcylVar = fcyl.a;
        Integer num = null;
        switch (csjbVar.d) {
            case 0:
                fctl.b(objA);
                if (!csje.a()) {
                    return false;
                }
                csjm csjmVar = (csjm) this.d.b();
                csjbVar.a = cschVar;
                csjbVar.d = 1;
                objA = csjmVar.a(csjbVar);
                if (objA != fcylVar) {
                    if (!((Boolean) objA).booleanValue()) {
                        csjbVar.a = cschVar;
                        csjbVar.d = 2;
                        objA = cschVar.a(csjbVar);
                        if (objA != fcylVar) {
                            cschVar2 = cschVar;
                            str = (String) objA;
                            if (str == null) {
                                csjbVar.a = cschVar2;
                                csjbVar.e = str;
                                csjbVar.d = 3;
                                objA = cschVar2.b(csjbVar);
                                if (objA != fcylVar) {
                                    str2 = (String) objA;
                                    if (str2 == null && !fdbq.f(str, str2)) {
                                        csjbVar.a = cschVar2;
                                        csjbVar.e = null;
                                        csjbVar.d = 4;
                                        objA = cschVar2.e(csjbVar);
                                        if (objA != fcylVar) {
                                            cschVar3 = cschVar2;
                                            if (!((Boolean) objA).booleanValue()) {
                                                return false;
                                            }
                                            if (!csds.a().booleanValue()) {
                                                fdkf fdkfVar = cschVar3.b;
                                                csjbVar.a = cschVar3;
                                                csjbVar.d = 7;
                                                objA = fdkfVar.c(csjbVar);
                                                break;
                                            } else {
                                                fdkf fdkfVar2 = cschVar3.c;
                                                csjbVar.a = cschVar3;
                                                csjbVar.d = 5;
                                                objA = fdkfVar2.c(csjbVar);
                                                if (objA != fcylVar) {
                                                    csocVar = (csoc) objA;
                                                    if (csocVar == null && (csocVar.i() || csocVar.j())) {
                                                        return false;
                                                    }
                                                    csnyVar = cschVar3.a;
                                                    if (csnyVar != null && (fdkfVarG = csnyVar.g()) != null) {
                                                        csjbVar.a = cschVar3;
                                                        csjbVar.d = 6;
                                                        objA = fdkfVarG.c(csjbVar);
                                                        break;
                                                    }
                                                    if (num != null && num.intValue() > 0) {
                                                        return false;
                                                    }
                                                    crtm crtmVar2 = crtm.a;
                                                    csjbVar.a = crtmVar2;
                                                    csjbVar.d = 8;
                                                    objD = cschVar3.d(csjbVar);
                                                    if (objD != fcylVar) {
                                                        objA = objD;
                                                        crtmVar = crtmVar2;
                                                        return crtmVar.a((alqm) objA);
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        if (str2 != null) {
                                            ekrw ekrwVarH = c.h();
                                            ekrwVarH.X(eksq.a, "BugleSpam");
                                            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/util/spam/international/CrossCountryConversationHider", "isEligible", EnergyProfile.EVCONNECTOR_TYPE_OTHER, "CrossCountryConversationHider.kt")).q("CCCHider: sender alpha2 country code null");
                                        } else {
                                            ekrw ekrwVarH2 = c.h();
                                            ekrwVarH2.X(eksq.a, "BugleSpam");
                                            ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/util/spam/international/CrossCountryConversationHider", "isEligible", 103, "CrossCountryConversationHider.kt")).q("CCCHider: sender alpha2 country code matches self");
                                        }
                                        return false;
                                    }
                                }
                            } else {
                                ekrw ekrwVarJ = c.j();
                                ekrwVarJ.X(eksq.a, "BugleSpam");
                                ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/util/spam/international/CrossCountryConversationHider", "isEligible", 95, "CrossCountryConversationHider.kt")).q("CCCHider: self alpha2 country code null");
                                return false;
                            }
                        }
                    } else {
                        return false;
                    }
                }
                return fcylVar;
            case 1:
                cschVar = (csch) csjbVar.a;
                fctl.b(objA);
                if (!((Boolean) objA).booleanValue()) {
                }
                break;
            case 2:
                cschVar = (csch) csjbVar.a;
                fctl.b(objA);
                cschVar2 = cschVar;
                str = (String) objA;
                if (str == null) {
                }
                break;
            case 3:
                str = csjbVar.e;
                cschVar2 = (csch) csjbVar.a;
                fctl.b(objA);
                str2 = (String) objA;
                if (str2 == null) {
                    break;
                }
                if (str2 != null) {
                }
                return false;
            case 4:
                cschVar3 = (csch) csjbVar.a;
                fctl.b(objA);
                if (!((Boolean) objA).booleanValue()) {
                }
                break;
            case 5:
                cschVar3 = (csch) csjbVar.a;
                fctl.b(objA);
                csocVar = (csoc) objA;
                if (csocVar == null) {
                    break;
                }
                csnyVar = cschVar3.a;
                if (csnyVar != null) {
                    csjbVar.a = cschVar3;
                    csjbVar.d = 6;
                    objA = fdkfVarG.c(csjbVar);
                    break;
                }
                if (num != null) {
                    return false;
                }
                crtm crtmVar22 = crtm.a;
                csjbVar.a = crtmVar22;
                csjbVar.d = 8;
                objD = cschVar3.d(csjbVar);
                if (objD != fcylVar) {
                }
                return fcylVar;
            case 6:
                cschVar3 = (csch) csjbVar.a;
                fctl.b(objA);
                num = (Integer) objA;
                if (num != null) {
                }
                crtm crtmVar222 = crtm.a;
                csjbVar.a = crtmVar222;
                csjbVar.d = 8;
                objD = cschVar3.d(csjbVar);
                if (objD != fcylVar) {
                }
                return fcylVar;
            case 7:
                cschVar3 = (csch) csjbVar.a;
                fctl.b(objA);
                csef csefVar = (csef) objA;
                if (csefVar == null || csefVar.b || csefVar.c || csefVar.g > 0) {
                    return false;
                }
                crtm crtmVar2222 = crtm.a;
                csjbVar.a = crtmVar2222;
                csjbVar.d = 8;
                objD = cschVar3.d(csjbVar);
                if (objD != fcylVar) {
                }
                return fcylVar;
            case 8:
                crtmVar = (crtm) csjbVar.a;
                fctl.b(objA);
                if (crtmVar.a((alqm) objA)) {
                }
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object b(csch cschVar, fcxy fcxyVar) {
        return fdin.a(eicg.a(this.b), new csjc(null, this, cschVar), fcxyVar);
    }
}
