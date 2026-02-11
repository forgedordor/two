package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class caky implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ calt b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public caky(fdpm fdpmVar, calt caltVar) {
        this.a = fdpmVar;
        this.b = caltVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r11v8, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r11v9, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0079, code lost:
    
        if (r11.fO(r12, r0) != r1) goto L26;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        cakx cakxVar;
        fdpm fdpmVar;
        fdpm fdpmVar2;
        if (fcxyVar instanceof cakx) {
            cakxVar = (cakx) fcxyVar;
            int i = cakxVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                cakxVar.b = i - Integer.MIN_VALUE;
            } else {
                cakxVar = new cakx(this, fcxyVar);
            }
        }
        Object objC = cakxVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cakxVar.b;
        if (i2 == 0) {
            fctl.b(objC);
            fdpm fdpmVar3 = this.a;
            calt caltVar = this.b;
            cakxVar.c = fdpmVar3;
            cakxVar.b = 1;
            fcyi fcyiVar = fcyi.a;
            fdjz fdjzVar = fdjz.a;
            fdkf fdkfVarB = fdin.b(caltVar.b, eicg.a(fcyiVar), fdjzVar, new cals(null, obj, caltVar));
            if (fdkfVarB != fcylVar) {
                objC = fdkfVarB;
                fdpmVar = fdpmVar3;
            }
            return fcylVar;
        }
        if (i2 == 1) {
            Object obj2 = cakxVar.c;
            fctl.b(objC);
            fdpmVar = obj2;
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objC);
                return fctx.a;
            }
            Object obj3 = cakxVar.c;
            fctl.b(objC);
            fdpmVar2 = obj3;
            cakxVar.c = null;
            cakxVar.b = 3;
        }
        cakxVar.c = fdpmVar;
        cakxVar.b = 2;
        objC = ((fdkf) objC).c(cakxVar);
        fdpmVar2 = fdpmVar;
        if (objC != fcylVar) {
            cakxVar.c = null;
            cakxVar.b = 3;
        }
        return fcylVar;
    }
}
