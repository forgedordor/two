package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class lkr implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public lkr(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        lkq lkqVar;
        if (fcxyVar instanceof lkq) {
            lkqVar = (lkq) fcxyVar;
            int i = lkqVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                lkqVar.b = i - Integer.MIN_VALUE;
            } else {
                lkqVar = new lkq(this, fcxyVar);
            }
        }
        Object obj2 = lkqVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = lkqVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            lmv lmvVar = (lmv) obj;
            if (lmvVar instanceof lmk) {
                throw ((lmk) lmvVar).a;
            }
            if (!(lmvVar instanceof ljt)) {
                if ((lmvVar instanceof lmf) || (lmvVar instanceof lmz)) {
                    throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                }
                throw new fctg();
            }
            Object obj3 = ((ljt) lmvVar).a;
            lkqVar.b = 1;
            if (fdpmVar.fO(obj3, lkqVar) == fcylVar) {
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
