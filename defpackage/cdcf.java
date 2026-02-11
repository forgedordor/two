package defpackage;

import android.content.Context;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cdcf implements cdbt {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/fcm/impl/GaiaDittoPingRefreshHandler");
    public final eygg b;
    public final fcsu c;
    public final fcsu d;
    private final fcsu e;
    private final fcyh f;
    private final fdjx g;

    /* compiled from: PG */
    public interface a {
        fcsu hG();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cdcf(fcsu fcsuVar, eygg eyggVar, fcsu fcsuVar2, fcsu fcsuVar3, fcyh fcyhVar, fdjx fdjxVar) {
        fcsuVar.getClass();
        eyggVar.getClass();
        fcsuVar2.getClass();
        fcyhVar.getClass();
        fdjxVar.getClass();
        this.e = fcsuVar;
        this.b = eyggVar;
        this.c = fcsuVar2;
        this.d = fcsuVar3;
        this.f = fcyhVar;
        this.g = fdjxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cdbt
    public final eiju a() {
        return auvw.c(this.g, fcyi.a, fdjz.a, new cdci(this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fcxy fcxyVar) {
        cdch cdchVar;
        if (fcxyVar instanceof cdch) {
            cdchVar = (cdch) fcxyVar;
            int i = cdchVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cdchVar.c = i - Integer.MIN_VALUE;
            } else {
                cdchVar = new cdch(this, fcxyVar);
            }
        }
        Object objA = cdchVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cdchVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            fcyh fcyhVarA = eicg.a(this.f);
            cdcg cdcgVar = new cdcg(null, this);
            cdchVar.c = 1;
            objA = fdin.a(fcyhVarA, cdcgVar, cdchVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        objA.getClass();
        return objA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(efwo efwoVar, fcxy fcxyVar) {
        cdcj cdcjVar;
        if (fcxyVar instanceof cdcj) {
            cdcjVar = (cdcj) fcxyVar;
            int i = cdcjVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cdcjVar.c = i - Integer.MIN_VALUE;
            } else {
                cdcjVar = new cdcj(this, fcxyVar);
            }
        }
        Object objC = cdcjVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cdcjVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarM = ((ceff) ((a) ehlh.a((Context) this.e.b(), a.class, efwoVar)).hG().b()).m(cedo.FORCE_REFRESH);
            eijuVarM.getClass();
            cdcjVar.c = 1;
            objC = fdxs.c(eijuVarM, cdcjVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        objC.getClass();
        return objC;
    }
}
