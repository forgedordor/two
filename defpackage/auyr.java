package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class auyr implements auyl {
    private final fdvc a;
    private final Object b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public auyr(fdvc fdvcVar) {
        this.a = fdvcVar;
        this.b = fdvcVar.c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fdpm fdpmVar, fcxy fcxyVar) throws Throwable {
        auyq auyqVar;
        if (fcxyVar instanceof auyq) {
            auyqVar = (auyq) fcxyVar;
            int i = auyqVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                auyqVar.c = i - Integer.MIN_VALUE;
            } else {
                auyqVar = new auyq(this, fcxyVar);
            }
        }
        Object obj = auyqVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = auyqVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            fdvc fdvcVar = this.a;
            auyqVar.c = 1;
            if (fdvcVar.a(fdpmVar, auyqVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
        }
        throw new fcta();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.auyl
    public final Object b() {
        return this.b;
    }
}
