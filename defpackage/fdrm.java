package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fdrm implements fdpm {
    final /* synthetic */ fdcg a;
    final /* synthetic */ int b;
    final /* synthetic */ fdpm c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fdrm(fdcg fdcgVar, int i, fdpm fdpmVar) {
        this.a = fdcgVar;
        this.b = i;
        this.c = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        fdrl fdrlVar;
        if (fcxyVar instanceof fdrl) {
            fdrlVar = (fdrl) fcxyVar;
            int i = fdrlVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                fdrlVar.c = i - Integer.MIN_VALUE;
            } else {
                fdrlVar = new fdrl(this, fcxyVar);
            }
        }
        Object obj2 = fdrlVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = fdrlVar.c;
        if (i2 == 0) {
            fctl.b(obj2);
            fdcg fdcgVar = this.a;
            int i3 = this.b;
            int i4 = fdcgVar.a;
            if (i4 < i3) {
                fdcgVar.a = i4 + 1;
                return fctx.a;
            }
            fdpm fdpmVar = this.c;
            fdrlVar.c = 1;
            if (fdpmVar.fO(obj, fdrlVar) == fcylVar) {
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
