package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class osv extends fcyz implements fdau {
    int a;
    /* synthetic */ Object b;
    final /* synthetic */ ots c;
    final /* synthetic */ orr d;
    Object e;
    int f;
    private /* synthetic */ Object g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public osv(fcxy fcxyVar, ots otsVar, orr orrVar) {
        super(3, fcxyVar);
        this.c = otsVar;
        this.d = orrVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdau
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2, Object obj3) {
        osv osvVar = new osv((fcxy) obj3, this.c, this.d);
        osvVar.g = (fdpm) obj;
        osvVar.b = obj2;
        return osvVar.b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0091, code lost:
    
        if (defpackage.fdpy.c(r5, r1, r8) == r0) goto L28;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v1, types: [fdpm] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        int iIntValue;
        ott ottVar;
        ?? r5;
        feav feavVar;
        fdpl otaVar;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        try {
            if (i == 0) {
                fctl.b(obj);
                Object obj2 = this.g;
                iIntValue = ((Number) this.b).intValue();
                ots otsVar = this.c;
                this.g = obj2;
                ottVar = otsVar.h;
                this.b = ottVar;
                feav feavVar2 = ottVar.a;
                this.e = feavVar2;
                this.f = iIntValue;
                this.a = 1;
                Object objB = feavVar2.b(this);
                feavVar = feavVar2;
                r5 = obj2;
                if (objB != fcylVar) {
                }
                return fcylVar;
            }
            if (i != 1) {
                fctl.b(obj);
                return fctx.a;
            }
            iIntValue = this.f;
            ?? r3 = this.e;
            ottVar = (ott) this.b;
            Object obj3 = this.g;
            fctl.b(obj);
            feavVar = r3;
            r5 = obj3;
            orz orzVar = ottVar.b.j;
            orr orrVar = this.d;
            if (fdbq.f(orzVar.a(orrVar), oro.a)) {
                otaVar = new fdpt(new oqg[0]);
            } else {
                if (!(orzVar.a(orrVar) instanceof orm)) {
                    orzVar.d(orrVar, oro.b);
                }
                feavVar.d();
                otaVar = new ota(new fdrk(this.c.e.b(orrVar), iIntValue == 0 ? 0 : 1), iIntValue);
            }
            this.g = null;
            this.b = null;
            this.e = null;
            this.a = 2;
        } finally {
            feavVar.d();
        }
    }
}
