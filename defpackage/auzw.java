package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class auzw extends fcyz implements fdau {
    int a;
    /* synthetic */ Object b;
    final /* synthetic */ fdba c;
    private /* synthetic */ Object d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public auzw(fcxy fcxyVar, fdba fdbaVar) {
        super(3, fcxyVar);
        this.c = fdbaVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdau
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2, Object obj3) {
        auzw auzwVar = new auzw((fcxy) obj3, this.c);
        auzwVar.d = (fdpm) obj;
        auzwVar.b = (Object[]) obj2;
        return auzwVar.b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0071, code lost:
    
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
        ?? r1;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            Object obj2 = this.d;
            Object obj3 = this.b;
            fdba fdbaVar = this.c;
            Object[] objArr = (Object[]) obj3;
            Object obj4 = objArr[0];
            Object obj5 = objArr[1];
            Object obj6 = objArr[2];
            Object obj7 = objArr[3];
            Object obj8 = objArr[4];
            Object obj9 = objArr[5];
            Object obj10 = objArr[6];
            Object obj11 = objArr[7];
            this.a = 1;
            cvwd cvwdVar = new cvwd(((cvwd) fdbaVar).i, this);
            cvwdVar.a = (ajlk) obj4;
            cvwdVar.b = (dihq) obj5;
            cvwdVar.c = (dihq) obj6;
            cvwdVar.d = (dihq) obj7;
            cvwdVar.e = (dihq) obj8;
            cvwdVar.f = (dihq) obj9;
            cvwdVar.g = (dihq) obj10;
            cvwdVar.h = (dihq) obj11;
            obj = cvwdVar.b(fctx.a);
            r1 = obj2;
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            fctl.b(obj);
            return fctx.a;
        }
        Object obj12 = this.d;
        fctl.b(obj);
        r1 = obj12;
        this.d = null;
        this.a = 2;
    }
}
