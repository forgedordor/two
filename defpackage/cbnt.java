package defpackage;

import java.util.Set;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cbnt implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ Set b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cbnt(fdpm fdpmVar, Set set) {
        this.a = fdpmVar;
        this.b = set;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        cbns cbnsVar;
        if (fcxyVar instanceof cbns) {
            cbnsVar = (cbns) fcxyVar;
            int i = cbnsVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                cbnsVar.b = i - Integer.MIN_VALUE;
            } else {
                cbnsVar = new cbns(this, fcxyVar);
            }
        }
        Object obj2 = cbnsVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cbnsVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            if (this.b.contains(new Long(((Number) obj).longValue()))) {
                cbnsVar.b = 1;
                if (fdpmVar.fO(obj, cbnsVar) == fcylVar) {
                    return fcylVar;
                }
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
