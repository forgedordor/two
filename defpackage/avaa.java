package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class avaa extends fcyz implements fdau {
    int a;
    /* synthetic */ Object b;
    final /* synthetic */ fdau c;
    private /* synthetic */ Object d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public avaa(fcxy fcxyVar, fdau fdauVar) {
        super(3, fcxyVar);
        this.c = fdauVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdau
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2, Object obj3) {
        avaa avaaVar = new avaa((fcxy) obj3, this.c);
        avaaVar.d = (fdpm) obj;
        avaaVar.b = (Object[]) obj2;
        return avaaVar.b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0035, code lost:
    
        if (r1.fO(r6, r5) == r0) goto L14;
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
            fdau fdauVar = this.c;
            Object[] objArr = (Object[]) obj3;
            Object obj4 = objArr[0];
            Object obj5 = objArr[1];
            this.a = 1;
            obj = fdauVar.a(obj4, obj5, this);
            r1 = obj2;
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            fctl.b(obj);
            return fctx.a;
        }
        Object obj6 = this.d;
        fctl.b(obj);
        r1 = obj6;
        this.d = null;
        this.a = 2;
    }
}
