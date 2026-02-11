package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class bmgf extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ dqwl c;
    private /* synthetic */ Object d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bmgf(dqwl dqwlVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = dqwlVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((bmgf) c((fdos) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:11:0x0023 */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0056, code lost:
    
        if (defpackage.fdor.b(r3, r5, r6) != r0) goto L20;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0076  */
    /* JADX WARN: Type inference failed for: r1v1, types: [bmge, dqpi, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v0, types: [dqwl, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v2, types: [fdob, fdos, java.lang.Object] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        ?? bmgeVar;
        fdos fdosVar;
        Throwable th;
        fdae fdaeVar;
        bmge bmgeVar2;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        if (i == 0) {
            fctl.b(obj);
            ?? r7 = (fdos) this.d;
            bmgeVar = new bmge(r7);
            ?? r5 = this.c;
            r5.M(bmgeVar);
            try {
                this.d = r7;
                this.a = bmgeVar;
                this.b = 1;
                if (r7.a(r5, this) != fcylVar) {
                    fdosVar = r7;
                    bmgeVar2 = bmgeVar;
                    final dqwl dqwlVar = this.c;
                    final bmge bmgeVar3 = bmgeVar2;
                    fdae fdaeVar2 = new fdae() { // from class: bmgd
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdae
                        public final Object invoke() {
                            dqwlVar.Q(bmgeVar3);
                            return fctx.a;
                        }
                    };
                    this.d = null;
                    this.a = null;
                    this.b = 2;
                }
            } catch (Throwable th2) {
                fdosVar = r7;
                th = th2;
                final dqwl dqwlVar2 = this.c;
                final bmge bmgeVar4 = (bmge) bmgeVar;
                fdaeVar = new fdae() { // from class: bmgd
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        dqwlVar2.Q(bmgeVar4);
                        return fctx.a;
                    }
                };
                this.d = th;
                this.a = null;
                this.b = 3;
                if (fdor.b(fdosVar, fdaeVar, this) != fcylVar) {
                }
                return fcylVar;
            }
            return fcylVar;
        }
        if (i != 1) {
            if (i == 2) {
                fctl.b(obj);
                return fctx.a;
            }
            Throwable th3 = (Throwable) this.d;
            fctl.b(obj);
            throw th3;
        }
        bmgeVar = this.a;
        fdosVar = (fdos) this.d;
        try {
            fctl.b(obj);
            bmgeVar2 = bmgeVar;
            final dqwl dqwlVar3 = this.c;
            final bmge bmgeVar32 = bmgeVar2;
            fdae fdaeVar22 = new fdae() { // from class: bmgd
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdae
                public final Object invoke() {
                    dqwlVar3.Q(bmgeVar32);
                    return fctx.a;
                }
            };
            this.d = null;
            this.a = null;
            this.b = 2;
        } catch (Throwable th4) {
            th = th4;
            final dqwl dqwlVar22 = this.c;
            final bmge bmgeVar42 = (bmge) bmgeVar;
            fdaeVar = new fdae() { // from class: bmgd
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdae
                public final Object invoke() {
                    dqwlVar22.Q(bmgeVar42);
                    return fctx.a;
                }
            };
            this.d = th;
            this.a = null;
            this.b = 3;
            if (fdor.b(fdosVar, fdaeVar, this) != fcylVar) {
                throw th;
            }
            return fcylVar;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        bmgf bmgfVar = new bmgf(this.c, fcxyVar);
        bmgfVar.d = obj;
        return bmgfVar;
    }
}
