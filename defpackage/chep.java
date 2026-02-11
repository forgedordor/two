package defpackage;

import androidx.car.app.hardware.info.EnergyProfile;
import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class chep implements cgxk {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/pipeline/rcs/send/ConvertProtoToEncryptedChatMessageInterceptor");
    private final auiw b;
    private final auiw c;
    private final awxo d;
    private final asro e;
    private final cgxm f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public chep(auiw auiwVar, auiw auiwVar2, awxo awxoVar, asro asroVar) {
        awxoVar.getClass();
        asroVar.getClass();
        this.b = auiwVar;
        this.c = auiwVar2;
        this.d = awxoVar;
        this.e = asroVar;
        this.f = new cgxm("ConvertProtoToEncryptedChatMessageInterceptor");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cgxk
    public final cgxm a() {
        return this.f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: c(Ljava/lang/Object;Lfcxy;)Ljava/lang/Object; */
    /* JADX DEBUG: Multi-variable search result rejected for r0v20, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:50:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    @Override // defpackage.cgxk
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(chfs chfsVar, fcxy fcxyVar) throws Throwable {
        chen chenVar;
        chfs chfsVar2;
        chfr chfrVar;
        chfr chfrVar2;
        aubq aubqVar;
        auiw auiwVar;
        chfr chfrVar3;
        if (fcxyVar instanceof chen) {
            chenVar = (chen) fcxyVar;
            int i = chenVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                chenVar.d = i - Integer.MIN_VALUE;
            } else {
                chenVar = new chen(this, fcxyVar);
            }
        }
        chen chenVar2 = chenVar;
        Object objE = chenVar2.b;
        Object obj = fcyl.a;
        int i2 = chenVar2.d;
        if (i2 == 0) {
            fctl.b(objE);
            if (chfsVar instanceof chfr) {
                ekrw ekrwVarH = cgxj.a.h();
                ekrwVarH.X(eksq.a, "BuglePipeline");
                ekrd ekrdVar = (ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/pipeline/Interceptor$Companion", "checkSubjectType", EnergyProfile.EVCONNECTOR_TYPE_OTHER, "Interceptor.kt");
                cgxm cgxmVar = this.f;
                int i3 = fdcj.a;
                ekrdVar.D("Running Interceptor %s. Subject is expected type %s", cgxmVar.a, new fdbi(chfr.class).c());
                chfsVar2 = chfsVar;
            } else {
                ekrw ekrwVarH2 = cgxj.a.h();
                ekrwVarH2.X(eksq.a, "BuglePipeline");
                ekrd ekrdVar2 = (ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/pipeline/Interceptor$Companion", "checkSubjectType", 110, "Interceptor.kt");
                cgxm cgxmVar2 = this.f;
                int i4 = fdcj.a;
                ekrdVar2.I("Skipping Interceptor %s. Expected type is %s but received subject of type %s", cgxmVar2.a, new fdbi(chfr.class).c(), new fdbi(chfsVar.getClass()).c());
                chfsVar2 = null;
            }
            chfr chfrVar4 = (chfr) chfsVar2;
            if (chfrVar4 == null) {
                return chfsVar;
            }
            chft chftVar = chfrVar4.a;
            if (chftVar.e instanceof chfd) {
                chem chemVar = chfrVar4.b;
                if (chemVar.b == null) {
                    if (chemVar.a == null) {
                        throw new IllegalStateException("Sending RCS message failed because serializedContent was null. It must be set before ConvertProtoToEncryptedChatMessageInterceptor executes.");
                    }
                    chenVar2.e = chfrVar4;
                    chenVar2.d = 1;
                    Object objD = d(chftVar.b, chenVar2);
                    if (objD != obj) {
                        objE = objD;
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
                chfrVar3 = chenVar2.e;
                try {
                    fctl.b(objE);
                    auiv auivVar = (auiv) objE;
                    aubt aubtVar = auivVar.a;
                    eyga eygaVar = auivVar.b;
                    chft chftVar2 = chfrVar3.a;
                    return new chfr(new chft(chftVar2.a, chftVar2.b, chftVar2.c, chftVar2.d, 1, chftVar2.e, chftVar2.f, chftVar2.g, chftVar2.h, eygaVar), chem.a(chfrVar3.b, null, aubtVar, null, 5));
                } catch (IllegalArgumentException e) {
                    e = e;
                    ekrw ekrwVarJ = a.j();
                    ekrwVarJ.X(eksq.a, "BugleSending");
                    ekrd ekrdVar3 = (ekrd) ((ekrd) ekrwVarJ).g(e);
                    chft chftVar3 = chfrVar3.a;
                    ekrdVar3.X(cqnc.f, chftVar3.g);
                    ((ekrd) ekrdVar3.h("com/google/android/apps/messaging/shared/pipeline/rcs/send/ConvertProtoToEncryptedChatMessageInterceptor", "execute", 90, "ConvertProtoToEncryptedChatMessageInterceptor.kt")).q("Sending RCS Message failed.");
                    return new chfq(chftVar3, 3, 3);
                }
            }
            Object obj2 = chenVar2.a;
            aubq aubqVar2 = chenVar2.f;
            chfr chfrVar5 = chenVar2.e;
            fctl.b(objE);
            aubqVar = aubqVar2;
            chfrVar2 = chfrVar5;
            auiwVar = obj2;
            asrg asrgVar = (asrg) objE;
            try {
                chft chftVar4 = chfrVar2.a;
                basd basdVar = chftVar4.g;
                efnd efndVar = chfrVar2.b.a;
                eyga eygaVar2 = chftVar4.i;
                chenVar2.e = chfrVar2;
                chenVar2.f = null;
                chenVar2.a = null;
                chenVar2.d = 3;
                objE = auiwVar.a(basdVar, efndVar, eygaVar2, asrgVar, aubqVar, chenVar2);
                if (objE != obj) {
                    chfrVar3 = chfrVar2;
                    auiv auivVar2 = (auiv) objE;
                    aubt aubtVar2 = auivVar2.a;
                    eyga eygaVar3 = auivVar2.b;
                    chft chftVar22 = chfrVar3.a;
                    return new chfr(new chft(chftVar22.a, chftVar22.b, chftVar22.c, chftVar22.d, 1, chftVar22.e, chftVar22.f, chftVar22.g, chftVar22.h, eygaVar3), chem.a(chfrVar3.b, null, aubtVar2, null, 5));
                }
                return obj;
            } catch (IllegalArgumentException e2) {
                e = e2;
                chfrVar3 = chfrVar2;
                ekrw ekrwVarJ2 = a.j();
                ekrwVarJ2.X(eksq.a, "BugleSending");
                ekrd ekrdVar32 = (ekrd) ((ekrd) ekrwVarJ2).g(e);
                chft chftVar32 = chfrVar3.a;
                ekrdVar32.X(cqnc.f, chftVar32.g);
                ((ekrd) ekrdVar32.h("com/google/android/apps/messaging/shared/pipeline/rcs/send/ConvertProtoToEncryptedChatMessageInterceptor", "execute", 90, "ConvertProtoToEncryptedChatMessageInterceptor.kt")).q("Sending RCS Message failed.");
                return new chfq(chftVar32, 3, 3);
            }
        }
        chfrVar = chenVar2.e;
        fctl.b(objE);
        aubq aubqVar3 = (aubq) objE;
        if (aubqVar3 == null) {
            throw new IllegalStateException("Sending RCS message failed. No ChatEndpoint found for MyIdentity.");
        }
        chft chftVar5 = chfrVar.a;
        auiw auiwVar2 = chftVar5.f.a.f() ? this.b : this.c;
        asro asroVar = this.e;
        awjl awjlVar = chftVar5.c;
        axcm axcmVar = chftVar5.b;
        awpx awpxVar = chftVar5.d;
        chenVar2.e = chfrVar;
        chenVar2.f = aubqVar3;
        chenVar2.a = auiwVar2;
        chenVar2.d = 2;
        objE = asroVar.e(awjlVar, axcmVar, awpxVar, chenVar2);
        if (objE != obj) {
            chfrVar2 = chfrVar;
            aubqVar = aubqVar3;
            auiwVar = auiwVar2;
            asrg asrgVar2 = (asrg) objE;
            chft chftVar42 = chfrVar2.a;
            basd basdVar2 = chftVar42.g;
            efnd efndVar2 = chfrVar2.b.a;
            eyga eygaVar22 = chftVar42.i;
            chenVar2.e = chfrVar2;
            chenVar2.f = null;
            chenVar2.a = null;
            chenVar2.d = 3;
            objE = auiwVar.a(basdVar2, efndVar2, eygaVar22, asrgVar2, aubqVar, chenVar2);
            if (objE != obj) {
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
        cheo cheoVar;
        Optional optionalE;
        if (fcxyVar instanceof cheo) {
            cheoVar = (cheo) fcxyVar;
            int i = cheoVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cheoVar.c = i - Integer.MIN_VALUE;
            } else {
                cheoVar = new cheo(this, fcxyVar);
            }
        }
        Object objD = cheoVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cheoVar.c;
        if (i2 == 0) {
            fctl.b(objD);
            awxo awxoVar = this.d;
            cheoVar.c = 1;
            objD = awxoVar.d(axcmVar, cheoVar);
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
