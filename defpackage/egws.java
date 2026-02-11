package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class egws implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ fdat b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public egws(fdpm fdpmVar, fdat fdatVar) {
        this.a = fdpmVar;
        this.b = fdatVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        egwr egwrVar;
        if (fcxyVar instanceof egwr) {
            egwrVar = (egwr) fcxyVar;
            int i = egwrVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                egwrVar.b = i - Integer.MIN_VALUE;
            } else {
                egwrVar = new egwr(this, fcxyVar);
            }
        }
        Object obj2 = egwrVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = egwrVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            fdui fduiVar = new fdui(new egwu(this.b, obj, null));
            egwrVar.b = 1;
            if (fdpmVar.fO(fduiVar, egwrVar) == fcylVar) {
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
