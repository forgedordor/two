package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cmif implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ cmio b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cmif(fdpm fdpmVar, cmio cmioVar) {
        this.a = fdpmVar;
        this.b = cmioVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r7v7, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005a, code lost:
    
        if (r7.fO(r8, r0) == r1) goto L24;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        cmie cmieVar;
        fdpm fdpmVar;
        if (fcxyVar instanceof cmie) {
            cmieVar = (cmie) fcxyVar;
            int i = cmieVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                cmieVar.b = i - Integer.MIN_VALUE;
            } else {
                cmieVar = new cmie(this, fcxyVar);
            }
        }
        Object obj2 = cmieVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cmieVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar2 = this.a;
            bubz bubzVar = (bubz) obj;
            cmio cmioVar = this.b;
            bubzVar.getClass();
            cmieVar.c = fdpmVar2;
            cmieVar.b = 1;
            Object objT = cmioVar.t(bubzVar, cmieVar);
            if (objT != fcylVar) {
                obj2 = objT;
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
        Object obj3 = cmieVar.c;
        fctl.b(obj2);
        fdpmVar = obj3;
        cmieVar.c = null;
        cmieVar.b = 2;
    }
}
