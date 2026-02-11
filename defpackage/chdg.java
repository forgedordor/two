package defpackage;

import androidx.car.app.hardware.info.EnergyProfile;
import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class chdg implements cgxk {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/pipeline/rcs/groups/join/interceptors/RcsGroupJoinGrpcInterceptor");
    private final fcsu b;
    private final fcsu c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public chdg(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4) {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        this.b = fcsuVar;
        this.c = fcsuVar3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cgxk
    public final cgxm a() {
        return new cgxm("RcsGroupJoinGrpcInterceptor");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: c(Ljava/lang/Object;Lfcxy;)Ljava/lang/Object; */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.cgxk
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(chdj chdjVar, fcxy fcxyVar) throws Throwable {
        chdf chdfVar;
        chdj chdjVar2;
        if (fcxyVar instanceof chdf) {
            chdfVar = (chdf) fcxyVar;
            int i = chdfVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                chdfVar.c = i - Integer.MIN_VALUE;
            } else {
                chdfVar = new chdf(this, fcxyVar);
            }
        }
        Object objE = chdfVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = chdfVar.c;
        if (i2 == 0) {
            fctl.b(objE);
            if (chdjVar instanceof chdh) {
                ekrw ekrwVarH = cgxj.a.h();
                ekrwVarH.X(eksq.a, "BuglePipeline");
                ekrd ekrdVar = (ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/pipeline/Interceptor$Companion", "checkSubjectType", EnergyProfile.EVCONNECTOR_TYPE_OTHER, "Interceptor.kt");
                String str = new cgxm("RcsGroupJoinGrpcInterceptor").a;
                int i3 = fdcj.a;
                ekrdVar.D("Running Interceptor %s. Subject is expected type %s", str, new fdbi(chdh.class).c());
                chdjVar2 = chdjVar;
            } else {
                ekrw ekrwVarH2 = cgxj.a.h();
                ekrwVarH2.X(eksq.a, "BuglePipeline");
                ekrd ekrdVar2 = (ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/pipeline/Interceptor$Companion", "checkSubjectType", 110, "Interceptor.kt");
                String str2 = new cgxm("RcsGroupJoinGrpcInterceptor").a;
                int i4 = fdcj.a;
                ekrdVar2.I("Skipping Interceptor %s. Expected type is %s but received subject of type %s", str2, new fdbi(chdh.class).c(), new fdbi(chdjVar.getClass()).c());
                chdjVar2 = null;
            }
            if (((chdh) chdjVar2) == null) {
                return chdjVar;
            }
            throw null;
        }
        try {
            if (i2 == 1) {
                fctl.b(objE);
                chdfVar.c = 2;
                cnlh cnlhVar = (cnlh) this.b.b();
                Object objB = this.c.b();
                objB.getClass();
                objE = cnlhVar.e((aubq) objE, (eqfh) fdct.b((Optional) objB), chdfVar);
                if (objE == fcylVar) {
                    return fcylVar;
                }
            } else {
                if (i2 != 2) {
                    if (i2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    fctl.b(objE);
                    throw null;
                }
                fctl.b(objE);
            }
            throw null;
        } catch (eqgc e) {
            ekrw ekrwVarJ = a.j();
            ekrwVarJ.X(eksq.a, "BugleGroupManagement");
            ((ekrd) ((ekrd) ekrwVarJ).g(e).h("com/google/android/apps/messaging/shared/pipeline/rcs/groups/join/interceptors/RcsGroupJoinGrpcInterceptor", "execute", 59, "RcsGroupJoinGrpcInterceptor.kt")).q("Failed to join an RCS group via invite link");
            return new chdi(e.c);
        }
    }
}
