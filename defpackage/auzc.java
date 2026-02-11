package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class auzc extends fcyz implements fdau {
    int a;
    /* synthetic */ Object b;
    final /* synthetic */ fday c;
    private /* synthetic */ Object d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public auzc(fcxy fcxyVar, fday fdayVar) {
        super(3, fcxyVar);
        this.c = fdayVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdau
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2, Object obj3) {
        auzc auzcVar = new auzc((fcxy) obj3, this.c);
        auzcVar.d = (fdpm) obj;
        auzcVar.b = (Object[]) obj2;
        return auzcVar.b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0043, code lost:
    
        if (r1.fO(r13, r12) == r0) goto L14;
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
        auzc auzcVar;
        ?? r1;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            Object obj2 = this.d;
            Object obj3 = this.b;
            fday fdayVar = this.c;
            Object[] objArr = (Object[]) obj3;
            Object obj4 = objArr[0];
            Object obj5 = objArr[1];
            Object obj6 = objArr[2];
            Object obj7 = objArr[3];
            Object obj8 = objArr[4];
            Object obj9 = objArr[5];
            this.a = 1;
            auzcVar = this;
            obj = fdayVar.h(obj4, obj5, obj6, obj7, obj8, obj9, auzcVar);
            r1 = obj2;
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            fctl.b(obj);
            return fctx.a;
        }
        Object obj10 = this.d;
        fctl.b(obj);
        auzcVar = this;
        r1 = obj10;
        auzcVar.d = null;
        auzcVar.a = 2;
    }
}
