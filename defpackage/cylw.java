package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cylw implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cylw(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        cylv cylvVar;
        if (fcxyVar instanceof cylv) {
            cylvVar = (cylv) fcxyVar;
            int i = cylvVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                cylvVar.b = i - Integer.MIN_VALUE;
            } else {
                cylvVar = new cylv(this, fcxyVar);
            }
        }
        Object obj2 = cylvVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cylvVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            Object obj3 = ((fctk) obj).a;
            if (true == (obj3 instanceof fctj)) {
                obj3 = null;
            }
            Object obj4 = (ekgb) obj3;
            if (obj4 == null) {
                obj4 = fcvo.a;
            }
            cylvVar.b = 1;
            if (fdpmVar.fO(obj4, cylvVar) == fcylVar) {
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
