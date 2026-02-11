package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class wbn implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public wbn(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        wbm wbmVar;
        if (fcxyVar instanceof wbm) {
            wbmVar = (wbm) fcxyVar;
            int i = wbmVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                wbmVar.b = i - Integer.MIN_VALUE;
            } else {
                wbmVar = new wbm(this, fcxyVar);
            }
        }
        Object obj2 = wbmVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = wbmVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            String str = ((vvw) obj).a;
            if (str == null) {
                str = "";
            }
            wbmVar.b = 1;
            if (fdpmVar.fO(str, wbmVar) == fcylVar) {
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
