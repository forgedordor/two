package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class weg implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public weg(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        wef wefVar;
        if (fcxyVar instanceof wef) {
            wefVar = (wef) fcxyVar;
            int i = wefVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                wefVar.b = i - Integer.MIN_VALUE;
            } else {
                wefVar = new wef(this, fcxyVar);
            }
        }
        Object obj2 = wefVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = wefVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            String str = ((wcg) obj).a;
            wefVar.b = 1;
            if (fdpmVar.fO(str, wefVar) == fcylVar) {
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
