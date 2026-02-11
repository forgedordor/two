package defpackage;

import androidx.car.app.hardware.info.EnergyProfile;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class chdl implements cgxk {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/pipeline/rcs/receive/IncomingChatApiInterceptor");
    private final fcsu b;
    private final cgxm c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public chdl(fcsu fcsuVar, fcsu fcsuVar2) {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        this.b = fcsuVar;
        this.c = new cgxm("IncomingChatApiInterceptor");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cgxk
    public final cgxm a() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: c(Ljava/lang/Object;Lfcxy;)Ljava/lang/Object; */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.cgxk
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(chdq chdqVar, fcxy fcxyVar) throws Throwable {
        chdk chdkVar;
        chdq chdqVar2;
        chdm chdmVar;
        if (fcxyVar instanceof chdk) {
            chdkVar = (chdk) fcxyVar;
            int i = chdkVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                chdkVar.c = i - Integer.MIN_VALUE;
            } else {
                chdkVar = new chdk(this, fcxyVar);
            }
        }
        Object obj = chdkVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = chdkVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            if (chdqVar instanceof chdm) {
                ekrw ekrwVarH = cgxj.a.h();
                ekrwVarH.X(eksq.a, "BuglePipeline");
                ekrd ekrdVar = (ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/pipeline/Interceptor$Companion", "checkSubjectType", EnergyProfile.EVCONNECTOR_TYPE_OTHER, "Interceptor.kt");
                cgxm cgxmVar = this.c;
                int i3 = fdcj.a;
                ekrdVar.D("Running Interceptor %s. Subject is expected type %s", cgxmVar.a, new fdbi(chdm.class).c());
                chdqVar2 = chdqVar;
            } else {
                ekrw ekrwVarH2 = cgxj.a.h();
                ekrwVarH2.X(eksq.a, "BuglePipeline");
                ekrd ekrdVar2 = (ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/pipeline/Interceptor$Companion", "checkSubjectType", 110, "Interceptor.kt");
                cgxm cgxmVar2 = this.c;
                int i4 = fdcj.a;
                ekrdVar2.I("Skipping Interceptor %s. Expected type is %s but received subject of type %s", cgxmVar2.a, new fdbi(chdm.class).c(), new fdbi(chdqVar.getClass()).c());
                chdqVar2 = null;
            }
            chdm chdmVar2 = (chdm) chdqVar2;
            if (chdmVar2 == null) {
                return chdqVar;
            }
            eiju eijuVarF = ((asrc) this.b.b()).f(chdmVar2.a);
            eijuVarF.getClass();
            chdkVar.d = chdmVar2;
            chdkVar.c = 1;
            Object objC = fdxs.c(eijuVarF, chdkVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
            obj = objC;
            chdmVar = chdmVar2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            chdmVar = chdkVar.d;
            fctl.b(obj);
        }
        aubl aublVar = (aubl) obj;
        ekrg ekrgVar = a;
        ekrw ekrwVarH3 = ekrgVar.h();
        ekrz ekrzVar = eksq.a;
        ekrwVarH3.X(ekrzVar, "BugleTachygram");
        ekrd ekrdVar3 = (ekrd) ekrwVarH3;
        ekrz ekrzVar2 = atnw.b;
        aubk aubkVarB = aubk.b(aublVar.c);
        if (aubkVarB == null) {
            aubkVarB = aubk.UNKNOWN_STATUS;
        }
        ekrdVar3.X(ekrzVar2, aubkVarB);
        ekrdVar3.X(cqnc.e, chdmVar.a.j);
        ((ekrd) ekrdVar3.h("com/google/android/apps/messaging/shared/pipeline/rcs/receive/IncomingChatApiInterceptor", "execute", 48, "IncomingChatApiInterceptor.kt")).q("IncomingChatApi has finished processing the message.");
        aubk aubkVarB2 = aubk.b(aublVar.c);
        if (aubkVarB2 == null) {
            aubkVarB2 = aubk.UNKNOWN_STATUS;
        }
        aubkVarB2.getClass();
        int iOrdinal = aubkVarB2.ordinal();
        if (iOrdinal == 1) {
            return new chdo(1);
        }
        if (iOrdinal == 3) {
            return new chdo(2);
        }
        ekrw ekrwVarJ = ekrgVar.j();
        ekrwVarJ.X(ekrzVar, "BugleTachygram");
        ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/pipeline/rcs/receive/IncomingChatApiInterceptor", "chatApiResultToPipelineResult", 60, "IncomingChatApiInterceptor.kt")).t("IncomingChatApi returned unexpected status: %s", aubkVarB2);
        return new chdo(3);
    }
}
