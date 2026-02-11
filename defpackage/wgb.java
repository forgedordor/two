package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class wgb implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public wgb(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        wga wgaVar;
        if (fcxyVar instanceof wga) {
            wgaVar = (wga) fcxyVar;
            int i = wgaVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                wgaVar.b = i - Integer.MIN_VALUE;
            } else {
                wgaVar = new wga(this, fcxyVar);
            }
        }
        Object obj2 = wgaVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = wgaVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            vzw vzwVar = (vzw) obj;
            ajli ajliVar = vzwVar != null ? vzwVar.a : ajli.NONE;
            wgaVar.b = 1;
            if (fdpmVar.fO(ajliVar, wgaVar) == fcylVar) {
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
