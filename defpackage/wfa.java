package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class wfa implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ wfk b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public wfa(fdpm fdpmVar, wfk wfkVar) {
        this.a = fdpmVar;
        this.b = wfkVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        wez wezVar;
        if (fcxyVar instanceof wez) {
            wezVar = (wez) fcxyVar;
            int i = wezVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                wezVar.b = i - Integer.MIN_VALUE;
            } else {
                wezVar = new wez(this, fcxyVar);
            }
        }
        Object obj2 = wezVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = wezVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            wfl wflVar = new wfl(zBooleanValue ? djrr.bI : djrr.bJ, new wfc(this.b, zBooleanValue));
            wezVar.b = 1;
            if (fdpmVar.fO(wflVar, wezVar) == fcylVar) {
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
