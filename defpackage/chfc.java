package defpackage;

import androidx.car.app.hardware.info.EnergyProfile;
import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class chfc implements cgxk {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/pipeline/rcs/send/EtouffeeChatMessageConverterInterceptor");
    private final awxo b;
    private final asro c;
    private final cgxm d;
    private final cmpn e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public chfc(cmpn cmpnVar, awxo awxoVar, asro asroVar) {
        awxoVar.getClass();
        asroVar.getClass();
        this.e = cmpnVar;
        this.b = awxoVar;
        this.c = asroVar;
        this.d = new cgxm("EtouffeeChatMessageConverterInterceptor");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cgxk
    public final cgxm a() {
        return this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: c(Ljava/lang/Object;Lfcxy;)Ljava/lang/Object; */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    @Override // defpackage.cgxk
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(chfs chfsVar, fcxy fcxyVar) throws Throwable {
        chfa chfaVar;
        chfs chfsVar2;
        chfr chfrVar;
        aubq aubqVar;
        chfr chfrVar2;
        chfr chfrVar3;
        if (fcxyVar instanceof chfa) {
            chfaVar = (chfa) fcxyVar;
            int i = chfaVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                chfaVar.c = i - Integer.MIN_VALUE;
            } else {
                chfaVar = new chfa(this, fcxyVar);
            }
        }
        Object objC = chfaVar.a;
        Object obj = fcyl.a;
        int i2 = chfaVar.c;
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
            chft chftVar = chfrVar4.a;
            if ((chftVar.e instanceof chff) && chfrVar4.b.b == null) {
                cbqz cbqzVar = chftVar.f.a;
                if (cbqzVar.f() && !cbqzVar.e()) {
                    chfaVar.d = chfrVar4;
                    chfaVar.c = 1;
                    Object objD = d(chftVar.b, chfaVar);
                    if (objD != obj) {
                        objC = objD;
                        chfrVar = chfrVar4;
                    }
                    return obj;
                }
            }
            return chfrVar4;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                chfrVar3 = chfaVar.d;
                try {
                    fctl.b(objC);
                    return new chfr(chfrVar3.a, chem.a(chfrVar3.b, null, (aubt) objC, null, 5));
                } catch (IllegalArgumentException e) {
                    e = e;
                    ekrw ekrwVarJ = a.j();
                    ekrwVarJ.X(eksq.a, "BugleSending");
                    ekrd ekrdVar3 = (ekrd) ((ekrd) ekrwVarJ).g(e);
                    chft chftVar2 = chfrVar3.a;
                    ekrdVar3.X(cqnc.f, chftVar2.g);
                    ((ekrd) ekrdVar3.h("com/google/android/apps/messaging/shared/pipeline/rcs/send/EtouffeeChatMessageConverterInterceptor", "execute", 93, "EtouffeeChatMessageConverterInterceptor.kt")).q("Sending RCS Message failed.");
                    return new chfq(chftVar2, 3, 3);
                }
            }
            aubq aubqVar2 = chfaVar.e;
            chfrVar2 = chfaVar.d;
            fctl.b(objC);
            aubqVar = aubqVar2;
            asrg asrgVar = (asrg) objC;
            try {
                cmpn cmpnVar = this.e;
                chft chftVar3 = chfrVar2.a;
                eiju eijuVarE = cmpnVar.e(new cmpk(chftVar3.g, ((chff) chftVar3.e).a, true, aubqVar, chftVar3.i), asrgVar);
                eijuVarE.getClass();
                chfaVar.d = chfrVar2;
                chfaVar.e = null;
                chfaVar.c = 3;
                objC = fdxs.c(eijuVarE, chfaVar);
                if (objC != obj) {
                    chfrVar3 = chfrVar2;
                    return new chfr(chfrVar3.a, chem.a(chfrVar3.b, null, (aubt) objC, null, 5));
                }
                return obj;
            } catch (IllegalArgumentException e2) {
                e = e2;
                chfrVar3 = chfrVar2;
                ekrw ekrwVarJ2 = a.j();
                ekrwVarJ2.X(eksq.a, "BugleSending");
                ekrd ekrdVar32 = (ekrd) ((ekrd) ekrwVarJ2).g(e);
                chft chftVar22 = chfrVar3.a;
                ekrdVar32.X(cqnc.f, chftVar22.g);
                ((ekrd) ekrdVar32.h("com/google/android/apps/messaging/shared/pipeline/rcs/send/EtouffeeChatMessageConverterInterceptor", "execute", 93, "EtouffeeChatMessageConverterInterceptor.kt")).q("Sending RCS Message failed.");
                return new chfq(chftVar22, 3, 3);
            }
        }
        chfrVar = chfaVar.d;
        fctl.b(objC);
        aubq aubqVar3 = (aubq) objC;
        if (aubqVar3 == null) {
            throw new IllegalStateException("Sending RCS message failed. No ChatEndpoint found for MyIdentity.");
        }
        asro asroVar = this.c;
        chft chftVar4 = chfrVar.a;
        awjl awjlVar = chftVar4.c;
        axcm axcmVar = chftVar4.b;
        awpx awpxVar = chftVar4.d;
        chfaVar.d = chfrVar;
        chfaVar.e = aubqVar3;
        chfaVar.c = 2;
        Object objE = asroVar.e(awjlVar, axcmVar, awpxVar, chfaVar);
        if (objE != obj) {
            aubqVar = aubqVar3;
            objC = objE;
            chfrVar2 = chfrVar;
            asrg asrgVar2 = (asrg) objC;
            cmpn cmpnVar2 = this.e;
            chft chftVar32 = chfrVar2.a;
            eiju eijuVarE2 = cmpnVar2.e(new cmpk(chftVar32.g, ((chff) chftVar32.e).a, true, aubqVar, chftVar32.i), asrgVar2);
            eijuVarE2.getClass();
            chfaVar.d = chfrVar2;
            chfaVar.e = null;
            chfaVar.c = 3;
            objC = fdxs.c(eijuVarE2, chfaVar);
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
        chfb chfbVar;
        Optional optionalE;
        if (fcxyVar instanceof chfb) {
            chfbVar = (chfb) fcxyVar;
            int i = chfbVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                chfbVar.c = i - Integer.MIN_VALUE;
            } else {
                chfbVar = new chfb(this, fcxyVar);
            }
        }
        Object objD = chfbVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = chfbVar.c;
        if (i2 == 0) {
            fctl.b(objD);
            awxo awxoVar = this.b;
            chfbVar.c = 1;
            objD = awxoVar.d(axcmVar, chfbVar);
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
