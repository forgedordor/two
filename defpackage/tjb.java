package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class tjb implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public tjb(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        tja tjaVar;
        if (fcxyVar instanceof tja) {
            tjaVar = (tja) fcxyVar;
            int i = tjaVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                tjaVar.b = i - Integer.MIN_VALUE;
            } else {
                tjaVar = new tja(this, fcxyVar);
            }
        }
        Object obj2 = tjaVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = tjaVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            if (((Boolean) obj).booleanValue()) {
                tjaVar.b = 1;
                if (fdpmVar.fO(obj, tjaVar) == fcylVar) {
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
