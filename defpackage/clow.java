package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class clow implements cldt {
    public static final List a = fcva.g(247, 246, 249, 248, 250);
    public static final ekrg b = ekrg.c("com/google/android/apps/messaging/shared/satelliteapi/session/EmergencyConversationTombstoneEnforcer");
    public final avpc c;
    public final alrj d;
    public final fcsu e;
    public final bauh f;
    public final clkq g;
    public final aofc h;
    public final fcsu i;
    public final cogw j;
    public final fcsu k;
    private final fcyh l;
    private final fdjx m;
    private final clox n;
    private final fcsu o;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public clow(fcyh fcyhVar, fdjx fdjxVar, clox cloxVar, avpc avpcVar, alrj alrjVar, fcsu fcsuVar, bauh bauhVar, clkq clkqVar, aofc aofcVar, fcsu fcsuVar2, cogw cogwVar, fcsu fcsuVar3, fcsu fcsuVar4) {
        fcyhVar.getClass();
        fdjxVar.getClass();
        cloxVar.getClass();
        avpcVar.getClass();
        alrjVar.getClass();
        fcsuVar.getClass();
        bauhVar.getClass();
        aofcVar.getClass();
        fcsuVar2.getClass();
        cogwVar.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        this.l = fcyhVar;
        this.m = fdjxVar;
        this.n = cloxVar;
        this.c = avpcVar;
        this.d = alrjVar;
        this.e = fcsuVar;
        this.f = bauhVar;
        this.g = clkqVar;
        this.h = aofcVar;
        this.i = fcsuVar2;
        this.j = cogwVar;
        this.o = fcsuVar3;
        this.k = fcsuVar4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x006c, code lost:
    
        if (defpackage.fdin.a(r2, r4, r0) == r1) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) throws Throwable {
        clou clouVar;
        if (fcxyVar instanceof clou) {
            clouVar = (clou) fcxyVar;
            int i = clouVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                clouVar.c = i - Integer.MIN_VALUE;
            } else {
                clouVar = new clou(this, fcxyVar);
            }
        }
        Object objC = clouVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = clouVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            clox cloxVar = this.n;
            clouVar.c = 1;
            objC = cloxVar.c(clouVar);
            if (objC != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
            return fctx.a;
        }
        fctl.b(objC);
        cloc clocVarB = cloc.b(((clod) objC).c);
        if (clocVarB == null) {
            clocVarB = cloc.UNRECOGNIZED;
        }
        clocVarB.getClass();
        if (clocVarB == cloc.SESSION_STATUS_OFF || clocVarB == cloc.SESSION_STATUS_DISABLING) {
            fcyh fcyhVarA = eicg.a(this.l);
            clot clotVar = new clot(null, this, clocVarB);
            clouVar.c = 2;
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cldt
    public final void b() {
        if (((aqbh) this.o.b()).a()) {
            auvw.k(this.m, null, null, new clos(this, null), 3);
        }
    }
}
