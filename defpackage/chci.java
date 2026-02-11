package defpackage;

import androidx.car.app.hardware.info.EnergyProfile;
import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class chci implements cgxk {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/pipeline/rcs/groups/invite/interceptors/RcsGroupInviteLinkGrpcInterceptor");
    private final fcsu b;
    private final fcsu c;
    private final fcsu d;
    private final fcsu e;
    private final fcsu f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public chci(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5) {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        fcsuVar5.getClass();
        this.b = fcsuVar;
        this.c = fcsuVar2;
        this.d = fcsuVar3;
        this.e = fcsuVar4;
        this.f = fcsuVar5;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cgxk
    public final cgxm a() {
        return new cgxm("RcsGroupInviteLinkGrpcInterceptor");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: c(Ljava/lang/Object;Lfcxy;)Ljava/lang/Object; */
    /* JADX DEBUG: Multi-variable search result rejected for r1v14, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r3v15, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r4v5, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x017d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    @Override // defpackage.cgxk
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(chda chdaVar, fcxy fcxyVar) throws Throwable {
        chcf chcfVar;
        chda chdaVar2;
        chcy chcyVar;
        chcy chcyVar2;
        aubq aubqVar;
        int i;
        Object objE;
        awmp awmpVar;
        int i2;
        chcy chcyVar3;
        if (fcxyVar instanceof chcf) {
            chcfVar = (chcf) fcxyVar;
            int i3 = chcfVar.e;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                chcfVar.e = i3 - Integer.MIN_VALUE;
            } else {
                chcfVar = new chcf(this, fcxyVar);
            }
        }
        chcf chcfVar2 = chcfVar;
        Object obj = chcfVar2.c;
        Object obj2 = fcyl.a;
        int i4 = chcfVar2.e;
        if (i4 == 0) {
            fctl.b(obj);
            if (chdaVar instanceof chcy) {
                ekrw ekrwVarH = cgxj.a.h();
                ekrwVarH.X(eksq.a, "BuglePipeline");
                ekrd ekrdVar = (ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/pipeline/Interceptor$Companion", "checkSubjectType", EnergyProfile.EVCONNECTOR_TYPE_OTHER, "Interceptor.kt");
                String str = new cgxm("RcsGroupInviteLinkGrpcInterceptor").a;
                int i5 = fdcj.a;
                ekrdVar.D("Running Interceptor %s. Subject is expected type %s", str, new fdbi(chcy.class).c());
                chdaVar2 = chdaVar;
            } else {
                ekrw ekrwVarH2 = cgxj.a.h();
                ekrwVarH2.X(eksq.a, "BuglePipeline");
                ekrd ekrdVar2 = (ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/pipeline/Interceptor$Companion", "checkSubjectType", 110, "Interceptor.kt");
                String str2 = new cgxm("RcsGroupInviteLinkGrpcInterceptor").a;
                int i6 = fdcj.a;
                ekrdVar2.I("Skipping Interceptor %s. Expected type is %s but received subject of type %s", str2, new fdbi(chcy.class).c(), new fdbi(chdaVar.getClass()).c());
                chdaVar2 = null;
            }
            chcy chcyVar4 = (chcy) chdaVar2;
            if (chcyVar4 == null) {
                return chdaVar;
            }
            axcm axcmVar = chcyVar4.a().a;
            chcfVar2.a = chcyVar4;
            chcfVar2.e = 1;
            Object objD = d(axcmVar, chcfVar2);
            if (objD != obj2) {
                obj = objD;
                chcyVar = chcyVar4;
            }
        }
        if (i4 != 1) {
            if (i4 != 2) {
                if (i4 != 3) {
                    if (i4 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    fctl.b(obj);
                    return obj;
                }
                int i7 = chcfVar2.f;
                awmp awmpVar2 = (awmp) chcfVar2.b;
                Object obj3 = chcfVar2.a;
                fctl.b(obj);
                i2 = i7;
                awmpVar = awmpVar2;
                chcyVar3 = obj3;
                chcfVar2.a = null;
                chcfVar2.b = null;
                chcfVar2.f = 0;
                chcfVar2.e = 4;
                Object objE2 = e((eqfb) obj, awmpVar, i2, chcyVar3, chcfVar2);
                return objE2 != obj2 ? obj2 : objE2;
            }
            aubqVar = (aubq) chcfVar2.b;
            Object obj4 = chcfVar2.a;
            fctl.b(obj);
            chcyVar2 = obj4;
            awmp awmpVar3 = (awmp) obj;
            if (!(chcyVar2 instanceof chcx)) {
                i = ((awmt) awmpVar3.d).j != null ? 4 : 3;
            } else {
                if (!(chcyVar2 instanceof chcw)) {
                    throw new fctg();
                }
                i = 5;
            }
            cnlh cnlhVar = (cnlh) this.b.b();
            Object objB = this.d.b();
            objB.getClass();
            eqfh eqfhVar = (eqfh) fdct.b((Optional) objB);
            chcfVar2.a = chcyVar2;
            chcfVar2.b = awmpVar3;
            chcfVar2.f = i;
            chcfVar2.e = 3;
            objE = cnlhVar.e(aubqVar, eqfhVar, chcfVar2);
            if (objE != obj2) {
                int i8 = i;
                obj = objE;
                awmpVar = awmpVar3;
                i2 = i8;
                chcyVar3 = chcyVar2;
                chcfVar2.a = null;
                chcfVar2.b = null;
                chcfVar2.f = 0;
                chcfVar2.e = 4;
                Object objE22 = e((eqfb) obj, awmpVar, i2, chcyVar3, chcfVar2);
                if (objE22 != obj2) {
                }
            }
        }
        Object obj5 = chcfVar2.a;
        fctl.b(obj);
        chcyVar = obj5;
        aubq aubqVar2 = (aubq) obj;
        if (aubqVar2 == null) {
            return new chcr();
        }
        awnf awnfVar = (awnf) this.e.b();
        awpx awpxVar = chcyVar.a().b;
        chcfVar2.a = chcyVar;
        chcfVar2.b = aubqVar2;
        chcfVar2.e = 2;
        Object objH = awnfVar.h(awpxVar, chcfVar2);
        if (objH != obj2) {
            chcyVar2 = chcyVar;
            aubqVar = aubqVar2;
            obj = objH;
            awmp awmpVar32 = (awmp) obj;
            if (!(chcyVar2 instanceof chcx)) {
            }
            cnlh cnlhVar2 = (cnlh) this.b.b();
            Object objB2 = this.d.b();
            objB2.getClass();
            eqfh eqfhVar2 = (eqfh) fdct.b((Optional) objB2);
            chcfVar2.a = chcyVar2;
            chcfVar2.b = awmpVar32;
            chcfVar2.f = i;
            chcfVar2.e = 3;
            objE = cnlhVar2.e(aubqVar, eqfhVar2, chcfVar2);
            if (objE != obj2) {
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(axcm axcmVar, fcxy fcxyVar) throws Throwable {
        chcg chcgVar;
        if (fcxyVar instanceof chcg) {
            chcgVar = (chcg) fcxyVar;
            int i = chcgVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                chcgVar.c = i - Integer.MIN_VALUE;
            } else {
                chcgVar = new chcg(this, fcxyVar);
            }
        }
        Object objC = chcgVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = chcgVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            awxo awxoVar = (awxo) this.c.b();
            chcgVar.d = axcmVar;
            chcgVar.c = 1;
            objC = awxoVar.c(axcmVar, chcgVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            axcmVar = chcgVar.d;
            fctl.b(objC);
        }
        aubq aubqVar = (aubq) objC;
        if (aubqVar == null) {
            ekrw ekrwVarJ = a.j();
            ekrwVarJ.X(eksq.a, "BugleGroupManagement");
            ekrd ekrdVar = (ekrd) ekrwVarJ;
            ekrdVar.X(cqnc.z, axcmVar);
            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/pipeline/rcs/groups/invite/interceptors/RcsGroupInviteLinkGrpcInterceptor", "toRcsChatEndpoint", 127, "RcsGroupInviteLinkGrpcInterceptor.kt")).q("Failed to look up RCS self CE for a given MIT, abort group creation.");
        }
        return aubqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(eqfb eqfbVar, awmp awmpVar, int i, chcy chcyVar, fcxy fcxyVar) throws Throwable {
        chch chchVar;
        Object obj;
        if (fcxyVar instanceof chch) {
            chchVar = (chch) fcxyVar;
            int i2 = chchVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                chchVar.d = i2 - Integer.MIN_VALUE;
            } else {
                chchVar = new chch(this, fcxyVar);
            }
        }
        Object objH = chchVar.b;
        Object obj2 = fcyl.a;
        int i3 = chchVar.d;
        try {
            if (i3 == 0) {
                fctl.b(objH);
                eqdr eqdrVarA = awsm.a(awmpVar);
                String str = cqdr.a().b;
                str.getClass();
                eqdx eqdxVar = new eqdx(eqdrVarA, i, new eqcz(str));
                chchVar.a = chcyVar;
                chchVar.d = 1;
                objH = eqfbVar.h(eqdxVar, chchVar);
                obj = chcyVar;
                if (objH == obj2) {
                    return obj2;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Object obj3 = chchVar.a;
                fctl.b(objH);
                obj = obj3;
            }
            eqdw eqdwVar = (eqdw) objH;
            if (obj instanceof chcx) {
                if (fdbq.f(eqdwVar, eqdu.a)) {
                    return new chct(1);
                }
                if (eqdwVar instanceof eqdv) {
                    return new chcz(((chcx) obj).a, eqdwVar);
                }
                throw new fctg();
            }
            if (!(obj instanceof chcw)) {
                throw new fctg();
            }
            if (fdbq.f(eqdwVar, eqdu.a)) {
                throw null;
            }
            if (eqdwVar instanceof eqdv) {
                return new chct(2);
            }
            throw new fctg();
        } catch (eqgc e) {
            ekrw ekrwVarJ = a.j();
            ekrwVarJ.X(eksq.a, "BugleGroupManagement");
            ekrd ekrdVar = (ekrd) ((ekrd) ekrwVarJ).g(e);
            ekrdVar.X(cqnc.z, chcyVar.a().a);
            ekrdVar.X(cqnc.ah, chcyVar.a().b);
            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/pipeline/rcs/groups/invite/interceptors/RcsGroupInviteLinkGrpcInterceptor", "updateInviteLink", 80, "RcsGroupInviteLinkGrpcInterceptor.kt")).q("Failed to update invite link");
            return new chcq(e.c);
        }
    }
}
