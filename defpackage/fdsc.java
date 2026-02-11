package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final /* synthetic */ class fdsc {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(fdpm fdpmVar, Object obj, Object obj2, fcxy fcxyVar) throws Throwable {
        fdrq fdrqVar;
        if (fcxyVar instanceof fdrq) {
            fdrqVar = (fdrq) fcxyVar;
            int i = fdrqVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                fdrqVar.c = i - Integer.MIN_VALUE;
            } else {
                fdrqVar = new fdrq(fcxyVar);
            }
        }
        Object obj3 = fdrqVar.b;
        Object obj4 = fcyl.a;
        int i2 = fdrqVar.c;
        if (i2 == 0) {
            fctl.b(obj3);
            fdrqVar.a = obj2;
            fdrqVar.c = 1;
            if (fdpmVar.fO(obj, fdrqVar) == obj4) {
                return obj4;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            obj2 = fdrqVar.a;
            fctl.b(obj3);
        }
        throw new fdvn(obj2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final fdpl b(fdpl fdplVar, int i) {
        if (i > 0) {
            return new fdrs(fdplVar, i);
        }
        throw new IllegalArgumentException(a.e(i, "Requested element count ", " should be positive"));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final fdpl c(fdpl fdplVar, fdau fdauVar) {
        return new fdui(new fdsb(fdplVar, fdauVar, null));
    }
}
