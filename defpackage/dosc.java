package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dosc extends fcyz implements fdat {
    Object a;
    Object b;
    int c;
    final /* synthetic */ dosd d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dosc(dosd dosdVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.d = dosdVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dosc) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0069, code lost:
    
        if (r4.bc(r7, r6) == r0) goto L21;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object obj2;
        Object obj3;
        fcyl fcylVar = fcyl.a;
        int i = this.c;
        if (i == 0) {
            fctl.b(obj);
            dosd dosdVar = this.d;
            adgp adgpVarBk = dosdVar.bk();
            doqe doqeVar = new doqe(dosdVar.bj());
            addy addyVar = dosdVar.ao;
            if (addyVar == null) {
                fdbq.c("accountSignIn");
                addyVar = null;
            }
            this.a = adgpVarBk;
            this.b = doqeVar;
            this.c = 1;
            obj = addyVar.a(this);
            if (obj != fcylVar) {
                obj2 = adgpVarBk;
                obj3 = doqeVar;
            }
            return fcylVar;
        }
        if (i != 1) {
            fctl.b(obj);
            return fctx.a;
        }
        obj3 = this.b;
        obj2 = this.a;
        fctl.b(obj);
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        dosd dosdVar2 = this.d;
        String str = dosdVar2.al;
        if (str == null) {
            fdbq.c("mimeType");
            str = null;
        }
        ((adgp) obj2).b((doqh) obj3, zBooleanValue, str);
        dosb dosbVar = new dosb(dosdVar2, null);
        this.a = null;
        this.b = null;
        this.c = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new dosc(this.d, fcxyVar);
    }
}
