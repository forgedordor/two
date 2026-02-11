package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class afvk implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ afvn b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public afvk(fdpm fdpmVar, afvn afvnVar) {
        this.a = fdpmVar;
        this.b = afvnVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r9v7, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0062, code lost:
    
        if (r9.fO(r10, r0) == r1) goto L24;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        afvj afvjVar;
        fdpm fdpmVar;
        if (fcxyVar instanceof afvj) {
            afvjVar = (afvj) fcxyVar;
            int i = afvjVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                afvjVar.b = i - Integer.MIN_VALUE;
            } else {
                afvjVar = new afvj(this, fcxyVar);
            }
        }
        Object obj2 = afvjVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = afvjVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar2 = this.a;
            afvn afvnVar = this.b;
            afvjVar.c = fdpmVar2;
            afvjVar.b = 1;
            Object objA = fdin.a(eicg.a(afvnVar.b), new afvi(null, (String) obj, afvnVar), afvjVar);
            if (objA != fcylVar) {
                obj2 = objA;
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
        Object obj3 = afvjVar.c;
        fctl.b(obj2);
        fdpmVar = obj3;
        afvjVar.c = null;
        afvjVar.b = 2;
    }
}
