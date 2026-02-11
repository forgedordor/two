package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dhrk implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ fdat b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dhrk(fdpm fdpmVar, fdat fdatVar) {
        this.a = fdpmVar;
        this.b = fdatVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r7v5, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0064, code lost:
    
        if (r7.fO(r2, r0) == r1) goto L26;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        dhrj dhrjVar;
        Object obj2;
        fdpm fdpmVar;
        if (fcxyVar instanceof dhrj) {
            dhrjVar = (dhrj) fcxyVar;
            int i = dhrjVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                dhrjVar.b = i - Integer.MIN_VALUE;
            } else {
                dhrjVar = new dhrj(this, fcxyVar);
            }
        }
        Object obj3 = dhrjVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dhrjVar.b;
        if (i2 == 0) {
            fctl.b(obj3);
            fdpm fdpmVar2 = this.a;
            fdat fdatVar = this.b;
            dhrjVar.c = obj;
            dhrjVar.d = fdpmVar2;
            dhrjVar.b = 1;
            Object objA = fdatVar.a(obj, dhrjVar);
            if (objA != fcylVar) {
                obj2 = obj;
                fdpmVar = fdpmVar2;
                obj3 = objA;
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj3);
            return fctx.a;
        }
        Object obj4 = dhrjVar.d;
        obj2 = dhrjVar.c;
        fctl.b(obj3);
        fdpmVar = obj4;
        if (((Boolean) obj3).booleanValue()) {
            dhrjVar.c = null;
            dhrjVar.d = null;
            dhrjVar.b = 2;
        }
        return fctx.a;
    }
}
