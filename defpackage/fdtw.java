package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fdtw extends fcyz implements fdau {
    int a;
    /* synthetic */ Object b;
    final /* synthetic */ fdaw c;
    private /* synthetic */ Object d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fdtw(fcxy fcxyVar, fdaw fdawVar) {
        super(3, fcxyVar);
        this.c = fdawVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdau
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2, Object obj3) {
        fdtw fdtwVar = new fdtw((fcxy) obj3, this.c);
        fdtwVar.d = (fdpm) obj;
        fdtwVar.b = (Object[]) obj2;
        return fdtwVar.b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x003d, code lost:
    
        if (r1.fO(r11, r10) == r0) goto L14;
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
        fdtw fdtwVar;
        ?? r1;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            Object obj2 = this.d;
            Object obj3 = this.b;
            fdaw fdawVar = this.c;
            Object[] objArr = (Object[]) obj3;
            Object obj4 = objArr[0];
            Object obj5 = objArr[1];
            Object obj6 = objArr[2];
            Object obj7 = objArr[3];
            this.a = 1;
            fdtwVar = this;
            obj = fdawVar.a(obj4, obj5, obj6, obj7, fdtwVar);
            r1 = obj2;
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            fctl.b(obj);
            return fctx.a;
        }
        Object obj8 = this.d;
        fctl.b(obj);
        fdtwVar = this;
        r1 = obj8;
        fdtwVar.d = null;
        fdtwVar.a = 2;
    }
}
