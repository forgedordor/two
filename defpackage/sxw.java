package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class sxw implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public sxw(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        sxv sxvVar;
        if (fcxyVar instanceof sxv) {
            sxvVar = (sxv) fcxyVar;
            int i = sxvVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                sxvVar.b = i - Integer.MIN_VALUE;
            } else {
                sxvVar = new sxv(this, fcxyVar);
            }
        }
        Object obj2 = sxvVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = sxvVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            Float f = new Float(((swe) obj).b);
            sxvVar.b = 1;
            if (fdpmVar.fO(f, sxvVar) == fcylVar) {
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
