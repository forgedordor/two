package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class auyy extends fcyz implements fdau {
    int a;
    /* synthetic */ Object b;
    final /* synthetic */ fdaf c;
    private /* synthetic */ Object d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public auyy(fcxy fcxyVar, fdaf fdafVar) {
        super(3, fcxyVar);
        this.c = fdafVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdau
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2, Object obj3) {
        auyy auyyVar = new auyy((fcxy) obj3, this.c);
        auyyVar.d = (fdpm) obj;
        auyyVar.b = (Object[]) obj2;
        return auyyVar.b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0079, code lost:
    
        if (r1.fO(r15, r14) == r0) goto L14;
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
            fdaf fdafVar = this.c;
            Object[] objArr = (Object[]) obj3;
            Object obj4 = objArr[0];
            Object obj5 = objArr[1];
            Object obj6 = objArr[2];
            Object obj7 = objArr[3];
            Object obj8 = objArr[4];
            Object obj9 = objArr[5];
            Object obj10 = objArr[6];
            Object obj11 = objArr[7];
            Object obj12 = objArr[8];
            this.a = 1;
            cwho cwhoVar = new cwho(((cwho) fdafVar).j, this);
            cwhoVar.a = (cwjp) obj4;
            cwhoVar.b = (cvzs) obj5;
            cwhoVar.c = (cwjf) obj6;
            cwhoVar.d = (cvxk) obj7;
            cwhoVar.e = (cvvy) obj8;
            cwhoVar.f = (cvwp) obj9;
            cwhoVar.g = (cvwx) obj10;
            cwhoVar.h = (cwfq) obj11;
            cwhoVar.i = (cwem) obj12;
            obj = cwhoVar.b(fctx.a);
            r1 = obj2;
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            fctl.b(obj);
            return fctx.a;
        }
        Object obj13 = this.d;
        fctl.b(obj);
        r1 = obj13;
        this.d = null;
        this.a = 2;
    }
}
