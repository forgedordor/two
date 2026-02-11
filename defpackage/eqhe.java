package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eqhe extends fcyz implements fdap {
    int a;
    final /* synthetic */ eqhr b;
    final /* synthetic */ String c;
    final /* synthetic */ ezol d;
    final /* synthetic */ eqgu e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eqhe(eqhr eqhrVar, String str, ezol ezolVar, eqgu eqguVar, fcxy fcxyVar) {
        super(1, fcxyVar);
        this.b = eqhrVar;
        this.c = str;
        this.d = ezolVar;
        this.e = eqguVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0079, code lost:
    
        if (r7 == r0) goto L36;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        eqhx eqhxVar;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i == 0) {
            eqhr eqhrVar = this.b;
            String str = this.c;
            this.a = 1;
            obj = eqhrVar.l(str, null, this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i == 1) {
        }
        int i2 = ((ezva) obj).b;
        int i3 = i2 != 0 ? i2 != 1 ? i2 != 2 ? i2 != 3 ? 0 : 5 : 4 : 3 : 2;
        if (i3 == 0) {
            i3 = 1;
        }
        int i4 = i3 - 2;
        if (i4 == 0) {
            eqhxVar = eqhx.a;
        } else if (i4 == 1) {
            eqhxVar = eqhx.b;
        } else if (i4 == 2) {
            eqhxVar = eqhx.c;
        } else {
            if (i4 != 3) {
                throw new IllegalArgumentException("unknown enum value: ".concat(Integer.toString(i4)));
            }
            eqhxVar = eqhx.d;
        }
        eqhxVar.getClass();
        return eqhxVar;
        ezol ezolVar = this.d;
        ezpp ezppVar = (ezpp) obj;
        ezux ezuxVar = (ezux) ezuy.a.createBuilder();
        ezuxVar.getClass();
        ezppVar.getClass();
        ezuxVar.copyOnWrite();
        ezuy ezuyVar = (ezuy) ezuxVar.instance;
        ezuyVar.c = ezppVar;
        ezuyVar.b |= 1;
        ezuxVar.copyOnWrite();
        ezuy ezuyVar2 = (ezuy) ezuxVar.instance;
        ezuyVar2.d = ezolVar;
        ezuyVar2.b |= 2;
        evsn evsnVarBuild = ezuxVar.build();
        evsnVarBuild.getClass();
        eqhr eqhrVar2 = this.b;
        eqhrVar2.a.a(this.e.b());
        this.a = 2;
        cnla cnlaVar = eqhrVar2.c.a;
        obj = ((ezws) cnlaVar.a.a(cnlaVar.c, cnlaVar.d)).b((ezuy) evsnVarBuild, new fbrg(), this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdap
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return new eqhe(this.b, this.c, this.d, this.e, (fcxy) obj).b(fctx.a);
    }
}
