package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class opf implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public opf(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        ope opeVar;
        if (fcxyVar instanceof ope) {
            opeVar = (ope) fcxyVar;
            int i = opeVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                opeVar.b = i - Integer.MIN_VALUE;
            } else {
                opeVar = new ope(this, fcxyVar);
            }
        }
        Object obj2 = opeVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = opeVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            Object obj3 = ((fcti) obj).b;
            if (obj3 != null) {
                opeVar.b = 1;
                if (fdpmVar.fO(obj3, opeVar) == fcylVar) {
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
