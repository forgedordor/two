package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class yef implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public yef(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        yee yeeVar;
        if (fcxyVar instanceof yee) {
            yeeVar = (yee) fcxyVar;
            int i = yeeVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                yeeVar.b = i - Integer.MIN_VALUE;
            } else {
                yeeVar = new yee(this, fcxyVar);
            }
        }
        Object obj2 = yeeVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = yeeVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            oux ouxVar = (oux) ((fcti) obj).a;
            yeeVar.b = 1;
            if (fdpmVar.fO(ouxVar, yeeVar) == fcylVar) {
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
