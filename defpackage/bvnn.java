package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class bvnn extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ bvmw c;
    final /* synthetic */ int d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bvnn(bvmw bvmwVar, int i, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = bvmwVar;
        this.d = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((bvnn) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x006e, code lost:
    
        if (r7.k(r3, (java.lang.String) r1, true, r6) == r0) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005f  */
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
            bvmw bvmwVar = this.c;
            bvpo bvpoVar = bvpp.a;
            bvnm bvnmVar = new bvnm(bvmwVar, null);
            this.b = 1;
            obj = bvpoVar.a(bvmwVar.a, 2, bvnmVar, this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i == 1) {
            fctl.b(obj);
        } else {
            if (i != 2) {
                fctl.b(obj);
                return true;
            }
            Object obj3 = this.a;
            fctl.b(obj);
            obj2 = obj3;
            if (!((Boolean) obj).booleanValue()) {
                return false;
            }
            bvmw bvmwVar2 = this.c;
            int i2 = this.d;
            this.a = null;
            this.b = 3;
        }
        egbe egbeVar = (egbe) obj;
        String str = egbeVar.b().g;
        str.getClass();
        bvmw bvmwVar3 = this.c;
        String str2 = egbeVar.b().k;
        str2.getClass();
        this.a = str;
        this.b = 2;
        obj = bvmwVar3.w(str2, str, this);
        obj2 = str;
        if (obj != fcylVar) {
            if (!((Boolean) obj).booleanValue()) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new bvnn(this.c, this.d, fcxyVar);
    }
}
