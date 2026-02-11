package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class znh implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ znp b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public znh(fdpm fdpmVar, znp znpVar) {
        this.a = fdpmVar;
        this.b = znpVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        zng zngVar;
        if (fcxyVar instanceof zng) {
            zngVar = (zng) fcxyVar;
            int i = zngVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                zngVar.b = i - Integer.MIN_VALUE;
            } else {
                zngVar = new zng(this, fcxyVar);
            }
        }
        Object obj2 = zngVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = zngVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            zny znyVar = new zny(this.b.d.getAndSet(false), (oux) obj);
            zngVar.b = 1;
            if (fdpmVar.fO(znyVar, zngVar) == fcylVar) {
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
