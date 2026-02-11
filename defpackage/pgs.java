package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class pgs implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ pex b;
    final /* synthetic */ fdap c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public pgs(fdpm fdpmVar, pex pexVar, fdap fdapVar) {
        this.a = fdpmVar;
        this.b = pexVar;
        this.c = fdapVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r8v8, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005a, code lost:
    
        if (r8.fO(r9, r0) == r1) goto L24;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        pgr pgrVar;
        fdpm fdpmVar;
        if (fcxyVar instanceof pgr) {
            pgrVar = (pgr) fcxyVar;
            int i = pgrVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                pgrVar.b = i - Integer.MIN_VALUE;
            } else {
                pgrVar = new pgr(this, fcxyVar);
            }
        }
        Object obj2 = pgrVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = pgrVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar2 = this.a;
            pex pexVar = this.b;
            fdap fdapVar = this.c;
            pgrVar.c = fdpmVar2;
            pgrVar.b = 1;
            Object objC = phx.c(pexVar, true, false, fdapVar, pgrVar);
            if (objC != fcylVar) {
                obj2 = objC;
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
        Object obj3 = pgrVar.c;
        fctl.b(obj2);
        fdpmVar = obj3;
        pgrVar.c = null;
        pgrVar.b = 2;
    }
}
