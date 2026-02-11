package defpackage;

import androidx.car.app.hardware.info.EnergyProfile;
import j$.time.Instant;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class chea implements cgxk {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/pipeline/rcs/receive/TachygramChatApiAdapterInterceptor");
    private final fcsu b;
    private final cgxm c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public chea(fcsu fcsuVar) {
        fcsuVar.getClass();
        this.b = fcsuVar;
        this.c = new cgxm("TachygramChatApiAdapterInterceptor");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cgxk
    public final cgxm a() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: c(Ljava/lang/Object;Lfcxy;)Ljava/lang/Object; */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.cgxk
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(chdq chdqVar, fcxy fcxyVar) throws Throwable {
        chdz chdzVar;
        chdq chdqVar2;
        cnfx e;
        chdp chdpVar;
        if (fcxyVar instanceof chdz) {
            chdzVar = (chdz) fcxyVar;
            int i = chdzVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                chdzVar.c = i - Integer.MIN_VALUE;
            } else {
                chdzVar = new chdz(this, fcxyVar);
            }
        }
        Object obj = chdzVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = chdzVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            if (chdqVar instanceof chdp) {
                ekrw ekrwVarH = cgxj.a.h();
                ekrwVarH.X(eksq.a, "BuglePipeline");
                ekrd ekrdVar = (ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/pipeline/Interceptor$Companion", "checkSubjectType", EnergyProfile.EVCONNECTOR_TYPE_OTHER, "Interceptor.kt");
                cgxm cgxmVar = this.c;
                int i3 = fdcj.a;
                ekrdVar.D("Running Interceptor %s. Subject is expected type %s", cgxmVar.a, new fdbi(chdp.class).c());
                chdqVar2 = chdqVar;
            } else {
                ekrw ekrwVarH2 = cgxj.a.h();
                ekrwVarH2.X(eksq.a, "BuglePipeline");
                ekrd ekrdVar2 = (ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/pipeline/Interceptor$Companion", "checkSubjectType", 110, "Interceptor.kt");
                cgxm cgxmVar2 = this.c;
                int i4 = fdcj.a;
                ekrdVar2.I("Skipping Interceptor %s. Expected type is %s but received subject of type %s", cgxmVar2.a, new fdbi(chdp.class).c(), new fdbi(chdqVar.getClass()).c());
                chdqVar2 = null;
            }
            chdp chdpVar2 = (chdp) chdqVar2;
            if (chdpVar2 == null) {
                return chdqVar;
            }
            try {
                cnhg cnhgVar = (cnhg) this.b.b();
                List list = chdpVar2.a;
                eqeq eqeqVar = chdpVar2.b;
                Instant instant = chdpVar2.c;
                chdzVar.d = chdpVar2;
                chdzVar.c = 1;
                Object objB = cnhgVar.b(list, eqeqVar, instant, chdzVar);
                if (objB == fcylVar) {
                    return fcylVar;
                }
                obj = objB;
                chdpVar = chdpVar2;
            } catch (cnfx e2) {
                e = e2;
                chdpVar = chdpVar2;
                ekrw ekrwVarJ = a.j();
                ekrwVarJ.X(eksq.a, "BugleTachygram");
                ekrd ekrdVar3 = (ekrd) ((ekrd) ekrwVarJ).g(e);
                eqeq eqeqVar2 = chdpVar.b;
                ekrdVar3.X(cqnc.e, eqeqVar2.a);
                ekrd ekrdVar4 = (ekrd) ekrdVar3.h("com/google/android/apps/messaging/shared/pipeline/rcs/receive/TachygramChatApiAdapterInterceptor", "execute", 51, "TachygramChatApiAdapterInterceptor.kt");
                boolean z = e.a;
                ekrdVar4.D("Tachygram could not process incoming InboxMessage. Failed with TachygramProcessingException. isPermanent: %s. messageType: %s.", new dzir(z), new dziu(eqeqVar2.d));
                return new chdo(true == z ? 2 : 3);
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            chdpVar = chdzVar.d;
            try {
                fctl.b(obj);
            } catch (cnfx e3) {
                e = e3;
                ekrw ekrwVarJ2 = a.j();
                ekrwVarJ2.X(eksq.a, "BugleTachygram");
                ekrd ekrdVar32 = (ekrd) ((ekrd) ekrwVarJ2).g(e);
                eqeq eqeqVar22 = chdpVar.b;
                ekrdVar32.X(cqnc.e, eqeqVar22.a);
                ekrd ekrdVar42 = (ekrd) ekrdVar32.h("com/google/android/apps/messaging/shared/pipeline/rcs/receive/TachygramChatApiAdapterInterceptor", "execute", 51, "TachygramChatApiAdapterInterceptor.kt");
                boolean z2 = e.a;
                ekrdVar42.D("Tachygram could not process incoming InboxMessage. Failed with TachygramProcessingException. isPermanent: %s. messageType: %s.", new dzir(z2), new dziu(eqeqVar22.d));
                return new chdo(true == z2 ? 2 : 3);
            }
        }
        return new chdm((aufh) obj);
    }
}
