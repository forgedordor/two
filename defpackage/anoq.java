package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class anoq implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public anoq(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r7v8, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005c, code lost:
    
        if (r7.fO(r8, r0) == r1) goto L24;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        anop anopVar;
        fdpm fdpmVar;
        if (fcxyVar instanceof anop) {
            anopVar = (anop) fcxyVar;
            int i = anopVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                anopVar.b = i - Integer.MIN_VALUE;
            } else {
                anopVar = new anop(this, fcxyVar);
            }
        }
        Object obj2 = anopVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = anopVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar2 = this.a;
            eiju eijuVarB = ((anpj) obj).b();
            eijuVarB.getClass();
            anopVar.c = fdpmVar2;
            anopVar.b = 1;
            Object objC = fdxs.c(eijuVarB, anopVar);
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
        Object obj3 = anopVar.c;
        fctl.b(obj2);
        fdpmVar = obj3;
        anopVar.c = null;
        anopVar.b = 2;
    }
}
