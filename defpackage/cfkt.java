package defpackage;

import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cfkt {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/net/handler/ditto/DittoSubscriptionIdValueProvider");
    private final aofc b;
    private final fcsu c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cfkt(aofc aofcVar, fdjx fdjxVar, fcsu fcsuVar) {
        aofcVar.getClass();
        fdjxVar.getClass();
        fcsuVar.getClass();
        this.b = aofcVar;
        this.c = fcsuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean c(epes epesVar) {
        epesVar.getClass();
        int iB = eper.b(epesVar.b);
        return iB != 0 && iB == 4 && epesVar.c >= 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00c8, code lost:
    
        if (r10 == r1) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(epes epesVar, fcxy fcxyVar) throws Throwable {
        cfkr cfkrVar;
        epes epesVar2;
        Integer num;
        if (fcxyVar instanceof cfkr) {
            cfkrVar = (cfkr) fcxyVar;
            int i = cfkrVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cfkrVar.c = i - Integer.MIN_VALUE;
            } else {
                cfkrVar = new cfkr(this, fcxyVar);
            }
        }
        Object objC = cfkrVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cfkrVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            Integer numValueOf = c(epesVar) ? Integer.valueOf(epesVar.c) : null;
            eiju eijuVarB = this.b.a().b();
            eijuVarB.getClass();
            cfkrVar.d = epesVar;
            cfkrVar.e = numValueOf;
            cfkrVar.c = 1;
            Object objC2 = fdxs.c(eijuVarB, cfkrVar);
            if (objC2 != fcylVar) {
                epesVar2 = epesVar;
                num = numValueOf;
                objC = objC2;
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
            objC.getClass();
            return fdct.b((Optional) objC);
        }
        num = cfkrVar.e;
        epesVar2 = cfkrVar.d;
        fctl.b(objC);
        ekgb ekgbVar = (ekgb) objC;
        if (num != null) {
            ekgbVar.getClass();
            for (Object obj : ekgbVar) {
                if (((aoer) obj).b() == num.intValue()) {
                    return obj;
                }
            }
            return null;
        }
        if (ekgbVar.size() > 1) {
            ekrw ekrwVarH = a.h();
            ekrwVarH.X(eksq.a, "BugleDitto");
            ekrd ekrdVar = (ekrd) ekrwVarH;
            ekrdVar.X(cqnc.w, new Integer(epesVar2.c));
            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/net/handler/ditto/DittoSubscriptionIdValueProvider", "getSelfIdentity", 69, "DittoSubscriptionIdValueProvider.kt")).q("Received invalid subId for a multi-sim scenario.");
            if (((apxb) this.c.b()).a()) {
                throw new IllegalArgumentException("Received invalid subId for a multi-sim scenario.");
            }
        }
        eiju eijuVarF = this.b.f();
        cfkrVar.d = null;
        cfkrVar.e = null;
        cfkrVar.c = 2;
        objC = fdxs.c(eijuVarF, cfkrVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(epes epesVar, fcxy fcxyVar) throws Throwable {
        cfks cfksVar;
        if (fcxyVar instanceof cfks) {
            cfksVar = (cfks) fcxyVar;
            int i = cfksVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cfksVar.c = i - Integer.MIN_VALUE;
            } else {
                cfksVar = new cfks(this, fcxyVar);
            }
        }
        Object objC = cfksVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cfksVar.c;
        boolean z = true;
        if (i2 == 0) {
            fctl.b(objC);
            if (((apxb) this.c.b()).a() && !c(epesVar)) {
                eiju eijuVarB = this.b.a().b();
                eijuVarB.getClass();
                cfksVar.c = 1;
                objC = fdxs.c(eijuVarB, cfksVar);
                if (objC == fcylVar) {
                    return fcylVar;
                }
            }
            return Boolean.valueOf(z);
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        fctl.b(objC);
        if (((ekgb) objC).size() >= 2) {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
