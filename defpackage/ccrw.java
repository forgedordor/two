package defpackage;

import androidx.car.app.hardware.info.EnergyProfile;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class ccrw implements cgxk {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/e2ee/mls/outgoing/MlsChatMessageConverterInterceptor");
    private final ccap b;
    private final ccpm c;
    private final asro d;
    private final cgxm e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ccrw(ccap ccapVar, ccpm ccpmVar, asro asroVar) {
        ccapVar.getClass();
        ccpmVar.getClass();
        asroVar.getClass();
        this.b = ccapVar;
        this.c = ccpmVar;
        this.d = asroVar;
        this.e = new cgxm("MlsChatMessageConverterInterceptor");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cgxk
    public final cgxm a() {
        return this.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: c(Ljava/lang/Object;Lfcxy;)Ljava/lang/Object; */
    /* JADX DEBUG: Multi-variable search result rejected for r1v18, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0161, code lost:
    
        if (r15 == r0) goto L57;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.cgxk
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(chfs chfsVar, fcxy fcxyVar) throws Throwable {
        ccru ccruVar;
        chfs chfsVar2;
        String str;
        chfr chfrVar;
        Object obj;
        asrg asrgVar;
        ccep ccepVar;
        chfr chfrVar2;
        Object obj2;
        ccap ccapVar;
        if (fcxyVar instanceof ccru) {
            ccruVar = (ccru) fcxyVar;
            int i = ccruVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                ccruVar.f = i - Integer.MIN_VALUE;
            } else {
                ccruVar = new ccru(this, fcxyVar);
            }
        }
        ccru ccruVar2 = ccruVar;
        Object objA = ccruVar2.d;
        fcyl fcylVar = fcyl.a;
        int i2 = ccruVar2.f;
        if (i2 == 0) {
            fctl.b(objA);
            if (chfsVar instanceof chfr) {
                ekrw ekrwVarH = cgxj.a.h();
                ekrwVarH.X(eksq.a, "BuglePipeline");
                ekrd ekrdVar = (ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/pipeline/Interceptor$Companion", "checkSubjectType", EnergyProfile.EVCONNECTOR_TYPE_OTHER, "Interceptor.kt");
                cgxm cgxmVar = this.e;
                int i3 = fdcj.a;
                ekrdVar.D("Running Interceptor %s. Subject is expected type %s", cgxmVar.a, new fdbi(chfr.class).c());
                chfsVar2 = chfsVar;
            } else {
                ekrw ekrwVarH2 = cgxj.a.h();
                ekrwVarH2.X(eksq.a, "BuglePipeline");
                ekrd ekrdVar2 = (ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/pipeline/Interceptor$Companion", "checkSubjectType", 110, "Interceptor.kt");
                cgxm cgxmVar2 = this.e;
                int i4 = fdcj.a;
                ekrdVar2.I("Skipping Interceptor %s. Expected type is %s but received subject of type %s", cgxmVar2.a, new fdbi(chfr.class).c(), new fdbi(chfsVar.getClass()).c());
                chfsVar2 = null;
            }
            chfr chfrVar3 = (chfr) chfsVar2;
            if (chfrVar3 != null) {
                chft chftVar = chfrVar3.a;
                chfg chfgVar = chftVar.e;
                if (chfgVar instanceof chff) {
                    if (chfrVar3.b.b == null) {
                        chfo chfoVar = chftVar.f;
                        if (chfoVar.a.e()) {
                            cbqx cbqxVar = chfoVar.c;
                            str = cbqxVar != null ? cbqxVar.a : null;
                            if (str == null) {
                                throw new IllegalStateException("Sending RCS message failed. No MlsEncryptionId supplied for MLS encrypted message.");
                            }
                            asro asroVar = this.d;
                            ccruVar2.g = chfrVar3;
                            ccruVar2.a = chfgVar;
                            ccruVar2.b = str;
                            ccruVar2.f = 1;
                            Object objE = asroVar.e(chftVar.c, chftVar.b, chftVar.d, ccruVar2);
                            if (objE != fcylVar) {
                                chfrVar = chfrVar3;
                                objA = objE;
                                obj = chfgVar;
                            }
                            return fcylVar;
                        }
                    }
                    return chfrVar3;
                }
            }
            return chfsVar;
        }
        if (i2 == 1) {
            str = (String) ccruVar2.b;
            obj = ccruVar2.a;
            chfrVar = ccruVar2.g;
            fctl.b(objA);
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                chfrVar2 = ccruVar2.g;
                fctl.b(objA);
                ccad ccadVar = (ccad) objA;
                if (ccadVar instanceof ccab) {
                    return new chfr(chfrVar2.a, chem.a(chfrVar2.b, null, ((ccab) ccadVar).a.c, null, 5));
                }
                if (!(ccadVar instanceof ccac) && !(ccadVar instanceof ccaa)) {
                    throw new fctg();
                }
                ekrw ekrwVarH3 = a.h();
                ekrwVarH3.X(eksq.a, "BugleE2eeMls");
                ekrd ekrdVar3 = (ekrd) ekrwVarH3;
                chft chftVar2 = chfrVar2.a;
                ekrdVar3.X(cqnc.e, chftVar2.g.f());
                ((ekrd) ekrdVar3.h("com/google/android/apps/messaging/shared/e2ee/mls/outgoing/MlsChatMessageConverterInterceptor", "execute", 98, "MlsChatMessageConverterInterceptor.kt")).q("NO_RETRY for the message encryption pipeline.");
                return new chfq(chftVar2, 3, 3);
            }
            ccep ccepVar2 = ccruVar2.h;
            Object obj3 = ccruVar2.c;
            asrg asrgVar2 = (asrg) ccruVar2.b;
            obj2 = ccruVar2.a;
            chfr chfrVar4 = ccruVar2.g;
            fctl.b(objA);
            asrgVar = asrgVar2;
            ccepVar = ccepVar2;
            chfrVar2 = chfrVar4;
            ccapVar = obj3;
            chft chftVar3 = chfrVar2.a;
            basd basdVar = chftVar3.g;
            chfg chfgVar2 = chftVar3.e;
            eyga eygaVar = chftVar3.i;
            basd basdVar2 = basd.a;
            aubx aubxVarA = auby.a(chfgVar2.a());
            ccrv ccrvVar = new ccrv((chfg) obj2, null);
            ccruVar2.g = chfrVar2;
            ccruVar2.a = null;
            ccruVar2.b = null;
            ccruVar2.c = null;
            ccruVar2.h = null;
            ccruVar2.f = 3;
            objA = ccapVar.a(ccepVar, (ccpl) objA, basdVar, basdVar2, aubxVarA, asrgVar, eygaVar, null, ccrvVar, ccruVar2);
        }
        ccap ccapVar2 = this.b;
        asrg asrgVar3 = (asrg) objA;
        ccep ccepVar3 = new ccep(str);
        ccpm ccpmVar = this.c;
        axcm axcmVar = chfrVar.a.b;
        ccruVar2.g = chfrVar;
        ccruVar2.a = obj;
        ccruVar2.b = asrgVar3;
        ccruVar2.c = ccapVar2;
        ccruVar2.h = ccepVar3;
        ccruVar2.f = 2;
        Object objB = ccpmVar.b(axcmVar, ccruVar2);
        if (objB != fcylVar) {
            asrgVar = asrgVar3;
            ccepVar = ccepVar3;
            objA = objB;
            chfrVar2 = chfrVar;
            obj2 = obj;
            ccapVar = ccapVar2;
            chft chftVar32 = chfrVar2.a;
            basd basdVar3 = chftVar32.g;
            chfg chfgVar22 = chftVar32.e;
            eyga eygaVar2 = chftVar32.i;
            basd basdVar22 = basd.a;
            aubx aubxVarA2 = auby.a(chfgVar22.a());
            ccrv ccrvVar2 = new ccrv((chfg) obj2, null);
            ccruVar2.g = chfrVar2;
            ccruVar2.a = null;
            ccruVar2.b = null;
            ccruVar2.c = null;
            ccruVar2.h = null;
            ccruVar2.f = 3;
            objA = ccapVar.a(ccepVar, (ccpl) objA, basdVar3, basdVar22, aubxVarA2, asrgVar, eygaVar2, null, ccrvVar2, ccruVar2);
        }
        return fcylVar;
    }
}
