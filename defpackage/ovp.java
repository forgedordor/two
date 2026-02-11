package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class ovp implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ fdat b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ovp(fdpm fdpmVar, fdat fdatVar) {
        this.a = fdpmVar;
        this.b = fdatVar;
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
        ovo ovoVar;
        fdpm fdpmVar;
        if (fcxyVar instanceof ovo) {
            ovoVar = (ovo) fcxyVar;
            int i = ovoVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                ovoVar.b = i - Integer.MIN_VALUE;
            } else {
                ovoVar = new ovo(this, fcxyVar);
            }
        }
        Object obj2 = ovoVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ovoVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar2 = this.a;
            fdat fdatVar = this.b;
            ovoVar.c = fdpmVar2;
            ovoVar.b = 1;
            Object objB = ((osg) obj).b(fdatVar, ovoVar);
            if (objB != fcylVar) {
                obj2 = objB;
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
        Object obj3 = ovoVar.c;
        fctl.b(obj2);
        fdpmVar = obj3;
        ovoVar.c = null;
        ovoVar.b = 2;
    }
}
