package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fdpd implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fdpd(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        fdpc fdpcVar;
        if (fcxyVar instanceof fdpc) {
            fdpcVar = (fdpc) fcxyVar;
            int i = fdpcVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                fdpcVar.c = i - Integer.MIN_VALUE;
            } else {
                fdpcVar = new fdpc(this, fcxyVar);
            }
        }
        Object obj2 = fdpcVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = fdpcVar.c;
        if (i2 == 0) {
            fctl.b(obj2);
            fdlw.f(fdpcVar.u());
            fdpm fdpmVar = this.a;
            fdpcVar.c = 1;
            if (fdpmVar.fO(obj, fdpcVar) == fcylVar) {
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
