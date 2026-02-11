package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class vyg implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public vyg(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        vyf vyfVar;
        if (fcxyVar instanceof vyf) {
            vyfVar = (vyf) fcxyVar;
            int i = vyfVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                vyfVar.b = i - Integer.MIN_VALUE;
            } else {
                vyfVar = new vyf(this, fcxyVar);
            }
        }
        Object obj2 = vyfVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = vyfVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            ajna ajnaVarE = ((ajlh) obj).e();
            vyfVar.b = 1;
            if (fdpmVar.fO(ajnaVarE, vyfVar) == fcylVar) {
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
