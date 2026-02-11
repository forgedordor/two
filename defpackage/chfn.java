package defpackage;

import androidx.car.app.hardware.info.EnergyProfile;
import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class chfn implements cgxk {
    private final cmnp a;
    private final awxo b;
    private final asro c;
    private final cgxm d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public chfn(cmnp cmnpVar, awxo awxoVar, asro asroVar) {
        cmnpVar.getClass();
        awxoVar.getClass();
        asroVar.getClass();
        this.a = cmnpVar;
        this.b = awxoVar;
        this.c = asroVar;
        this.d = new cgxm("SendChatMessageInterceptor");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cgxk
    public final cgxm a() {
        return this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: c(Ljava/lang/Object;Lfcxy;)Ljava/lang/Object; */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    @Override // defpackage.cgxk
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(chfs chfsVar, fcxy fcxyVar) throws Throwable {
        chfl chflVar;
        chfs chfsVar2;
        chfr chfrVar;
        aubq aubqVar;
        chfr chfrVar2;
        chfr chfrVar3;
        chvf chvfVarK;
        if (fcxyVar instanceof chfl) {
            chflVar = (chfl) fcxyVar;
            int i = chflVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                chflVar.c = i - Integer.MIN_VALUE;
            } else {
                chflVar = new chfl(this, fcxyVar);
            }
        }
        Object objC = chflVar.a;
        Object obj = fcyl.a;
        int i2 = chflVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            if (chfsVar instanceof chfr) {
                ekrw ekrwVarH = cgxj.a.h();
                ekrwVarH.X(eksq.a, "BuglePipeline");
                ekrd ekrdVar = (ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/pipeline/Interceptor$Companion", "checkSubjectType", EnergyProfile.EVCONNECTOR_TYPE_OTHER, "Interceptor.kt");
                cgxm cgxmVar = this.d;
                int i3 = fdcj.a;
                ekrdVar.D("Running Interceptor %s. Subject is expected type %s", cgxmVar.a, new fdbi(chfr.class).c());
                chfsVar2 = chfsVar;
            } else {
                ekrw ekrwVarH2 = cgxj.a.h();
                ekrwVarH2.X(eksq.a, "BuglePipeline");
                ekrd ekrdVar2 = (ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/pipeline/Interceptor$Companion", "checkSubjectType", 110, "Interceptor.kt");
                cgxm cgxmVar2 = this.d;
                int i4 = fdcj.a;
                ekrdVar2.I("Skipping Interceptor %s. Expected type is %s but received subject of type %s", cgxmVar2.a, new fdbi(chfr.class).c(), new fdbi(chfsVar.getClass()).c());
                chfsVar2 = null;
            }
            chfr chfrVar4 = (chfr) chfsVar2;
            if (chfrVar4 == null) {
                return chfsVar;
            }
            chem chemVar = chfrVar4.b;
            if (chemVar.b == null) {
                throw new IllegalStateException("Sending RCS message failed because chatMessageContent was null. It must be set before SendChatMessageInterceptor executes.");
            }
            if (chemVar.c == null) {
                throw new IllegalStateException("Sending RCS message failed because opaqueData was null. It must be set before SendChatMessageInterceptor executes.");
            }
            chft chftVar = chfrVar4.a;
            chflVar.d = chfrVar4;
            chflVar.c = 1;
            Object objD = d(chftVar.b, chflVar);
            if (objD != obj) {
                objC = objD;
                chfrVar = chfrVar4;
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                chfrVar3 = chflVar.d;
                try {
                    fctl.b(objC);
                    chvfVarK = this.a.b((augz) objC);
                } catch (Exception e) {
                    e = e;
                    chvfVarK = cmnp.k(e, chfrVar3.a.g, 8);
                    return new chfp(chfrVar3.a, chvfVarK);
                }
                return new chfp(chfrVar3.a, chvfVarK);
            }
            aubq aubqVar2 = chflVar.e;
            chfrVar2 = chflVar.d;
            fctl.b(objC);
            aubqVar = aubqVar2;
            asrg asrgVar = (asrg) objC;
            try {
                cmnp cmnpVar = this.a;
                chft chftVar2 = chfrVar2.a;
                basd basdVar = chftVar2.g;
                chem chemVar2 = chfrVar2.b;
                eiju eijuVarE = cmnpVar.e(basdVar, chemVar2.b, chftVar2.i, asrgVar, chemVar2.c, chftVar2.f.b, aubqVar);
                chflVar.d = chfrVar2;
                chflVar.e = null;
                chflVar.c = 3;
                objC = fdxs.c(eijuVarE, chflVar);
            } catch (Exception e2) {
                e = e2;
                chfrVar3 = chfrVar2;
                chvfVarK = cmnp.k(e, chfrVar3.a.g, 8);
                return new chfp(chfrVar3.a, chvfVarK);
            }
            if (objC != obj) {
                chfrVar3 = chfrVar2;
                chvfVarK = this.a.b((augz) objC);
                return new chfp(chfrVar3.a, chvfVarK);
            }
            return obj;
        }
        chfrVar = chflVar.d;
        fctl.b(objC);
        aubq aubqVar3 = (aubq) objC;
        if (aubqVar3 == null) {
            throw new IllegalStateException("Sending RCS message failed. No ChatEndpoint found for MyIdentity.");
        }
        asro asroVar = this.c;
        chft chftVar3 = chfrVar.a;
        awjl awjlVar = chftVar3.c;
        axcm axcmVar = chftVar3.b;
        awpx awpxVar = chftVar3.d;
        chflVar.d = chfrVar;
        chflVar.e = aubqVar3;
        chflVar.c = 2;
        Object objE = asroVar.e(awjlVar, axcmVar, awpxVar, chflVar);
        if (objE != obj) {
            aubqVar = aubqVar3;
            objC = objE;
            chfrVar2 = chfrVar;
            asrg asrgVar2 = (asrg) objC;
            cmnp cmnpVar2 = this.a;
            chft chftVar22 = chfrVar2.a;
            basd basdVar2 = chftVar22.g;
            chem chemVar22 = chfrVar2.b;
            eiju eijuVarE2 = cmnpVar2.e(basdVar2, chemVar22.b, chftVar22.i, asrgVar2, chemVar22.c, chftVar22.f.b, aubqVar);
            chflVar.d = chfrVar2;
            chflVar.e = null;
            chflVar.c = 3;
            objC = fdxs.c(eijuVarE2, chflVar);
            if (objC != obj) {
            }
        }
        return obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(axcm axcmVar, fcxy fcxyVar) throws Throwable {
        chfm chfmVar;
        Optional optionalE;
        if (fcxyVar instanceof chfm) {
            chfmVar = (chfm) fcxyVar;
            int i = chfmVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                chfmVar.c = i - Integer.MIN_VALUE;
            } else {
                chfmVar = new chfm(this, fcxyVar);
            }
        }
        Object objD = chfmVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = chfmVar.c;
        if (i2 == 0) {
            fctl.b(objD);
            awxo awxoVar = this.b;
            chfmVar.c = 1;
            objD = awxoVar.d(axcmVar, chfmVar);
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
