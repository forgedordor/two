package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class auzk extends fcyz implements fdau {
    int a;
    /* synthetic */ Object b;
    final /* synthetic */ fdaz c;
    private /* synthetic */ Object d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public auzk(fcxy fcxyVar, fdaz fdazVar) {
        super(3, fcxyVar);
        this.c = fdazVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdau
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2, Object obj3) {
        auzk auzkVar = new auzk((fcxy) obj3, this.c);
        auzkVar.d = (fdpm) obj;
        auzkVar.b = (Object[]) obj2;
        return auzkVar.b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0046, code lost:
    
        if (r1.fO(r14, r13) == r0) goto L14;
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
        auzk auzkVar;
        ?? r1;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            Object obj2 = this.d;
            Object obj3 = this.b;
            fdaz fdazVar = this.c;
            Object[] objArr = (Object[]) obj3;
            Object obj4 = objArr[0];
            Object obj5 = objArr[1];
            Object obj6 = objArr[2];
            Object obj7 = objArr[3];
            Object obj8 = objArr[4];
            Object obj9 = objArr[5];
            Object obj10 = objArr[6];
            this.a = 1;
            auzkVar = this;
            obj = fdazVar.j(obj4, obj5, obj6, obj7, obj8, obj9, obj10, auzkVar);
            r1 = obj2;
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            fctl.b(obj);
            return fctx.a;
        }
        Object obj11 = this.d;
        fctl.b(obj);
        auzkVar = this;
        r1 = obj11;
        auzkVar.d = null;
        auzkVar.a = 2;
    }
}
