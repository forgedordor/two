package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class cscz extends fcyz implements fdat {
    Object a;
    Object b;
    Object c;
    Object d;
    int e;
    final /* synthetic */ csda f;
    final /* synthetic */ csch g;
    final /* synthetic */ cscy h;
    final /* synthetic */ csdb i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cscz(csda csdaVar, csch cschVar, cscy cscyVar, csdb csdbVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.f = csdaVar;
        this.g = cschVar;
        this.h = cscyVar;
        this.i = csdbVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cscz) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:36:0x0009 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00a3, code lost:
    
        if (r0.b(r13, r21) != r10) goto L33;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.Object] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object objB;
        Object objH;
        eieu eieuVar;
        cscy cscyVar;
        csch cschVar;
        fcyl fcylVar = fcyl.a;
        int i = this.e;
        ?? r1 = 1;
        try {
            if (i == 0) {
                fctl.b(obj);
                csek csekVar = (csek) this.f.c.b();
                csch cschVar2 = this.g;
                this.e = 1;
                objB = csek.b(csekVar, cschVar2, null, null, null, false, null, null, this, 190);
                if (objB != fcylVar) {
                }
                return fcylVar;
            }
            if (i == 1) {
                fctl.b(obj);
                objB = obj;
            } else {
                if (i != 2) {
                    fctl.b(obj);
                    return fctx.a;
                }
                Object obj2 = this.d;
                ?? r2 = this.c;
                ?? r3 = this.b;
                ?? r4 = this.a;
                fctl.b(obj);
                objH = obj;
                r1 = obj2;
                cschVar = r2;
                cscyVar = r3;
                eieuVar = r4;
                csdd csddVar = (csdd) objH;
                fczl.a(eieuVar, null);
                cseu cseuVar = (cseu) this.f.a.b();
                csev csevVar = new csev(this.g, csddVar, this.h.a(), eoeo.REINFORCEMENT, null, false, 48);
                this.a = null;
                this.b = null;
                this.c = null;
                this.d = null;
                this.e = 3;
            }
            if (!((Boolean) objB).booleanValue()) {
                cscy cscyVar2 = this.h;
                csch cschVar3 = this.g;
                csdb csdbVar = this.i;
                csda csdaVar = this.f;
                eieu eieuVarG = cscyVar2.g();
                this.a = eieuVarG;
                this.b = cscyVar2;
                this.c = cschVar3;
                this.d = csdaVar;
                this.e = 2;
                objH = cscyVar2.h(cschVar3, csdbVar, this);
                r1 = csdaVar;
                cschVar = cschVar3;
                cscyVar = cscyVar2;
                eieuVar = eieuVarG;
                if (objH != fcylVar) {
                    csdd csddVar2 = (csdd) objH;
                    fczl.a(eieuVar, null);
                    cseu cseuVar2 = (cseu) this.f.a.b();
                    csev csevVar2 = new csev(this.g, csddVar2, this.h.a(), eoeo.REINFORCEMENT, null, false, 48);
                    this.a = null;
                    this.b = null;
                    this.c = null;
                    this.d = null;
                    this.e = 3;
                }
                return fcylVar;
            }
            return fctx.a;
        } catch (Throwable th) {
            try {
                ((csed) ((csda) r1).b.b()).b(cschVar.r.a, th, cscyVar.a(), eoeo.REINFORCEMENT, 0);
                fctx fctxVar = fctx.a;
                fczl.a(eieuVar, null);
                return fctxVar;
            } finally {
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new cscz(this.f, this.g, this.h, this.i, fcxyVar);
    }
}
