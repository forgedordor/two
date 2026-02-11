package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dsdq extends fcyz implements fdat {
    int a;
    final /* synthetic */ dsdu b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dsdq(dsdu dsduVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = dsduVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dsdq) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0063, code lost:
    
        if (r6.b(r1.a(), r5) == r0) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003e  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            dsdu dsduVar = this.b;
            this.a = 1;
            if (dsduVar.b.b(dsduVar.g.a(), this) != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            fctl.b(obj);
            if (i != 2) {
                if (i == 3) {
                }
                return fctx.a;
            }
            dsdu dsduVar2 = this.b;
            this.a = 3;
            if (dsduVar2.b.b(dsduVar2.f.a(), this) != fcylVar) {
            }
            return fcylVar;
            dsdu dsduVar3 = this.b;
            dxml dxmlVar = dsduVar3.i;
            if (dxmlVar != null) {
                dxmn dxmnVar = dsduVar3.b;
                this.a = 4;
            }
            return fctx.a;
        }
        fctl.b(obj);
        dsdu dsduVar4 = this.b;
        this.a = 2;
        if (dsduVar4.b.b(dsduVar4.h.a(), this) != fcylVar) {
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new dsdq(this.b, fcxyVar);
    }
}
