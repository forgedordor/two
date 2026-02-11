package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class ydz implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ydz(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        ydy ydyVar;
        if (fcxyVar instanceof ydy) {
            ydyVar = (ydy) fcxyVar;
            int i = ydyVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                ydyVar.b = i - Integer.MIN_VALUE;
            } else {
                ydyVar = new ydy(this, fcxyVar);
            }
        }
        Object obj2 = ydyVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ydyVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            Integer num = new Integer(((ekgb) obj).size());
            ydyVar.b = 1;
            if (fdpmVar.fO(num, ydyVar) == fcylVar) {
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
