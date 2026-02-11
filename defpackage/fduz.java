package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fduz extends fcyz implements fdau {
    int a;
    /* synthetic */ int b;
    final /* synthetic */ fdvb c;
    private /* synthetic */ Object d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fduz(fdvb fdvbVar, fcxy fcxyVar) {
        super(3, fcxyVar);
        this.c = fdvbVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdau
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj2).intValue();
        fduz fduzVar = new fduz(this.c, (fcxy) obj3);
        fduzVar.d = (fdpm) obj;
        fduzVar.b = iIntValue;
        return fduzVar.b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v5, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r1v6, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r1v7, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003a, code lost:
    
        if (r1.fO(r7, r6) == r0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0070, code lost:
    
        if (r1.fO(r7, r6) != r0) goto L27;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0055 A[PHI: r1
      0x0055: PHI (r1v3 fdpm) = (r1v10 fdpm), (r1v11 fdpm) binds: [B:21:0x0053, B:10:0x0019] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0064 A[PHI: r1
      0x0064: PHI (r1v4 fdpm) = (r1v8 fdpm), (r1v9 fdpm) binds: [B:23:0x0062, B:9:0x0013] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r1v1, types: [fdpm, java.lang.Object] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fdpm fdpmVar;
        Object objFO;
        fdpm fdpmVar2;
        fdpm fdpmVar3;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            ?? r1 = this.d;
            if (this.b > 0) {
                fdup fdupVar = fdup.a;
                this.a = 1;
            } else {
                fdvb fdvbVar = this.c;
                this.a = 2;
                fdpmVar = r1;
                if (fdkj.c(fdvbVar.a, this) != fcylVar) {
                    fdup fdupVar2 = fdup.b;
                    this.d = fdpmVar;
                    this.a = 3;
                    objFO = fdpmVar.fO(fdupVar2, this);
                    fdpmVar2 = fdpmVar;
                    if (objFO != fcylVar) {
                    }
                }
            }
            return fcylVar;
        }
        if (i != 1) {
            if (i == 2) {
                Object obj2 = this.d;
                fctl.b(obj);
                fdpmVar = obj2;
                fdup fdupVar22 = fdup.b;
                this.d = fdpmVar;
                this.a = 3;
                objFO = fdpmVar.fO(fdupVar22, this);
                fdpmVar2 = fdpmVar;
                if (objFO != fcylVar) {
                    this.d = fdpmVar2;
                    this.a = 4;
                    fdpmVar3 = fdpmVar2;
                    if (fdkj.c(Long.MAX_VALUE, this) != fcylVar) {
                    }
                }
                return fcylVar;
            }
            if (i == 3) {
                Object obj3 = this.d;
                fctl.b(obj);
                fdpmVar2 = obj3;
                this.d = fdpmVar2;
                this.a = 4;
                fdpmVar3 = fdpmVar2;
                if (fdkj.c(Long.MAX_VALUE, this) != fcylVar) {
                    fdup fdupVar3 = fdup.c;
                    this.d = null;
                    this.a = 5;
                }
                return fcylVar;
            }
            if (i == 4) {
                Object obj4 = this.d;
                fctl.b(obj);
                fdpmVar3 = obj4;
                fdup fdupVar32 = fdup.c;
                this.d = null;
                this.a = 5;
            }
        }
        fctl.b(obj);
        return fctx.a;
    }
}
