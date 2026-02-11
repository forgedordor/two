package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class aaib implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aaib(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        aaia aaiaVar;
        if (fcxyVar instanceof aaia) {
            aaiaVar = (aaia) fcxyVar;
            int i = aaiaVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                aaiaVar.b = i - Integer.MIN_VALUE;
            } else {
                aaiaVar = new aaia(this, fcxyVar);
            }
        }
        Object obj2 = aaiaVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = aaiaVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            Boolean boolValueOf = Boolean.valueOf(((zqw) obj).a() == zqx.a);
            aaiaVar.b = 1;
            if (fdpmVar.fO(boolValueOf, aaiaVar) == fcylVar) {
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
