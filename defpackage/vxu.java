package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class vxu implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public vxu(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        vxt vxtVar;
        if (fcxyVar instanceof vxt) {
            vxtVar = (vxt) fcxyVar;
            int i = vxtVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                vxtVar.b = i - Integer.MIN_VALUE;
            } else {
                vxtVar = new vxt(this, fcxyVar);
            }
        }
        Object obj2 = vxtVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = vxtVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            ajlj ajljVarC = ((ajlk) obj).c();
            vxtVar.b = 1;
            if (fdpmVar.fO(ajljVarC, vxtVar) == fcylVar) {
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
