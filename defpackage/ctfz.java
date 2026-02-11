package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class ctfz extends fcyz implements fdat {
    Object a;
    Object b;
    int c;
    final /* synthetic */ ctgb d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ctfz(ctgb ctgbVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.d = ctgbVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((ctfz) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0051, code lost:
    
        if (r6 == r0) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0093  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        eiju eijuVarA;
        boolean zE;
        Object obj2;
        Object objC;
        ctgb ctgbVar;
        Object obj3;
        fcyl fcylVar = fcyl.a;
        int i = this.c;
        if (i == 0) {
            fctl.b(obj);
            efwo efwoVar = abxb.a() ? this.d.f : null;
            ctgb ctgbVar2 = this.d;
            eijuVarA = ((afgn) ctgbVar2.b.b()).a(efwoVar);
            if (!crxi.a()) {
                zE = ((csel) ctgbVar2.c.b()).e();
                obj2 = ctgbVar2;
                ((ctgb) obj2).j = zE;
                ctgb ctgbVar3 = this.d;
                this.a = ctgbVar3;
                this.b = null;
                this.c = 2;
                objC = fdxs.c(eijuVarA, this);
                if (objC != fcylVar) {
                    ctgbVar = ctgbVar3;
                    obj = objC;
                    obj.getClass();
                    ctgbVar.i = ((Boolean) obj).booleanValue();
                    ctgb ctgbVar4 = this.d;
                    ctgbVar4.h = !ctgbVar4.i && ctgbVar4.j;
                    return fctx.a;
                }
                return fcylVar;
            }
            csei cseiVar = (csei) ctgbVar2.d.b();
            this.a = eijuVarA;
            this.b = ctgbVar2;
            this.c = 1;
            obj = cseiVar.b(this);
            obj3 = ctgbVar2;
        } else {
            if (i != 1) {
                ctgbVar = (ctgb) this.a;
                fctl.b(obj);
                obj.getClass();
                ctgbVar.i = ((Boolean) obj).booleanValue();
                ctgb ctgbVar42 = this.d;
                ctgbVar42.h = !ctgbVar42.i && ctgbVar42.j;
                return fctx.a;
            }
            Object obj4 = this.b;
            eijuVarA = (eiju) this.a;
            fctl.b(obj);
            obj3 = obj4;
        }
        zE = ((Boolean) obj).booleanValue();
        obj2 = obj3;
        ((ctgb) obj2).j = zE;
        ctgb ctgbVar32 = this.d;
        this.a = ctgbVar32;
        this.b = null;
        this.c = 2;
        objC = fdxs.c(eijuVarA, this);
        if (objC != fcylVar) {
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new ctfz(this.d, fcxyVar);
    }
}
