package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class ccyf {
    public final fdjx a;
    public final fdjx b;
    public final lkb c;
    public final fdhw d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ccyf(fdjx fdjxVar, fdjx fdjxVar2, lkb lkbVar) {
        fdjxVar.getClass();
        fdjxVar2.getClass();
        lkbVar.getClass();
        this.a = fdjxVar;
        this.b = fdjxVar2;
        this.c = lkbVar;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = fdhw.a;
        this.d = new fdhw(false, fdia.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) throws Throwable {
        ccxz ccxzVar;
        fdhw fdhwVar;
        if (fcxyVar instanceof ccxz) {
            ccxzVar = (ccxz) fcxyVar;
            int i = ccxzVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ccxzVar.c = i - Integer.MIN_VALUE;
            } else {
                ccxzVar = new ccxz(this, fcxyVar);
            }
        }
        Object obj = ccxzVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ccxzVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            fdhw fdhwVar2 = this.d;
            if (fdhwVar2.b()) {
                return true;
            }
            fdpl fdplVarB = this.c.b();
            ccxzVar.d = fdhwVar2;
            ccxzVar.c = 1;
            Object objA = fdtc.a(fdplVarB, ccxzVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
            fdhwVar = fdhwVar2;
            obj = objA;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fdhwVar = ccxzVar.d;
            fctl.b(obj);
        }
        fdhwVar.c = ((ccxy) obj).c ? 1 : 0;
        return Boolean.valueOf(this.d.b());
    }
}
