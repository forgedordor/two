package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class bvno extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ egbv c;
    final /* synthetic */ bvmw d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bvno(egbv egbvVar, bvmw bvmwVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = egbvVar;
        this.d = bvmwVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((bvno) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0050, code lost:
    
        if (r6.k(8, (java.lang.String) r1, false, r5) == r0) goto L18;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object obj2;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        if (i == 0) {
            fctl.b(obj);
            egbs egbsVar = ((egdc) this.c).b;
            String str = egbsVar.g;
            str.getClass();
            bvmw bvmwVar = this.d;
            String str2 = egbsVar.k;
            str2.getClass();
            this.a = str;
            this.b = 1;
            obj = bvmwVar.w(str2, str, this);
            obj2 = str;
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            fctl.b(obj);
            return true;
        }
        Object obj3 = this.a;
        fctl.b(obj);
        obj2 = obj3;
        if (((Boolean) obj).booleanValue()) {
            return false;
        }
        bvmw bvmwVar2 = this.d;
        this.a = null;
        this.b = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new bvno(this.c, this.d, fcxyVar);
    }
}
