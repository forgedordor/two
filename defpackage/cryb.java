package defpackage;

import android.content.Context;
import java.util.concurrent.TimeUnit;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cryb {
    private static final cczi a = cdag.h(cdag.b, "enable_spam_clearcut_logging", true);
    private final fcsu b;
    private final fcsu c;
    private final fcsu d;
    private final cogw e;
    private final fdjx f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cryb(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, cogw cogwVar, fdjx fdjxVar) {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        cogwVar.getClass();
        fdjxVar.getClass();
        this.b = fcsuVar;
        this.c = fcsuVar2;
        this.d = fcsuVar3;
        this.e = cogwVar;
        this.f = fdjxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final long c(long j) {
        return TimeUnit.HOURS.toMillis(TimeUnit.MILLISECONDS.toHours(j));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(eoeb eoebVar, fcxy fcxyVar) throws Throwable {
        crya cryaVar;
        if (fcxyVar instanceof crya) {
            cryaVar = (crya) fcxyVar;
            int i = cryaVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cryaVar.c = i - Integer.MIN_VALUE;
            } else {
                cryaVar = new crya(this, fcxyVar);
            }
        }
        Object objB = cryaVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cryaVar.c;
        if (i2 == 0) {
            fctl.b(objB);
            if (((Boolean) a.e()).booleanValue()) {
                aisn aisnVar = (aisn) this.d.b();
                cryaVar.d = eoebVar;
                cryaVar.c = 1;
                objB = aisnVar.b(cryaVar);
                if (objB == fcylVar) {
                    return fcylVar;
                }
            }
            return fctx.a;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        eoebVar = cryaVar.d;
        fctl.b(objB);
        if (((Boolean) objB).booleanValue()) {
            dbyk dbykVarK = ((dbyl) this.c.b()).k(eoebVar, dqnz.b((Context) this.b.b(), new eoec()));
            cogw cogwVar = this.e;
            dbykVarK.k(c(cogwVar.f().toEpochMilli()), c(cogwVar.a()));
            dbykVarK.c();
            return fctx.a;
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(eoeb eoebVar) {
        auvw.k(this.f, null, null, new crxz(this, eoebVar, null), 3);
    }
}
