package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class eqhq extends fcyz implements fdap {
    int a;
    final /* synthetic */ eqhr b;
    final /* synthetic */ eqdx c;
    final /* synthetic */ String d;
    final /* synthetic */ eqgk e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eqhq(eqhr eqhrVar, eqdx eqdxVar, String str, eqgk eqgkVar, fcxy fcxyVar) {
        super(1, fcxyVar);
        this.b = eqhrVar;
        this.c = eqdxVar;
        this.d = str;
        this.e = eqgkVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0033, code lost:
    
        if (r5 == r0) goto L19;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i == 0) {
            eqhr eqhrVar = this.b;
            eqdx eqdxVar = this.c;
            String str = this.d;
            this.a = 1;
            obj = eqhrVar.n(eqdxVar, str, this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i == 1) {
        }
        ezot ezotVar = ((ezqv) obj).b;
        if (ezotVar == null) {
            ezotVar = ezot.a;
        }
        ezotVar.getClass();
        evvh evvhVar = ezotVar.e;
        if (evvhVar == null) {
            evvhVar = evvh.a;
        }
        String str2 = evvhVar.b;
        str2.getClass();
        return eqdt.a(str2);
        eqhr eqhrVar2 = this.b;
        eqhrVar2.a.a(this.e.b());
        this.a = 2;
        obj = eqhrVar2.c.a((ezqt) obj, this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdap
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return new eqhq(this.b, this.c, this.d, this.e, (fcxy) obj).b(fctx.a);
    }
}
