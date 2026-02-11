package defpackage;

import androidx.car.app.hardware.info.EnergyProfile;
import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class chge implements cgxk {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/pipeline/rcs/send/UnencryptedChatMessageConverterInterceptor");
    private final cmss b;
    private final awxo c;
    private final asro d;
    private final cgxm e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public chge(cmss cmssVar, awxo awxoVar, asro asroVar) {
        awxoVar.getClass();
        asroVar.getClass();
        this.b = cmssVar;
        this.c = awxoVar;
        this.d = asroVar;
        this.e = new cgxm("UnencryptedChatMessageConverterInterceptor");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cgxk
    public final cgxm a() {
        return this.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:53:0x0022 */
    /* JADX DEBUG: Method merged with bridge method: c(Ljava/lang/Object;Lfcxy;)Ljava/lang/Object; */
    /* JADX DEBUG: Multi-variable search result rejected for r14v0, resolved type: chfs */
    /* JADX DEBUG: Multi-variable search result rejected for r14v1, resolved type: chft */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v6, types: [chft] */
    @Override // defpackage.cgxk
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(chfs chfsVar, fcxy fcxyVar) throws Throwable {
        chgc chgcVar;
        chfr chfrVar;
        chfr chfrVar2;
        chft chftVar;
        aubq aubqVar;
        chft chftVar2;
        chfr chfrVar3;
        if (fcxyVar instanceof chgc) {
            chgcVar = (chgc) fcxyVar;
            int i = chgcVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                chgcVar.c = i - Integer.MIN_VALUE;
            } else {
                chgcVar = new chgc(this, fcxyVar);
            }
        }
        Object objD = chgcVar.a;
        Object obj = fcyl.a;
        int i2 = chgcVar.c;
        try {
            if (i2 == 0) {
                fctl.b(objD);
                if (chfsVar instanceof chfr) {
                    ekrw ekrwVarH = cgxj.a.h();
                    ekrwVarH.X(eksq.a, "BuglePipeline");
                    ekrd ekrdVar = (ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/pipeline/Interceptor$Companion", "checkSubjectType", EnergyProfile.EVCONNECTOR_TYPE_OTHER, "Interceptor.kt");
                    cgxm cgxmVar = this.e;
                    int i3 = fdcj.a;
                    ekrdVar.D("Running Interceptor %s. Subject is expected type %s", cgxmVar.a, new fdbi(chfr.class).c());
                    chfrVar = chfsVar;
                } else {
                    ekrw ekrwVarH2 = cgxj.a.h();
                    ekrwVarH2.X(eksq.a, "BuglePipeline");
                    ekrd ekrdVar2 = (ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/pipeline/Interceptor$Companion", "checkSubjectType", 110, "Interceptor.kt");
                    cgxm cgxmVar2 = this.e;
                    int i4 = fdcj.a;
                    ekrdVar2.I("Skipping Interceptor %s. Expected type is %s but received subject of type %s", cgxmVar2.a, new fdbi(chfr.class).c(), new fdbi(chfsVar.getClass()).c());
                    chfrVar = null;
                }
                chfrVar2 = chfrVar;
                if (chfrVar2 == null) {
                    return chfsVar;
                }
                chft chftVar3 = chfrVar2.a;
                if (!(chftVar3.e instanceof chff) || chfrVar2.b.b != null) {
                    return chfrVar2;
                }
                axcm axcmVar = chftVar3.b;
                chgcVar.d = chfrVar2;
                chgcVar.e = chftVar3;
                chgcVar.c = 1;
                objD = d(axcmVar, chgcVar);
                chftVar = chftVar3;
                if (objD != obj) {
                }
                return obj;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    chft chftVar4 = chgcVar.e;
                    chfrVar3 = chgcVar.d;
                    fctl.b(objD);
                    chfsVar = chftVar4;
                    return new chfr(chfsVar, chem.a(chfrVar3.b, null, (aubt) objD, null, 5));
                }
                aubq aubqVar2 = chgcVar.f;
                chft chftVar5 = chgcVar.e;
                chfr chfrVar4 = chgcVar.d;
                fctl.b(objD);
                aubqVar = aubqVar2;
                chftVar2 = chftVar5;
                chfrVar2 = chfrVar4;
                eiju eijuVarE = this.b.e(new cmpk(chftVar2.g, ((chff) chftVar2.e).a, false, aubqVar, chftVar2.i), (asrg) objD);
                eijuVarE.getClass();
                chgcVar.d = chfrVar2;
                chgcVar.e = chftVar2;
                chgcVar.f = null;
                chgcVar.c = 3;
                objD = fdxs.c(eijuVarE, chgcVar);
                if (objD != obj) {
                    chfrVar3 = chfrVar2;
                    chfsVar = chftVar2;
                    return new chfr(chfsVar, chem.a(chfrVar3.b, null, (aubt) objD, null, 5));
                }
                return obj;
            }
            chft chftVar6 = chgcVar.e;
            chfrVar2 = chgcVar.d;
            fctl.b(objD);
            chftVar = chftVar6;
            aubq aubqVar3 = (aubq) objD;
            if (aubqVar3 == null) {
                throw new IllegalStateException("Sending RCS message failed. No ChatEndpoint found for MyIdentity.");
            }
            asro asroVar = this.d;
            chft chftVar7 = chfrVar2.a;
            awjl awjlVar = chftVar7.c;
            axcm axcmVar2 = chftVar7.b;
            awpx awpxVar = chftVar7.d;
            chgcVar.d = chfrVar2;
            chgcVar.e = chftVar;
            chgcVar.f = aubqVar3;
            chgcVar.c = 2;
            Object objE = asroVar.e(awjlVar, axcmVar2, awpxVar, chgcVar);
            if (objE != obj) {
                aubqVar = aubqVar3;
                objD = objE;
                chftVar2 = chftVar;
                eiju eijuVarE2 = this.b.e(new cmpk(chftVar2.g, ((chff) chftVar2.e).a, false, aubqVar, chftVar2.i), (asrg) objD);
                eijuVarE2.getClass();
                chgcVar.d = chfrVar2;
                chgcVar.e = chftVar2;
                chgcVar.f = null;
                chgcVar.c = 3;
                objD = fdxs.c(eijuVarE2, chgcVar);
                if (objD != obj) {
                }
            }
            return obj;
        } catch (IllegalArgumentException e) {
            ekrw ekrwVarJ = a.j();
            ekrwVarJ.X(eksq.a, "BugleSending");
            ekrd ekrdVar3 = (ekrd) ((ekrd) ekrwVarJ).g(e);
            ekrdVar3.X(cqnc.f, chfsVar.g);
            ((ekrd) ekrdVar3.h("com/google/android/apps/messaging/shared/pipeline/rcs/send/UnencryptedChatMessageConverterInterceptor", "execute", 86, "UnencryptedChatMessageConverterInterceptor.kt")).q("Sending RCS Message failed.");
            return new chfq(chfsVar, 3, 3);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(axcm axcmVar, fcxy fcxyVar) throws Throwable {
        chgd chgdVar;
        Optional optionalE;
        if (fcxyVar instanceof chgd) {
            chgdVar = (chgd) fcxyVar;
            int i = chgdVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                chgdVar.c = i - Integer.MIN_VALUE;
            } else {
                chgdVar = new chgd(this, fcxyVar);
            }
        }
        Object objD = chgdVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = chgdVar.c;
        if (i2 == 0) {
            fctl.b(objD);
            awxo awxoVar = this.c;
            chgdVar.c = 1;
            objD = awxoVar.d(axcmVar, chgdVar);
            if (objD == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objD);
        }
        alqm alqmVar = (alqm) objD;
        if (alqmVar == null || (optionalE = alqmVar.e()) == null) {
            return null;
        }
        return (aubq) fdct.b(optionalE);
    }
}
