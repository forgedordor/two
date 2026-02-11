package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class znc implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ ajma b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public znc(fdpm fdpmVar, ajma ajmaVar) {
        this.a = fdpmVar;
        this.b = ajmaVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r8v12, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0069, code lost:
    
        if (r9.fO(r8, r0) != r1) goto L26;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        znb znbVar;
        fdpm fdpmVar;
        ajly ajlyVar;
        fdpm fdpmVar2;
        if (fcxyVar instanceof znb) {
            znbVar = (znb) fcxyVar;
            int i = znbVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                znbVar.b = i - Integer.MIN_VALUE;
            } else {
                znbVar = new znb(this, fcxyVar);
            }
        }
        Object obj2 = znbVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = znbVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpmVar = this.a;
            zmt zmtVar = (zmt) obj;
            if (zmtVar != null) {
                eiju eijuVarH = this.b.h(zmtVar.a);
                eijuVarH.getClass();
                znbVar.c = fdpmVar;
                znbVar.b = 1;
                Object objC = fdxs.c(eijuVarH, znbVar);
                if (objC != fcylVar) {
                    obj2 = objC;
                    fdpmVar2 = fdpmVar;
                }
                return fcylVar;
            }
            ajlyVar = null;
            znbVar.c = null;
            znbVar.b = 2;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(obj2);
                return fctx.a;
            }
            Object obj3 = znbVar.c;
            fctl.b(obj2);
            fdpmVar2 = obj3;
        }
        ajly ajlyVar2 = (ajly) obj2;
        fdpmVar = fdpmVar2;
        ajlyVar = ajlyVar2;
        znbVar.c = null;
        znbVar.b = 2;
    }
}
