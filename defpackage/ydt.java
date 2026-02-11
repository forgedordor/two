package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class ydt implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ydt(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        yds ydsVar;
        if (fcxyVar instanceof yds) {
            ydsVar = (yds) fcxyVar;
            int i = ydsVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                ydsVar.b = i - Integer.MIN_VALUE;
            } else {
                ydsVar = new yds(this, fcxyVar);
            }
        }
        Object obj2 = ydsVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ydsVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            if (!((Boolean) ((fcti) obj).b).booleanValue()) {
                ydsVar.b = 1;
                if (fdpmVar.fO(obj, ydsVar) == fcylVar) {
                    return fcylVar;
                }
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
