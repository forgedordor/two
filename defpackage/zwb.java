package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class zwb implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public zwb(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        zwa zwaVar;
        if (fcxyVar instanceof zwa) {
            zwaVar = (zwa) fcxyVar;
            int i = zwaVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                zwaVar.b = i - Integer.MIN_VALUE;
            } else {
                zwaVar = new zwa(this, fcxyVar);
            }
        }
        Object obj2 = zwaVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = zwaVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            wac wacVar = (wac) obj;
            vwv vwvVar = wacVar instanceof vwv ? (vwv) wacVar : null;
            zwaVar.b = 1;
            if (fdpmVar.fO(vwvVar, zwaVar) == fcylVar) {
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
