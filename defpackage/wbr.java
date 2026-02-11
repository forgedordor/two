package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class wbr implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public wbr(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        wbq wbqVar;
        if (fcxyVar instanceof wbq) {
            wbqVar = (wbq) fcxyVar;
            int i = wbqVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                wbqVar.b = i - Integer.MIN_VALUE;
            } else {
                wbqVar = new wbq(this, fcxyVar);
            }
        }
        Object obj2 = wbqVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = wbqVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            wac wacVar = (wac) obj;
            Integer num = null;
            wab wabVar = wacVar instanceof wab ? (wab) wacVar : null;
            if (wabVar != null) {
                Integer num2 = new Integer(wabVar.d());
                if (num2.intValue() != Integer.MAX_VALUE) {
                    num = num2;
                }
            }
            wbqVar.b = 1;
            if (fdpmVar.fO(num, wbqVar) == fcylVar) {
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
