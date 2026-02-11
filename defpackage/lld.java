package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class lld extends fcyz implements fdat {
    Object a;
    int b;
    /* synthetic */ boolean c;
    final /* synthetic */ llo d;
    final /* synthetic */ int e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lld(llo lloVar, int i, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.d = lloVar;
        this.e = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((lld) c(bool, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:26:0x0005 */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0026, code lost:
    
        if (r6 != r0) goto L14;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v7, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v8, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v11, types: [llo] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        int iIntValue;
        ?? r0;
        Object obj2;
        lmv lmkVar;
        ?? r1;
        int i;
        fcyl fcylVar = fcyl.a;
        int i2 = this.b;
        try {
        } catch (Throwable th) {
            th = th;
            if (i2 != 0) {
                lmg lmgVarC = this.d.c();
                this.a = th;
                this.c = true;
                this.b = 2;
                Object objD = lmgVarC.d();
                if (objD != fcylVar) {
                    r0 = i2 == true ? 1 : 0;
                    obj2 = th;
                    obj = objD;
                }
                return fcylVar;
            }
            iIntValue = this.e;
            i = i2;
        }
        if (i2 == 0) {
            fctl.b(obj);
            ?? r12 = this.c;
            ?? r6 = this.d;
            this.b = 1;
            obj = r6.k(r12, this);
            i2 = r12;
        } else {
            if (i2 != 1) {
                r0 = this.c;
                obj2 = this.a;
                fctl.b(obj);
                int i3 = r0;
                iIntValue = ((Number) obj).intValue();
                th = obj2;
                i = i3;
                lmkVar = new lmk((Throwable) th, iIntValue);
                r1 = i;
                return new fcti(lmkVar, Boolean.valueOf((boolean) r1));
            }
            ?? r13 = this.c;
            fctl.b(obj);
            i2 = r13;
        }
        lmkVar = (lmv) obj;
        r1 = i2;
        return new fcti(lmkVar, Boolean.valueOf((boolean) r1));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        lld lldVar = new lld(this.d, this.e, fcxyVar);
        lldVar.c = ((Boolean) obj).booleanValue();
        return lldVar;
    }
}
