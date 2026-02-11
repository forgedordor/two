package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ejak implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ejak(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r7v7, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0055, code lost:
    
        if (r7.fO(r8, r0) == r1) goto L24;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        ejaj ejajVar;
        fdpm fdpmVar;
        if (fcxyVar instanceof ejaj) {
            ejajVar = (ejaj) fcxyVar;
            int i = ejajVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                ejajVar.b = i - Integer.MIN_VALUE;
            } else {
                ejajVar = new ejaj(this, fcxyVar);
            }
        }
        Object obj2 = ejajVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ejajVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar2 = this.a;
            ejajVar.c = fdpmVar2;
            ejajVar.b = 1;
            Object objC = ((fdkf) obj).c(ejajVar);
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
        Object obj3 = ejajVar.c;
        fctl.b(obj2);
        fdpmVar = obj3;
        ejajVar.c = null;
        ejajVar.b = 2;
    }
}
