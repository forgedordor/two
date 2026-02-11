package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cbhc extends fcyz implements fdat {
    int a;
    final /* synthetic */ fdkf b;
    final /* synthetic */ cbhl c;
    final /* synthetic */ cbdg d;
    Object e;
    private /* synthetic */ Object f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cbhc(fcxy fcxyVar, fdkf fdkfVar, cbhl cbhlVar, cbdg cbdgVar) {
        super(2, fcxyVar);
        this.b = fdkfVar;
        this.c = cbhlVar;
        this.d = cbdgVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cbhc) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v6, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x007c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00d5 A[RETURN] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        cazg cazgVar;
        fdkf fdkfVar;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            fdkf fdkfVarB = this.b;
            if (fdkfVarB == null) {
                cbhl cbhlVar = this.c;
                fcyi fcyiVar = fcyi.a;
                fdkfVarB = fdin.b(cbhlVar.d, eicg.a(fcyiVar), fdjz.a, new cbhh(null));
            }
            fdkf fdkfVar2 = fdkfVarB;
            cbhl cbhlVar2 = this.c;
            cbdg cbdgVar = this.d;
            cazg cazgVarC = cbhlVar2.a.c(cbdgVar.r());
            cazgVarC.getClass();
            caze cazeVar = ((caxl) cazgVarC.a()).b;
            this.f = cazgVarC;
            this.e = fdkfVar2;
            this.a = 1;
            obj = cbhlVar2.h(cazgVarC, cbdgVar, cazeVar, this);
            if (obj != fcylVar) {
                cazgVar = cazgVarC;
                fdkfVar = fdkfVar2;
            }
            return fcylVar;
        }
        if (i != 1) {
            fctl.b(obj);
            return i != 2 ? true : true;
        }
        Object obj2 = this.e;
        cazg cazgVar2 = (cazg) this.f;
        fctl.b(obj);
        cazgVar = cazgVar2;
        fdkfVar = obj2;
        if (((Boolean) obj).booleanValue()) {
            fdjd fdjdVar = new fdjd();
            cbhl cbhlVar3 = this.c;
            fcyi fcyiVar2 = fcyi.a;
            fdkf fdkfVarB2 = fdin.b(cbhlVar3.d, eicg.a(fcyiVar2), fdjz.a, new cbhi(null, cbhlVar3, this.d, cazgVar, fdjdVar));
            feaq feaqVar = new feaq(u());
            feaqVar.a(fdkfVarB2.f(), new cbhd(fdkfVar, null));
            feaqVar.a(fdjdVar.T(), new cbhe(fdkfVar, null));
            feaqVar.a(fdkfVar.f(), new cbhf(null));
            this.f = null;
            this.e = null;
            this.a = 3;
            if (feaq.d(feaqVar, this) == fcylVar) {
            }
        } else {
            this.f = null;
            this.e = null;
            this.a = 2;
            if (fdkfVar.c(this) != fcylVar) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        cbhc cbhcVar = new cbhc(fcxyVar, this.b, this.c, this.d);
        cbhcVar.f = obj;
        return cbhcVar;
    }
}
