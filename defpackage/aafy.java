package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class aafy implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aafy(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        aafx aafxVar;
        if (fcxyVar instanceof aafx) {
            aafxVar = (aafx) fcxyVar;
            int i = aafxVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                aafxVar.b = i - Integer.MIN_VALUE;
            } else {
                aafxVar = new aafx(this, fcxyVar);
            }
        }
        Object obj2 = aafxVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = aafxVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            akcy akcyVarG = ((ajlk) obj).g();
            Integer numB = akcyVarG != null ? akcyVarG.b() : null;
            aafxVar.b = 1;
            if (fdpmVar.fO(numB, aafxVar) == fcylVar) {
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
