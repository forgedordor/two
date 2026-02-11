package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fdsm extends fcyz implements fdau {
    int a;
    /* synthetic */ Object b;
    final /* synthetic */ fdat c;
    private /* synthetic */ Object d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fdsm(fdat fdatVar, fcxy fcxyVar) {
        super(3, fcxyVar);
        this.c = fdatVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdau
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2, Object obj3) {
        fdsm fdsmVar = new fdsm(this.c, (fcxy) obj3);
        fdsmVar.d = (fdpm) obj;
        fdsmVar.b = obj2;
        return fdsmVar.b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x002e, code lost:
    
        if (r1.fO(r5, r4) == r0) goto L14;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [fdpm] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        ?? r1;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            Object obj2 = this.d;
            Object obj3 = this.b;
            fdat fdatVar = this.c;
            this.a = 1;
            obj = fdatVar.a(obj3, this);
            r1 = obj2;
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            fctl.b(obj);
            return fctx.a;
        }
        Object obj4 = this.d;
        fctl.b(obj);
        r1 = obj4;
        this.d = null;
        this.a = 2;
    }
}
