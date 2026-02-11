package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class vza implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public vza(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        vyz vyzVar;
        if (fcxyVar instanceof vyz) {
            vyzVar = (vyz) fcxyVar;
            int i = vyzVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                vyzVar.b = i - Integer.MIN_VALUE;
            } else {
                vyzVar = new vyz(this, fcxyVar);
            }
        }
        Object obj2 = vyzVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = vyzVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            ajli ajliVarD = ((ajlh) obj).d();
            vyzVar.b = 1;
            if (fdpmVar.fO(ajliVarD, vyzVar) == fcylVar) {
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
