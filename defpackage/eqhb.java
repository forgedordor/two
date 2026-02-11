package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class eqhb extends fcyz implements fdap {
    Object a;
    int b;
    final /* synthetic */ eqhr c;
    final /* synthetic */ String d;
    final /* synthetic */ eqdr e;
    final /* synthetic */ eqgk f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eqhb(eqhr eqhrVar, String str, eqdr eqdrVar, eqgk eqgkVar, fcxy fcxyVar) {
        super(1, fcxyVar);
        this.c = eqhrVar;
        this.d = str;
        this.e = eqdrVar;
        this.f = eqgkVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:15:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0095  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object obj2;
        ezrp ezrpVar;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        if (i == 0) {
            fctl.b(obj);
            eqhr eqhrVar = this.c;
            String str = this.d;
            this.b = 1;
            obj = eqhrVar.l(str, null, this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            if (i != 2) {
                obj2 = this.a;
                fctl.b(obj);
                ezrpVar = ((ezrj) obj).b;
                if (ezrpVar == null) {
                    ezrpVar = ezrp.a;
                }
                ezrpVar.getClass();
                return eqhr.t(ezrpVar, null);
            }
            fctl.b(obj);
            eqhr eqhrVar2 = this.c;
            eqhrVar2.a.a(this.f.b());
            this.a = eqhrVar2;
            this.b = 3;
            obj = eqhrVar2.c.a.a().f((ezrh) obj, new fbrg(), this);
            if (obj != fcylVar) {
                obj2 = eqhrVar2;
                ezrpVar = ((ezrj) obj).b;
                if (ezrpVar == null) {
                }
                ezrpVar.getClass();
                return eqhr.t(ezrpVar, null);
            }
            return fcylVar;
        }
        fctl.b(obj);
        eqdr eqdrVar = this.e;
        ezpp ezppVar = (ezpp) obj;
        this.b = 2;
        ezrg ezrgVar = (ezrg) ezrh.a.createBuilder();
        ezrgVar.getClass();
        ezppVar.getClass();
        ezrgVar.copyOnWrite();
        ezrh ezrhVar = (ezrh) ezrgVar.instance;
        ezrhVar.c = ezppVar;
        ezrhVar.b |= 1;
        ezrgVar.copyOnWrite();
        ezrh ezrhVar2 = (ezrh) ezrgVar.instance;
        ezrhVar2.d = eqdrVar.a;
        ezrhVar2.b |= 2;
        evsn evsnVarBuild = ezrgVar.build();
        evsnVarBuild.getClass();
        obj = (ezrh) evsnVarBuild;
        if (obj != fcylVar) {
            eqhr eqhrVar22 = this.c;
            eqhrVar22.a.a(this.f.b());
            this.a = eqhrVar22;
            this.b = 3;
            obj = eqhrVar22.c.a.a().f((ezrh) obj, new fbrg(), this);
            if (obj != fcylVar) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdap
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return new eqhb(this.c, this.d, this.e, this.f, (fcxy) obj).b(fctx.a);
    }
}
