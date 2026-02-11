package defpackage;

import androidx.car.app.hardware.info.EnergyProfile;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class ched implements cgxk {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/pipeline/rcs/receive/TachygramMessageInterceptor");
    private final fcsu b;
    private final fcsu c;
    private final cgxm d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ched(fcsu fcsuVar, fcsu fcsuVar2) {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        this.b = fcsuVar;
        this.c = fcsuVar2;
        this.d = new cgxm("TachygramMessageInterceptor");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cgxk
    public final cgxm a() {
        return this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: c(Ljava/lang/Object;Lfcxy;)Ljava/lang/Object; */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00f3 A[Catch: eqcx -> 0x002d, TryCatch #1 {eqcx -> 0x002d, blocks: (B:12:0x0028, B:34:0x00ef, B:36:0x00f3, B:38:0x00f9), top: B:52:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00f9 A[Catch: eqcx -> 0x002d, TRY_LEAVE, TryCatch #1 {eqcx -> 0x002d, blocks: (B:12:0x0028, B:34:0x00ef, B:36:0x00f3, B:38:0x00f9), top: B:52:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.cgxk
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(chdq chdqVar, fcxy fcxyVar) throws Throwable {
        cheb chebVar;
        chdq chdqVar2;
        ezjj ezjjVar;
        eqcx e;
        fdci fdciVar;
        ezji ezjiVarB;
        Object obj;
        if (fcxyVar instanceof cheb) {
            chebVar = (cheb) fcxyVar;
            int i = chebVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                chebVar.c = i - Integer.MIN_VALUE;
            } else {
                chebVar = new cheb(this, fcxyVar);
            }
        }
        Object obj2 = chebVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = chebVar.c;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fdciVar = chebVar.e;
            ezjjVar = chebVar.d;
            try {
                fctl.b(obj2);
                obj = fdciVar.a;
                if (obj == null) {
                    return (chdp) obj;
                }
                fdbq.c("tachygramTransportMessage");
                return null;
            } catch (eqcx e2) {
                e = e2;
                ekrw ekrwVarJ = a.j();
                ekrwVarJ.X(eksq.a, "BugleTachygram");
                ekrd ekrdVar = (ekrd) ((ekrd) ekrwVarJ).g(e);
                ekrdVar.X(cqnc.e, ezjjVar.c);
                ekrd ekrdVar2 = (ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/pipeline/rcs/receive/TachygramMessageInterceptor", "execute", 57, "TachygramMessageInterceptor.kt");
                ezjiVarB = ezji.b(ezjjVar.d);
                if (ezjiVarB == null) {
                }
                ekrdVar2.t("Tachygram could not process incoming InboxMessage. Permanently failing message due to TachygramException. messageType: %s.", new dziu(ezjiVarB));
                return new chdo(3);
            }
        }
        fctl.b(obj2);
        if (chdqVar instanceof chdn) {
            ekrw ekrwVarH = cgxj.a.h();
            ekrwVarH.X(eksq.a, "BuglePipeline");
            ekrd ekrdVar3 = (ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/pipeline/Interceptor$Companion", "checkSubjectType", EnergyProfile.EVCONNECTOR_TYPE_OTHER, "Interceptor.kt");
            cgxm cgxmVar = this.d;
            int i3 = fdcj.a;
            ekrdVar3.D("Running Interceptor %s. Subject is expected type %s", cgxmVar.a, new fdbi(chdn.class).c());
            chdqVar2 = chdqVar;
        } else {
            ekrw ekrwVarH2 = cgxj.a.h();
            ekrwVarH2.X(eksq.a, "BuglePipeline");
            ekrd ekrdVar4 = (ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/pipeline/Interceptor$Companion", "checkSubjectType", 110, "Interceptor.kt");
            cgxm cgxmVar2 = this.d;
            int i4 = fdcj.a;
            ekrdVar4.I("Skipping Interceptor %s. Expected type is %s but received subject of type %s", cgxmVar2.a, new fdbi(chdn.class).c(), new fdbi(chdqVar.getClass()).c());
            chdqVar2 = null;
        }
        chdn chdnVar = (chdn) chdqVar2;
        if (chdnVar == null) {
            return chdqVar;
        }
        ezjj ezjjVar2 = chdnVar.a;
        ezji ezjiVarB2 = ezji.b(ezjjVar2.d);
        if (ezjiVarB2 == null) {
            ezjiVarB2 = ezji.UNRECOGNIZED;
        }
        if (ezjiVarB2 != ezji.TACHYGRAM_MESSAGE) {
            throw new IllegalArgumentException("TachygramMessageInterceptor should only be called for InboxMessages of type TACHYGRAM_MESSAGE.");
        }
        ((cmxn) this.b.b()).h(ezjjVar2.c);
        try {
            fdci fdciVar2 = new fdci();
            eqgb eqgbVarA = ((ahmd) this.c.b()).a(new chec(fdciVar2));
            chebVar.d = ezjjVar2;
            chebVar.e = fdciVar2;
            chebVar.c = 1;
            if (eqgbVarA.b(ezjjVar2, chebVar) == fcylVar) {
                return fcylVar;
            }
            fdciVar = fdciVar2;
            obj = fdciVar.a;
            if (obj == null) {
            }
        } catch (eqcx e3) {
            ezjjVar = ezjjVar2;
            e = e3;
            ekrw ekrwVarJ2 = a.j();
            ekrwVarJ2.X(eksq.a, "BugleTachygram");
            ekrd ekrdVar5 = (ekrd) ((ekrd) ekrwVarJ2).g(e);
            ekrdVar5.X(cqnc.e, ezjjVar.c);
            ekrd ekrdVar22 = (ekrd) ekrdVar5.h("com/google/android/apps/messaging/shared/pipeline/rcs/receive/TachygramMessageInterceptor", "execute", 57, "TachygramMessageInterceptor.kt");
            ezjiVarB = ezji.b(ezjjVar.d);
            if (ezjiVarB == null) {
                ezjiVarB = ezji.UNRECOGNIZED;
            }
            ekrdVar22.t("Tachygram could not process incoming InboxMessage. Permanently failing message due to TachygramException. messageType: %s.", new dziu(ezjiVarB));
            return new chdo(3);
        }
    }
}
