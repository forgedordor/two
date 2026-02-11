package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eqhf extends fcyz implements fdap {
    Object a;
    int b;
    final /* synthetic */ eqhr c;
    final /* synthetic */ String d;
    final /* synthetic */ ezol e;
    final /* synthetic */ eqgu f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eqhf(eqhr eqhrVar, String str, ezol ezolVar, eqgu eqguVar, fcxy fcxyVar) {
        super(1, fcxyVar);
        this.c = eqhrVar;
        this.d = str;
        this.e = ezolVar;
        this.f = eqguVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x003d, code lost:
    
        if (r5 == r0) goto L13;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        fctl.b(obj);
        if (i != 0) {
            if (i == 1) {
            }
            return fcva.X(eqhr.u((ezjv) obj));
        }
        eqhr eqhrVar = this.c;
        String str = this.d;
        this.b = 1;
        obj = eqhrVar.l(str, null, this);
        if (obj != fcylVar) {
        }
        return fcylVar;
        ezjt ezjtVarA = eqgj.a((ezpp) obj, fcva.b(this.e));
        eqhr eqhrVar2 = this.c;
        eqhrVar2.a.a(this.f.b());
        this.a = eqhrVar2;
        this.b = 2;
        obj = eqhrVar2.c.b(ezjtVarA, this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdap
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return new eqhf(this.c, this.d, this.e, this.f, (fcxy) obj).b(fctx.a);
    }
}
