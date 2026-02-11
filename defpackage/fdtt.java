package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fdtt implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ fdcg b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fdtt(fdpm fdpmVar, fdcg fdcgVar) {
        this.a = fdpmVar;
        this.b = fdcgVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        fdts fdtsVar;
        if (fcxyVar instanceof fdts) {
            fdtsVar = (fdts) fcxyVar;
            int i = fdtsVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                fdtsVar.c = i - Integer.MIN_VALUE;
            } else {
                fdtsVar = new fdts(this, fcxyVar);
            }
        }
        Object obj2 = fdtsVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = fdtsVar.c;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            fdcg fdcgVar = this.b;
            int i3 = fdcgVar.a;
            fdcgVar.a = i3 + 1;
            if (i3 < 0) {
                throw new ArithmeticException("Index overflow has happened");
            }
            fcvv fcvvVar = new fcvv(i3, obj);
            fdtsVar.c = 1;
            if (fdpmVar.fO(fcvvVar, fdtsVar) == fcylVar) {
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
