package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fcnf extends fcyz implements fdat {
    Object a;
    Object b;
    int c;
    final /* synthetic */ fbnc d;
    final /* synthetic */ fbnd e;
    final /* synthetic */ fbrk f;
    final /* synthetic */ fbrg g;
    final /* synthetic */ fdpm h;
    final /* synthetic */ fcna i;
    private /* synthetic */ Object j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fcnf(fbnc fbncVar, fbnd fbndVar, fbrk fbrkVar, fbrg fbrgVar, fdpm fdpmVar, fcna fcnaVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.d = fbncVar;
        this.e = fbndVar;
        this.f = fbrkVar;
        this.g = fbrgVar;
        this.h = fdpmVar;
        this.i = fcnaVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((fcnf) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:13:0x002f */
    /* JADX DEBUG: Multi-variable search result rejected for r1v12, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r1v13, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r5v12, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r5v13, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00bf, code lost:
    
        if (r7.fO(r13, r12) != r0) goto L24;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00a5 A[Catch: Exception -> 0x002f, PHI: r1 r5 r6 r13
      0x00a5: PHI (r1v9 fdoc) = (r1v18 fdoc), (r1v19 fdoc) binds: [B:19:0x00a3, B:11:0x002b] A[DONT_GENERATE, DONT_INLINE]
      0x00a5: PHI (r5v9 fdlr) = (r5v17 fdlr), (r5v18 fdlr) binds: [B:19:0x00a3, B:11:0x002b] A[DONT_GENERATE, DONT_INLINE]
      0x00a5: PHI (r6v4 fbnh) = (r6v5 fbnh), (r6v8 fbnh) binds: [B:19:0x00a3, B:11:0x002b] A[DONT_GENERATE, DONT_INLINE]
      0x00a5: PHI (r13v7 java.lang.Object) = (r13v15 java.lang.Object), (r13v0 java.lang.Object) binds: [B:19:0x00a3, B:11:0x002b] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x002f, blocks: (B:7:0x0015, B:24:0x00c1, B:18:0x0097, B:20:0x00a5, B:22:0x00ad, B:11:0x002b), top: B:38:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00ad A[Catch: Exception -> 0x002f, TryCatch #0 {Exception -> 0x002f, blocks: (B:7:0x0015, B:24:0x00c1, B:18:0x0097, B:20:0x00a5, B:22:0x00ad, B:11:0x002b), top: B:38:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00c5  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x00bf -> B:24:0x00c1). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Exception {
        final fbnh fbnhVarA;
        fdlr fdlrVar;
        fdlr fdlrVar2;
        fdoc fdocVar;
        fdoc fdocVarR;
        fcyl fcylVar = fcyl.a;
        int i = this.c;
        try {
        } catch (Exception e) {
            e = e;
        }
        if (i == 0) {
            fctl.b(obj);
            fdjx fdjxVar = (fdjx) this.j;
            fbnc fbncVar = this.d;
            Integer num = (Integer) fbncVar.h(fcno.a);
            fbnd fbndVar = this.e;
            fbrk fbrkVar = this.f;
            fbnhVarA = fbndVar.a(fbrkVar, fbncVar);
            fdoa fdoaVarA = fdod.a(num.intValue() + 1, 0, 6);
            fcnq fcnqVar = new fcnq(new fdae() { // from class: fcnb
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdae
                public final Object invoke() {
                    return Boolean.valueOf(fbnhVarA.k());
                }
            });
            fcnc fcncVar = new fcnc(fdoaVarA, fcnqVar);
            fbrg fbrgVar = this.g;
            fbrg fbrgVar2 = new fbrg();
            fbrgVar2.g(fbrgVar);
            fbnhVarA.a(fcncVar, fbrgVar2);
            fdlr fdlrVarD = fdil.d(fdjxVar, new fdjw("SendMessage worker for ".concat(fbrkVar.b)), null, new fcne(this.i, fbnhVarA, fcnqVar, null), 2);
            try {
                fbnhVarA.e(num.intValue() + 1);
                fdlrVar = fdlrVarD;
                fdocVarR = fdoaVarA.r();
                this.j = fbnhVarA;
                this.a = fdlrVar;
                this.b = fdocVarR;
                this.c = 1;
                obj = fdocVarR.a(this);
                fdocVar = fdocVarR;
                fdlrVar2 = fdlrVar;
                if (obj != fcylVar) {
                }
            } catch (Exception e2) {
                fdlrVar = fdlrVarD;
                e = e2;
                fdmk fdmkVar = fdmk.a;
                fcnd fcndVar = new fcnd(fdlrVar, e, fbnhVarA, null);
                this.j = e;
                this.a = null;
                this.b = null;
                this.c = 3;
                if (fdin.a(fdmkVar, fcndVar, this) != fcylVar) {
                    throw e;
                }
                return fcylVar;
            }
            return fcylVar;
        }
        if (i != 1) {
            if (i != 2) {
                Exception exc = (Exception) this.j;
                fctl.b(obj);
                throw exc;
            }
            Object obj2 = this.b;
            Object obj3 = this.a;
            fbnhVarA = (fbnh) this.j;
            fctl.b(obj);
            fdoc fdocVar2 = obj2;
            fdlr fdlrVar3 = obj3;
            fbnhVarA.e(1);
            fdocVarR = fdocVar2;
            fdlrVar = fdlrVar3;
            this.j = fbnhVarA;
            this.a = fdlrVar;
            this.b = fdocVarR;
            this.c = 1;
            obj = fdocVarR.a(this);
            fdocVar = fdocVarR;
            fdlrVar2 = fdlrVar;
            if (obj != fcylVar) {
                if (((Boolean) obj).booleanValue()) {
                    if (!fdlrVar2.y()) {
                        fdlw.e(fdlrVar2, "Collection of responses completed before collection of requests", null);
                    }
                    return fctx.a;
                }
                Object objB = fdocVar.b();
                fdpm fdpmVar = this.h;
                this.j = fbnhVarA;
                this.a = fdlrVar2;
                this.b = fdocVar;
                this.c = 2;
                fdocVar2 = fdocVar;
                fdlrVar3 = fdlrVar2;
            }
            return fcylVar;
        }
        Object obj4 = this.b;
        Object obj5 = this.a;
        fbnhVarA = (fbnh) this.j;
        fctl.b(obj);
        fdocVar = obj4;
        fdlrVar2 = obj5;
        if (((Boolean) obj).booleanValue()) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        fcnf fcnfVar = new fcnf(this.d, this.e, this.f, this.g, this.h, this.i, fcxyVar);
        fcnfVar.j = obj;
        return fcnfVar;
    }
}
