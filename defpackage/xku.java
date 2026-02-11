package defpackage;

import j$.time.Duration;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class xku implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ Duration b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public xku(fdpm fdpmVar, Duration duration) {
        this.a = fdpmVar;
        this.b = duration;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        xkt xktVar;
        if (fcxyVar instanceof xkt) {
            xktVar = (xkt) fcxyVar;
            int i = xktVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                xktVar.b = i - Integer.MIN_VALUE;
            } else {
                xktVar = new xkt(this, fcxyVar);
            }
        }
        Object obj2 = xktVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = xktVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            dipg dipgVar = new dipg((Duration) obj, this.b);
            xktVar.b = 1;
            if (fdpmVar.fO(dipgVar, xktVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj2);
        }
        return fctx.a;
    }
}
