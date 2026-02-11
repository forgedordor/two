package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class auzg extends fcyz implements fdau {
    int a;
    /* synthetic */ Object b;
    final /* synthetic */ fdax c;
    private /* synthetic */ Object d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public auzg(fcxy fcxyVar, fdax fdaxVar) {
        super(3, fcxyVar);
        this.c = fdaxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdau
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2, Object obj3) {
        auzg auzgVar = new auzg((fcxy) obj3, this.c);
        auzgVar.d = (fdpm) obj;
        auzgVar.b = (Object[]) obj2;
        return auzgVar.b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0040, code lost:
    
        if (r1.fO(r12, r11) == r0) goto L14;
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
        auzg auzgVar;
        ?? r1;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            Object obj2 = this.d;
            Object obj3 = this.b;
            fdax fdaxVar = this.c;
            Object[] objArr = (Object[]) obj3;
            Object obj4 = objArr[0];
            Object obj5 = objArr[1];
            Object obj6 = objArr[2];
            Object obj7 = objArr[3];
            Object obj8 = objArr[4];
            this.a = 1;
            auzgVar = this;
            obj = fdaxVar.a(obj4, obj5, obj6, obj7, obj8, auzgVar);
            r1 = obj2;
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            fctl.b(obj);
            return fctx.a;
        }
        Object obj9 = this.d;
        fctl.b(obj);
        auzgVar = this;
        r1 = obj9;
        auzgVar.d = null;
        auzgVar.a = 2;
    }
}
