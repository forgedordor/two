package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class zwu implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ zww b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public zwu(fdpm fdpmVar, zww zwwVar) {
        this.a = fdpmVar;
        this.b = zwwVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        zwt zwtVar;
        boolean z;
        if (fcxyVar instanceof zwt) {
            zwtVar = (zwt) fcxyVar;
            int i = zwtVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                zwtVar.b = i - Integer.MIN_VALUE;
            } else {
                zwtVar = new zwt(this, fcxyVar);
            }
        }
        Object obj2 = zwtVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = zwtVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            if (((ajlh) obj).e().g) {
                this.b.g.isPresent();
                z = true;
            } else {
                z = false;
            }
            Boolean boolValueOf = Boolean.valueOf(z);
            zwtVar.b = 1;
            if (fdpmVar.fO(boolValueOf, zwtVar) == fcylVar) {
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
