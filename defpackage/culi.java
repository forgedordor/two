package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class culi implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public culi(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        culh culhVar;
        if (fcxyVar instanceof culh) {
            culhVar = (culh) fcxyVar;
            int i = culhVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                culhVar.b = i - Integer.MIN_VALUE;
            } else {
                culhVar = new culh(this, fcxyVar);
            }
        }
        Object obj2 = culhVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = culhVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            Boolean boolValueOf = Boolean.valueOf(culf.a((culp) obj));
            culhVar.b = 1;
            if (fdpmVar.fO(boolValueOf, culhVar) == fcylVar) {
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
