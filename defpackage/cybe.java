package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class cybe extends fcyz implements fdap {
    Object a;
    int b;
    final /* synthetic */ cybf c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cybe(cybf cybfVar, fcxy fcxyVar) {
        super(1, fcxyVar);
        this.c = cybfVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005b A[RETURN] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object obj2;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        if (i == 0) {
            fctl.b(obj);
            cybf cybfVar = this.c;
            this.b = 1;
            obj = cybfVar.e.c(this);
            if (obj != fcylVar) {
            }
        }
        if (i != 1) {
            if (i != 2) {
                fctl.b(obj);
                return obj;
            }
            obj2 = this.a;
            fctl.b(obj);
            obj.getClass();
            this.a = null;
            this.b = 3;
            cyaq cyaqVar = (cyaq) obj2;
            Object objA = fdin.a(eicg.a(cyaqVar.b), new cyap(null, cyaqVar, (efwo) obj), this);
            return objA != fcylVar ? fcylVar : objA;
        }
        fctl.b(obj);
        cybf cybfVar2 = this.c;
        cyaq cyaqVar2 = (cyaq) obj;
        this.a = cyaqVar2;
        this.b = 2;
        Object objC = cybfVar2.d.c(this);
        if (objC != fcylVar) {
            obj2 = cyaqVar2;
            obj = objC;
            obj.getClass();
            this.a = null;
            this.b = 3;
            cyaq cyaqVar3 = (cyaq) obj2;
            Object objA2 = fdin.a(eicg.a(cyaqVar3.b), new cyap(null, cyaqVar3, (efwo) obj), this);
            if (objA2 != fcylVar) {
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdap
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return new cybe(this.c, (fcxy) obj).b(fctx.a);
    }
}
