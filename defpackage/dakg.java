package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class dakg implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dakg(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        dakf dakfVar;
        if (fcxyVar instanceof dakf) {
            dakfVar = (dakf) fcxyVar;
            int i = dakfVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                dakfVar.b = i - Integer.MIN_VALUE;
            } else {
                dakfVar = new dakf(this, fcxyVar);
            }
        }
        Object obj2 = dakfVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dakfVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            dajz dajzVar = new dajz(obj);
            dakfVar.b = 1;
            if (fdpmVar.fO(dajzVar, dakfVar) == fcylVar) {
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
