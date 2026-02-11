package defpackage;

import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Level;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class aixu implements aixr {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/analytics/rcs/RcsCujDataLoggerImpl");
    private final fcsu b;
    private final fcsu c;
    private final fcsu d;
    private final fcsu e;
    private final fcsu f;
    private final AtomicBoolean g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aixu(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5) {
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
        this.g = new AtomicBoolean(false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x008a, code lost:
    
        if (r7 == r1) goto L34;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.aixr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(int i, fcxy fcxyVar) throws Throwable {
        aixt aixtVar;
        Object objA;
        if (fcxyVar instanceof aixt) {
            aixtVar = (aixt) fcxyVar;
            int i2 = aixtVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                aixtVar.c = i2 - Integer.MIN_VALUE;
            } else {
                aixtVar = new aixt(this, fcxyVar);
            }
        }
        Object objA2 = aixtVar.a;
        Object obj = fcyl.a;
        int i3 = aixtVar.c;
        if (i3 == 0) {
            fctl.b(objA2);
            aixx aixxVar = (aixx) this.e.b();
            aixtVar.d = i;
            aixtVar.c = 1;
            objA2 = aixxVar.a(aixtVar);
            if (objA2 != obj) {
            }
            return obj;
        }
        if (i3 == 1) {
            i = aixtVar.d;
            fctl.b(objA2);
        } else {
            if (i3 != 2) {
                if (i3 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objA2);
                ((ekrd) a.a(Level.INFO).h("com/google/android/apps/messaging/shared/analytics/rcs/RcsCujDataLoggerImpl", "logRcsAvailabilityForAllSimsIfNotLoggedBefore", 49, "RcsCujDataLoggerImpl.kt")).q("RCS availability logged for all sims.");
                return fctx.a;
            }
            fctl.b(objA2);
            aixx aixxVar2 = (aixx) this.e.b();
            aixtVar.c = 3;
            objA = aixxVar2.a.a(new aixw(null), aixtVar);
            if (objA != obj) {
                objA = fctx.a;
            }
        }
        if (!((Boolean) objA2).booleanValue() && !this.g.getAndSet(true)) {
            aixtVar.d = 0;
            aixtVar.c = 2;
            if (b(i, aixtVar) != obj) {
                aixx aixxVar22 = (aixx) this.e.b();
                aixtVar.c = 3;
                objA = aixxVar22.a.a(new aixw(null), aixtVar);
                if (objA != obj) {
                }
            }
            return obj;
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(int i, fcxy fcxyVar) throws Throwable {
        aixs aixsVar;
        if (fcxyVar instanceof aixs) {
            aixsVar = (aixs) fcxyVar;
            int i2 = aixsVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                aixsVar.c = i2 - Integer.MIN_VALUE;
            } else {
                aixsVar = new aixs(this, fcxyVar);
            }
        }
        Object objK = aixsVar.a;
        fcyl fcylVar = fcyl.a;
        int i3 = aixsVar.c;
        if (i3 == 0) {
            fctl.b(objK);
            cmlb cmlbVar = (cmlb) this.f.b();
            aixsVar.d = i;
            aixsVar.c = 1;
            objK = cmlbVar.k(aixsVar);
            if (objK == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = aixsVar.d;
            fctl.b(objK);
        }
        for (cmmh cmmhVar : (Set) objK) {
            etsz etszVarC = ((cebq) this.c.b()).c(cmmhVar.c);
            String str = cmmhVar.p;
            str.getClass();
            enwr enwrVar = ((dggw) this.d.b()).b(cmmhVar.c).a;
            enwrVar.getClass();
            boolean z = etszVarC.n;
            int iA = ettr.a(etszVarC.G);
            if (iA == 0) {
                iA = 1;
            }
            int i4 = iA - 2;
            int i5 = 3;
            int i6 = (i4 == 2 || i4 == 3) ? 2 : 3;
            enpk enpkVar = (enpk) enpl.a.createBuilder();
            enpkVar.getClass();
            enpm.e(str, enpkVar);
            enpl enplVarA = enpm.a(enpkVar);
            enwp enwpVarA = enwo.a((enwz) enxa.a.createBuilder());
            enwpVarA.b(enplVarA);
            enwpVarA.c(enwrVar);
            enxa enxaVarA = enwpVarA.a();
            ailn ailnVarA = ((aimb) this.b.b()).a();
            ellg ellgVar = (ellg) ellh.a.createBuilder();
            ellf ellfVar = ellf.RCS_AVAILABILITY_ON_FIRST_APP_OPEN;
            ellgVar.copyOnWrite();
            ellh ellhVar = (ellh) ellgVar.instance;
            ellhVar.j = ellfVar.f11do;
            ellhVar.b |= 1;
            enws enwsVar = (enws) enww.a.createBuilder();
            enwsVar.getClass();
            int i7 = i == 3 ? 2 : 3;
            enwsVar.copyOnWrite();
            enww enwwVar = (enww) enwsVar.instance;
            enwwVar.c = i7 - 1;
            enwwVar.b |= 1;
            if (true == z) {
                i5 = 2;
            }
            enwsVar.copyOnWrite();
            enww enwwVar2 = (enww) enwsVar.instance;
            enwwVar2.e = i5 - 1;
            enwwVar2.b |= 4;
            enwsVar.copyOnWrite();
            enww enwwVar3 = (enww) enwsVar.instance;
            enwwVar3.f = i6 - 1;
            enwwVar3.b |= 8;
            enwsVar.copyOnWrite();
            enww enwwVar4 = (enww) enwsVar.instance;
            enwwVar4.d = enxaVarA;
            enwwVar4.b |= 2;
            evsn evsnVarBuild = enwsVar.build();
            evsnVarBuild.getClass();
            ellgVar.copyOnWrite();
            ellh ellhVar2 = (ellh) ellgVar.instance;
            ellhVar2.cv = (enww) evsnVarBuild;
            ellhVar2.i |= 1;
            ailnVarA.j(ellgVar, aioj.LOG_SPEC_RCS_CUJ_EVENTS);
        }
        return fctx.a;
    }
}
