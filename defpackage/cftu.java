package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cftu implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cftu(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        cftt cfttVar;
        if (fcxyVar instanceof cftt) {
            cfttVar = (cftt) fcxyVar;
            int i = cfttVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                cfttVar.b = i - Integer.MIN_VALUE;
            } else {
                cfttVar = new cftt(this, fcxyVar);
            }
        }
        Object obj2 = cfttVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cfttVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            Object obj3 = ((fctk) obj).a;
            Throwable thC = fctk.c(obj3);
            if (thC != null) {
                throw thC;
            }
            cfttVar.b = 1;
            if (fdpmVar.fO(obj3, cfttVar) == fcylVar) {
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
