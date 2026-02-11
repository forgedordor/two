package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class yru implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ yrp b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public yru(fdpm fdpmVar, yrp yrpVar) {
        this.a = fdpmVar;
        this.b = yrpVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        yrt yrtVar;
        if (fcxyVar instanceof yrt) {
            yrtVar = (yrt) fcxyVar;
            int i = yrtVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                yrtVar.b = i - Integer.MIN_VALUE;
            } else {
                yrtVar = new yrt(this, fcxyVar);
            }
        }
        Object obj2 = yrtVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = yrtVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            yrx yrxVarA = yrw.a(this.b, (dkgq) obj);
            yrtVar.b = 1;
            if (fdpmVar.fO(yrxVarA, yrtVar) == fcylVar) {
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
