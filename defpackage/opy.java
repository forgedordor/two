package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class opy implements fdpm {
    final /* synthetic */ fdci a;
    final /* synthetic */ fdau b;
    final /* synthetic */ fdpm c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public opy(fdci fdciVar, fdau fdauVar, fdpm fdpmVar) {
        this.a = fdciVar;
        this.b = fdauVar;
        this.c = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0051, code lost:
    
        if (r8 != r1) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0065, code lost:
    
        if (r8.fO(r9, r0) == r1) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006b, code lost:
    
        return r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        opx opxVar;
        fdci fdciVar;
        if (fcxyVar instanceof opx) {
            opxVar = (opx) fcxyVar;
            int i = opxVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                opxVar.c = i - Integer.MIN_VALUE;
            } else {
                opxVar = new opx(this, fcxyVar);
            }
        }
        Object obj2 = opxVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = opxVar.c;
        if (i2 == 0) {
            fctl.b(obj2);
            fdci fdciVar2 = this.a;
            Object obj3 = fdciVar2.a;
            if (obj3 != oqf.a) {
                fdau fdauVar = this.b;
                opxVar.d = fdciVar2;
                opxVar.c = 1;
                obj = fdauVar.a(obj3, obj, opxVar);
            }
            obj2 = obj;
            fdciVar = fdciVar2;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(obj2);
                return fctx.a;
            }
            fdciVar = opxVar.d;
            fctl.b(obj2);
        }
        fdciVar.a = obj2;
        fdpm fdpmVar = this.c;
        Object obj4 = this.a.a;
        opxVar.d = null;
        opxVar.c = 2;
    }
}
