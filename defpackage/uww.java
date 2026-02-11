package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class uww implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public uww(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        uwv uwvVar;
        uwq uwqVar;
        if (fcxyVar instanceof uwv) {
            uwvVar = (uwv) fcxyVar;
            int i = uwvVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                uwvVar.b = i - Integer.MIN_VALUE;
            } else {
                uwvVar = new uwv(this, fcxyVar);
            }
        }
        Object obj2 = uwvVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = uwvVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            String str = ((vvw) obj).a;
            if (str == null || str.length() == 0) {
                uwqVar = uwq.a;
            } else {
                uwqVar = ((long) str.length()) < ((Number) crbf.bo.e()).longValue() ? uwq.b : uwq.c;
            }
            uwvVar.b = 1;
            if (fdpmVar.fO(uwqVar, uwvVar) == fcylVar) {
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
