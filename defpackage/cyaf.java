package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cyaf implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cyaf(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        cyae cyaeVar;
        if (fcxyVar instanceof cyae) {
            cyaeVar = (cyae) fcxyVar;
            int i = cyaeVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                cyaeVar.b = i - Integer.MIN_VALUE;
            } else {
                cyaeVar = new cyae(this, fcxyVar);
            }
        }
        Object obj2 = cyaeVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cyaeVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            Boolean boolValueOf = Boolean.valueOf(((cnza) obj).f);
            cyaeVar.b = 1;
            if (fdpmVar.fO(boolValueOf, cyaeVar) == fcylVar) {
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
