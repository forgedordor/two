package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class ctsh implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ ctsy b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ctsh(fdpm fdpmVar, ctsy ctsyVar) {
        this.a = fdpmVar;
        this.b = ctsyVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r7v7, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0057, code lost:
    
        if (r7.fO(r8, r0) == r1) goto L24;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        ctsg ctsgVar;
        fdpm fdpmVar;
        if (fcxyVar instanceof ctsg) {
            ctsgVar = (ctsg) fcxyVar;
            int i = ctsgVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                ctsgVar.b = i - Integer.MIN_VALUE;
            } else {
                ctsgVar = new ctsg(this, fcxyVar);
            }
        }
        Object obj2 = ctsgVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ctsgVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar2 = this.a;
            ctsy ctsyVar = this.b;
            ctsgVar.c = fdpmVar2;
            ctsgVar.b = 1;
            Object objL = ctsy.l(ctsyVar, (cudx) obj, ctsgVar);
            if (objL != fcylVar) {
                obj2 = objL;
                fdpmVar = fdpmVar2;
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj2);
            return fctx.a;
        }
        Object obj3 = ctsgVar.c;
        fctl.b(obj2);
        fdpmVar = obj3;
        ctsgVar.c = null;
        ctsgVar.b = 2;
    }
}
