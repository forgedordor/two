package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class tho implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public tho(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        thn thnVar;
        if (fcxyVar instanceof thn) {
            thnVar = (thn) fcxyVar;
            int i = thnVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                thnVar.b = i - Integer.MIN_VALUE;
            } else {
                thnVar = new thn(this, fcxyVar);
            }
        }
        Object obj2 = thnVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = thnVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            Boolean boolValueOf = Boolean.valueOf(!((List) obj).isEmpty());
            thnVar.b = 1;
            if (fdpmVar.fO(boolValueOf, thnVar) == fcylVar) {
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
