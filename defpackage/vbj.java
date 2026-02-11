package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class vbj implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public vbj(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        vbi vbiVar;
        if (fcxyVar instanceof vbi) {
            vbiVar = (vbi) fcxyVar;
            int i = vbiVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                vbiVar.b = i - Integer.MIN_VALUE;
            } else {
                vbiVar = new vbi(this, fcxyVar);
            }
        }
        Object obj2 = vbiVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = vbiVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            doec doecVar = ((cwtl) obj).c ? doec.b : doec.c;
            vbiVar.b = 1;
            if (fdpmVar.fO(doecVar, vbiVar) == fcylVar) {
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
