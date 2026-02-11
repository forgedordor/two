package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class yft implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public yft(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        yfs yfsVar;
        if (fcxyVar instanceof yfs) {
            yfsVar = (yfs) fcxyVar;
            int i = yfsVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                yfsVar.b = i - Integer.MIN_VALUE;
            } else {
                yfsVar = new yfs(this, fcxyVar);
            }
        }
        Object obj2 = yfsVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = yfsVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            if (((Boolean) obj).booleanValue()) {
                yfsVar.b = 1;
                if (fdpmVar.fO(obj, yfsVar) == fcylVar) {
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
