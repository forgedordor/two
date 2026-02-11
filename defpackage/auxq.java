package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class auxq implements auyl {
    private final fctc a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public auxq(fdae fdaeVar) {
        this.a = fctd.a(fdaeVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005c, code lost:
    
        if (defpackage.fdkj.b(r0) == r1) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fdpm fdpmVar, fcxy fcxyVar) throws Throwable {
        auxp auxpVar;
        if (fcxyVar instanceof auxp) {
            auxpVar = (auxp) fcxyVar;
            int i = auxpVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                auxpVar.c = i - Integer.MIN_VALUE;
            } else {
                auxpVar = new auxp(this, fcxyVar);
            }
        }
        Object obj = auxpVar.a;
        Object obj2 = fcyl.a;
        int i2 = auxpVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            fdlr fdlrVar = (fdlr) auxpVar.u().get(fdlr.c);
            if (fdlrVar != null) {
                fdlw.g(fdlrVar);
            }
            Object objC = c();
            auxpVar.c = 1;
            if (fdpmVar.fO(objC, auxpVar) != obj2) {
            }
            return obj2;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
            throw new fcta();
        }
        fctl.b(obj);
        auxpVar.c = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.auyl
    public final Object b() {
        return c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object c() {
        return this.a.a();
    }
}
