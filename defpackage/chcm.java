package defpackage;

import androidx.car.app.hardware.info.EnergyProfile;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class chcm implements cgxk {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/pipeline/rcs/groups/invite/interceptors/RcsGroupInviteLinkPreconditionsInterceptor");
    private final fcsu b;
    private final fcsu c;
    private final fcsu d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public chcm(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3) {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        this.b = fcsuVar;
        this.c = fcsuVar2;
        this.d = fcsuVar3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cgxk
    public final cgxm a() {
        return new cgxm("RcsGroupInviteLinkPreconditionsInterceptor");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: c(Ljava/lang/Object;Lfcxy;)Ljava/lang/Object; */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01b3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    @Override // defpackage.cgxk
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(chda chdaVar, fcxy fcxyVar) throws Throwable {
        chcj chcjVar;
        chda chdaVar2;
        awpx awpxVar;
        Object obj;
        axcm axcmVar;
        awpx awpxVar2;
        Object obj2;
        if (fcxyVar instanceof chcj) {
            chcjVar = (chcj) fcxyVar;
            int i = chcjVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                chcjVar.d = i - Integer.MIN_VALUE;
            } else {
                chcjVar = new chcj(this, fcxyVar);
            }
        }
        Object objE = chcjVar.b;
        Object obj3 = fcyl.a;
        int i2 = chcjVar.d;
        if (i2 == 0) {
            fctl.b(objE);
            if (chdaVar instanceof chcy) {
                ekrw ekrwVarH = cgxj.a.h();
                ekrwVarH.X(eksq.a, "BuglePipeline");
                ekrd ekrdVar = (ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/pipeline/Interceptor$Companion", "checkSubjectType", EnergyProfile.EVCONNECTOR_TYPE_OTHER, "Interceptor.kt");
                String str = new cgxm("RcsGroupInviteLinkPreconditionsInterceptor").a;
                int i3 = fdcj.a;
                ekrdVar.D("Running Interceptor %s. Subject is expected type %s", str, new fdbi(chcy.class).c());
                chdaVar2 = chdaVar;
            } else {
                ekrw ekrwVarH2 = cgxj.a.h();
                ekrwVarH2.X(eksq.a, "BuglePipeline");
                ekrd ekrdVar2 = (ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/pipeline/Interceptor$Companion", "checkSubjectType", 110, "Interceptor.kt");
                String str2 = new cgxm("RcsGroupInviteLinkPreconditionsInterceptor").a;
                int i4 = fdcj.a;
                ekrdVar2.I("Skipping Interceptor %s. Expected type is %s but received subject of type %s", str2, new fdbi(chcy.class).c(), new fdbi(chdaVar.getClass()).c());
                chdaVar2 = null;
            }
            chcy chcyVar = (chcy) chdaVar2;
            if (chcyVar == null) {
                return chdaVar;
            }
            awpxVar = chcyVar.a().b;
            axcm axcmVar2 = chcyVar.a().a;
            chcjVar.a = chdaVar;
            chcjVar.e = awpxVar;
            chcjVar.f = axcmVar2;
            chcjVar.d = 1;
            Object objI = ((awzf) this.b.b()).i(axcmVar2, chcjVar);
            if (objI != obj3) {
                obj = chdaVar;
                axcmVar = axcmVar2;
                objE = objI;
            }
            return obj3;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                axcmVar = chcjVar.f;
                awpxVar2 = chcjVar.e;
                obj2 = chcjVar.a;
                fctl.b(objE);
                if (!((Boolean) objE).booleanValue()) {
                    return obj2;
                }
                ekrw ekrwVarJ = a.j();
                ekrwVarJ.X(eksq.a, "BugleGroupManagement");
                ekrd ekrdVar3 = (ekrd) ekrwVarJ;
                ekrdVar3.X(cqnc.z, axcmVar);
                ekrdVar3.X(cqnc.ah, awpxVar2);
                ((ekrd) ekrdVar3.h("com/google/android/apps/messaging/shared/pipeline/rcs/groups/invite/interceptors/RcsGroupInviteLinkPreconditionsInterceptor", "execute", 57, "RcsGroupInviteLinkPreconditionsInterceptor.kt")).q("Abort invite link update, identity not part of the group.");
                return new chcs(3);
            }
            axcmVar = chcjVar.f;
            awpxVar = chcjVar.e;
            Object obj4 = chcjVar.a;
            fctl.b(objE);
            obj = obj4;
            if (((Boolean) objE).booleanValue()) {
                ekrw ekrwVarJ2 = a.j();
                ekrwVarJ2.X(eksq.a, "BugleGroupManagement");
                ekrd ekrdVar4 = (ekrd) ekrwVarJ2;
                ekrdVar4.X(cqnc.z, axcmVar);
                ((ekrd) ekrdVar4.h("com/google/android/apps/messaging/shared/pipeline/rcs/groups/invite/interceptors/RcsGroupInviteLinkPreconditionsInterceptor", "execute", 49, "RcsGroupInviteLinkPreconditionsInterceptor.kt")).q("Abort invite link update, identity not RCS.");
                return new chcs(2);
            }
            chcjVar.a = obj;
            chcjVar.e = awpxVar;
            chcjVar.f = axcmVar;
            chcjVar.d = 3;
            objE = d(axcmVar, awpxVar, chcjVar);
            if (objE != obj3) {
                awpxVar2 = awpxVar;
                obj2 = obj;
                if (!((Boolean) objE).booleanValue()) {
                }
            }
            return obj3;
        }
        axcmVar = chcjVar.f;
        awpxVar = chcjVar.e;
        obj = chcjVar.a;
        fctl.b(objE);
        if (!((Boolean) objE).booleanValue()) {
            ekrw ekrwVarJ3 = a.j();
            ekrwVarJ3.X(eksq.a, "BugleGroupManagement");
            ekrd ekrdVar5 = (ekrd) ekrwVarJ3;
            ekrdVar5.X(cqnc.z, axcmVar);
            ((ekrd) ekrdVar5.h("com/google/android/apps/messaging/shared/pipeline/rcs/groups/invite/interceptors/RcsGroupInviteLinkPreconditionsInterceptor", "execute", 42, "RcsGroupInviteLinkPreconditionsInterceptor.kt")).q("Abort invite link update, identity not active.");
            return new chcs(1);
        }
        chcjVar.a = obj;
        chcjVar.e = awpxVar;
        chcjVar.f = axcmVar;
        chcjVar.d = 2;
        objE = e(axcmVar, chcjVar);
        if (objE != obj3) {
            if (((Boolean) objE).booleanValue()) {
            }
        }
        return obj3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(axcm axcmVar, awpx awpxVar, fcxy fcxyVar) throws Throwable {
        chck chckVar;
        if (fcxyVar instanceof chck) {
            chckVar = (chck) fcxyVar;
            int i = chckVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                chckVar.c = i - Integer.MIN_VALUE;
            } else {
                chckVar = new chck(this, fcxyVar);
            }
        }
        Object objH = chckVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = chckVar.c;
        if (i2 == 0) {
            fctl.b(objH);
            awnf awnfVar = (awnf) this.d.b();
            chckVar.d = axcmVar;
            chckVar.c = 1;
            objH = awnfVar.h(awpxVar, chckVar);
            if (objH == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            axcmVar = chckVar.d;
            fctl.b(objH);
        }
        return Boolean.valueOf(((awmp) objH).c.b(axcmVar));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(axcm axcmVar, fcxy fcxyVar) throws Throwable {
        chcl chclVar;
        if (fcxyVar instanceof chcl) {
            chclVar = (chcl) fcxyVar;
            int i = chclVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                chclVar.c = i - Integer.MIN_VALUE;
            } else {
                chclVar = new chcl(this, fcxyVar);
            }
        }
        Object objM = chclVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = chclVar.c;
        if (i2 == 0) {
            fctl.b(objM);
            dggx dggxVar = (dggx) this.c.b();
            chclVar.c = 1;
            objM = dggxVar.m(axcmVar, chclVar);
            if (objM == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objM);
        }
        return Boolean.valueOf(((dgid) objM).c());
    }
}
