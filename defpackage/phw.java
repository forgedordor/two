package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class phw extends fcyz implements fdat {
    Object a;
    int b;
    /* synthetic */ Object c;
    final /* synthetic */ boolean d;
    final /* synthetic */ boolean e;
    final /* synthetic */ pex f;
    final /* synthetic */ fdap g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public phw(boolean z, boolean z2, pex pexVar, fcxy fcxyVar, fdap fdapVar) {
        super(2, fcxyVar);
        this.d = z;
        this.e = z2;
        this.f = pexVar;
        this.g = fdapVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((phw) c((pft) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0073, code lost:
    
        if (r7.a(r6) != r0) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008f A[PHI: r1 r7
      0x008f: PHI (r1v9 pft) = (r1v8 pft), (r1v15 pft) binds: [B:29:0x008d, B:8:0x0016] A[DONT_GENERATE, DONT_INLINE]
      0x008f: PHI (r7v15 java.lang.Object) = (r7v14 java.lang.Object), (r7v0 java.lang.Object) binds: [B:29:0x008d, B:8:0x0016] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b2 A[RETURN] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object obj2;
        pft pftVar;
        pft pftVar2;
        Object obj3;
        Object obj4;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        if (i == 0) {
            fctl.b(obj);
            pft pftVar3 = (pft) this.c;
            if (!this.d) {
                pftVar3.getClass();
                return this.g.invoke(((pgu) pftVar3).d());
            }
            boolean z = this.e;
            obj2 = z ? pfs.a : pfs.b;
            if (z) {
                pftVar = pftVar3;
                phv phvVar = new phv(null, this.g);
                this.c = pftVar;
                this.a = null;
                this.b = 3;
                obj = pftVar.b((pfs) obj2, phvVar, this);
                if (obj != fcylVar) {
                }
                return fcylVar;
            }
            this.c = pftVar3;
            this.a = obj2;
            this.b = 1;
            Object objC = pftVar3.c();
            if (objC != fcylVar) {
                pftVar2 = pftVar3;
                obj = objC;
                obj3 = obj2;
                if (!((Boolean) obj).booleanValue()) {
                }
                obj2 = obj3;
                pftVar = pftVar2;
                phv phvVar2 = new phv(null, this.g);
                this.c = pftVar;
                this.a = null;
                this.b = 3;
                obj = pftVar.b((pfs) obj2, phvVar2, this);
                if (obj != fcylVar) {
                }
            }
            return fcylVar;
        }
        if (i == 1) {
            Object obj5 = this.a;
            pftVar2 = (pft) this.c;
            fctl.b(obj);
            obj3 = obj5;
            if (!((Boolean) obj).booleanValue()) {
                pdz pdzVarB = this.f.b();
                this.c = pftVar2;
                this.a = obj3;
                this.b = 2;
            }
            obj2 = obj3;
            pftVar = pftVar2;
            phv phvVar22 = new phv(null, this.g);
            this.c = pftVar;
            this.a = null;
            this.b = 3;
            obj = pftVar.b((pfs) obj2, phvVar22, this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i == 2) {
            Object obj6 = this.a;
            pft pftVar4 = (pft) this.c;
            fctl.b(obj);
            obj2 = obj6;
            pftVar = pftVar4;
            phv phvVar222 = new phv(null, this.g);
            this.c = pftVar;
            this.a = null;
            this.b = 3;
            obj = pftVar.b((pfs) obj2, phvVar222, this);
            if (obj != fcylVar) {
                if (!this.e) {
                }
            }
            return fcylVar;
        }
        if (i != 3) {
            obj4 = this.c;
            fctl.b(obj);
            if (!((Boolean) obj).booleanValue()) {
                this.f.b().b();
            }
            return obj4;
        }
        pftVar = (pft) this.c;
        fctl.b(obj);
        if (!this.e) {
            return obj;
        }
        this.c = obj;
        this.b = 4;
        Object objC2 = pftVar.c();
        if (objC2 != fcylVar) {
            obj4 = obj;
            obj = objC2;
            if (!((Boolean) obj).booleanValue()) {
            }
            return obj4;
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        phw phwVar = new phw(this.d, this.e, this.f, fcxyVar, this.g);
        phwVar.c = obj;
        return phwVar;
    }
}
