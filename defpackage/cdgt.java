package defpackage;

import j$.time.Duration;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cdgt {
    public final fdjx a;
    private final fcsu b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cdgt(fdjx fdjxVar, fcsu fcsuVar) {
        fdjxVar.getClass();
        fcsuVar.getClass();
        this.a = fdjxVar;
        this.b = fcsuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(eiju eijuVar, fdae fdaeVar, Duration duration, Throwable th, fcxy fcxyVar) throws Throwable {
        cdgq cdgqVar;
        if (fcxyVar instanceof cdgq) {
            cdgqVar = (cdgq) fcxyVar;
            int i = cdgqVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cdgqVar.c = i - Integer.MIN_VALUE;
            } else {
                cdgqVar = new cdgq(this, fcxyVar);
            }
        }
        Object objC = cdgqVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cdgqVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            long millis = duration.toMillis();
            cdgr cdgrVar = new cdgr(eijuVar, null);
            cdgqVar.d = (ajza) fdaeVar;
            cdgqVar.e = (ajzb) th;
            cdgqVar.c = 1;
            objC = fdna.c(millis, cdgrVar, cdgqVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            th = cdgqVar.e;
            fdaeVar = cdgqVar.d;
            fctl.b(objC);
        }
        if (objC == null) {
            ((cden) this.b.b()).c(th);
            fdaeVar.invoke();
        }
        return fctx.a;
    }
}
