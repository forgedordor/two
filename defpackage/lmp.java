package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class lmp extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ lmq c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lmp(lmq lmqVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = lmqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((lmp) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v4, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x003f, code lost:
    
        if (r1.a(r5, r4) == r0) goto L18;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0035 A[PHI: r1 r5
      0x0035: PHI (r1v1 fdat) = (r1v5 fdat), (r1v6 fdat) binds: [B:10:0x0033, B:6:0x000d] A[DONT_GENERATE, DONT_INLINE]
      0x0035: PHI (r5v5 java.lang.Object) = (r5v9 java.lang.Object), (r5v0 java.lang.Object) binds: [B:10:0x0033, B:6:0x000d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x003f -> B:13:0x0041). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fdat fdatVar;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        if (i == 0) {
            fctl.b(obj);
            if (this.c.d.a() <= 0) {
                throw new IllegalStateException("Check failed.");
            }
            lmq lmqVar = this.c;
            fdjy.f(lmqVar.a);
            fdat fdatVar2 = lmqVar.b;
            this.a = fdatVar2;
            this.b = 1;
            obj = lmqVar.c.i(this);
            fdatVar = fdatVar2;
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            fctl.b(obj);
            if (this.c.d.a.decrementAndGet() == 0) {
                return fctx.a;
            }
            lmq lmqVar2 = this.c;
            fdjy.f(lmqVar2.a);
            fdat fdatVar22 = lmqVar2.b;
            this.a = fdatVar22;
            this.b = 1;
            obj = lmqVar2.c.i(this);
            fdatVar = fdatVar22;
            if (obj != fcylVar) {
                this.a = null;
                this.b = 2;
            }
            return fcylVar;
        }
        Object obj2 = this.a;
        fctl.b(obj);
        fdatVar = obj2;
        this.a = null;
        this.b = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new lmp(this.c, fcxyVar);
    }
}
