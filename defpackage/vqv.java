package defpackage;

import java.util.Map;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class vqv implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public vqv(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        vqu vquVar;
        if (fcxyVar instanceof vqu) {
            vquVar = (vqu) fcxyVar;
            int i = vquVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                vquVar.b = i - Integer.MIN_VALUE;
            } else {
                vquVar = new vqu(this, fcxyVar);
            }
        }
        Object obj2 = vquVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = vquVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            Boolean boolValueOf = Boolean.valueOf(((Map) obj).containsKey(amrb.a));
            vquVar.b = 1;
            if (fdpmVar.fO(boolValueOf, vquVar) == fcylVar) {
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
