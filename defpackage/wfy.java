package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class wfy implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public wfy(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        wfx wfxVar;
        if (fcxyVar instanceof wfx) {
            wfxVar = (wfx) fcxyVar;
            int i = wfxVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                wfxVar.b = i - Integer.MIN_VALUE;
            } else {
                wfxVar = new wfx(this, fcxyVar);
            }
        }
        Object obj2 = wfxVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = wfxVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            wac wacVar = (wac) obj;
            vzw vzwVar = wacVar instanceof vzw ? (vzw) wacVar : null;
            wfxVar.b = 1;
            if (fdpmVar.fO(vzwVar, wfxVar) == fcylVar) {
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
