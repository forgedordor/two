package defpackage;

import j$.time.Duration;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dqep implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dqep(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        dqeo dqeoVar;
        Duration duration;
        if (fcxyVar instanceof dqeo) {
            dqeoVar = (dqeo) fcxyVar;
            int i = dqeoVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                dqeoVar.b = i - Integer.MIN_VALUE;
            } else {
                dqeoVar = new dqeo(this, fcxyVar);
            }
        }
        Object obj2 = dqeoVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dqeoVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            dqdp dqdpVar = (dqdp) obj;
            dqdn dqdnVar = dqdpVar instanceof dqdn ? (dqdn) dqdpVar : null;
            if (dqdnVar != null) {
                duration = dqdnVar.a;
            } else {
                duration = Duration.ZERO;
                duration.getClass();
            }
            dqeoVar.b = 1;
            if (fdpmVar.fO(duration, dqeoVar) == fcylVar) {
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
