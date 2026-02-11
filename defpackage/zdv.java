package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class zdv implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public zdv(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        zdu zduVar;
        if (fcxyVar instanceof zdu) {
            zduVar = (zdu) fcxyVar;
            int i = zduVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                zduVar.b = i - Integer.MIN_VALUE;
            } else {
                zduVar = new zdu(this, fcxyVar);
            }
        }
        Object obj2 = zduVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = zduVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            diia diiaVar = (diia) obj;
            dkob dkobVar = diiaVar != null ? new dkob(diiaVar) : null;
            zduVar.b = 1;
            if (fdpmVar.fO(dkobVar, zduVar) == fcylVar) {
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
