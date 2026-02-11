package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class aagj implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aagj(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        aagi aagiVar;
        if (fcxyVar instanceof aagi) {
            aagiVar = (aagi) fcxyVar;
            int i = aagiVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                aagiVar.b = i - Integer.MIN_VALUE;
            } else {
                aagiVar = new aagi(this, fcxyVar);
            }
        }
        Object obj2 = aagiVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = aagiVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            akcy akcyVarG = ((ajlk) obj).g();
            Integer numB = akcyVarG != null ? akcyVarG.b() : null;
            aagiVar.b = 1;
            if (fdpmVar.fO(numB, aagiVar) == fcylVar) {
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
