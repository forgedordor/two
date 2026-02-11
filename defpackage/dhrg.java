package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dhrg extends fcyz implements fdat {
    int a;
    final /* synthetic */ boolean b;
    final /* synthetic */ dhrh c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dhrg(boolean z, dhrh dhrhVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = z;
        this.c = dhrhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dhrg) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0044, code lost:
    
        if (r14.g(r13) != r0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0091, code lost:
    
        if (r14 == r0) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0056 A[PHI: r14
      0x0056: PHI (r14v12 java.lang.Object) = (r14v10 java.lang.Object), (r14v0 java.lang.Object) binds: [B:20:0x0054, B:7:0x0011] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            if (this.b) {
                dhrh dhrhVar = this.c;
                this.a = 1;
                if (dhrhVar.b.a(dhrhVar.a, this) != fcylVar) {
                }
            } else {
                dhrh dhrhVar2 = this.c;
                this.a = 3;
                obj = dhrhVar2.b(this);
                if (obj != fcylVar) {
                }
            }
            return fcylVar;
        }
        if (i == 1) {
            fctl.b(obj);
        } else {
            if (i == 2) {
                fctl.b(obj);
                this.c.f = -1L;
                dhrh dhrhVar22 = this.c;
                this.a = 3;
                obj = dhrhVar22.b(this);
                if (obj != fcylVar) {
                }
                return fcylVar;
            }
            fctl.b(obj);
            if (i != 3) {
                if (i == 4) {
                }
                dhvy dhvyVar = (dhvy) obj;
                if (dhvyVar != null) {
                    return dhvyVar;
                }
                throw new dhvf(15, 5, "No protections in storage after update for client " + this.c.a + ".", null, null, 56);
            }
            dhrh dhrhVar3 = this.c;
            dhvy dhvyVar2 = (dhvy) obj;
            if (dhrhVar3.d.a) {
                fdkf fdkfVarC = fdil.c(dhrhVar3.e, null, new dhrf(dhrhVar3, null), 3);
                if (dhvyVar2 == null) {
                    this.a = 4;
                    if (fdkfVarC.c(this) != fcylVar) {
                    }
                    return fcylVar;
                }
            } else if (dhvyVar2 == null) {
                throw new dhvf(14, 6, "Persephone downloads not enabled.", null, null, 56);
            }
            return dhvyVar2;
            dhrh dhrhVar4 = this.c;
            this.a = 5;
            obj = dhrhVar4.b(this);
        }
        dhrh dhrhVar5 = this.c;
        dhwz dhwzVarA = dhrhVar5.c.a(dhrhVar5.a);
        this.a = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new dhrg(this.b, this.c, fcxyVar);
    }
}
