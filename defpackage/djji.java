package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class djji extends fcyz implements fdau {
    int a;
    final /* synthetic */ fdci b;
    final /* synthetic */ hox c;
    final /* synthetic */ hox d;
    final /* synthetic */ hox e;
    final /* synthetic */ djjn f;
    final /* synthetic */ iqa g;
    private /* synthetic */ Object h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public djji(fdci fdciVar, hox hoxVar, hox hoxVar2, hox hoxVar3, djjn djjnVar, iqa iqaVar, fcxy fcxyVar) {
        super(3, fcxyVar);
        this.b = fdciVar;
        this.c = hoxVar;
        this.d = hoxVar2;
        this.e = hoxVar3;
        this.f = djjnVar;
        this.g = iqaVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdau
    public final /* synthetic */ Object a(Object obj, Object obj2, Object obj3) {
        long j = ((ihs) obj2).a;
        djji djjiVar = new djji(this.b, this.c, this.d, this.e, this.f, this.g, (fcxy) obj3);
        djjiVar.h = (dwn) obj;
        return djjiVar.b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0026, code lost:
    
        if (r4 == r0) goto L23;
     */
    /* JADX WARN: Type inference failed for: r4v1, types: [dwn, java.lang.Object] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i == 0) {
            ?? r4 = this.h;
            this.a = 1;
            if (r4.b(this) != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
        }
        if (!((Boolean) this.c.a()).booleanValue() && !((Boolean) this.d.a()).booleanValue() && ((Boolean) this.e.a()).booleanValue()) {
            this.f.e.invoke();
            this.g.a(0);
        }
        this.e.b(false);
        return fctx.a;
        fdkf fdkfVar = (fdkf) this.b.a;
        if (fdkfVar != null) {
            this.a = 2;
            obj = fdkfVar.c(this);
        }
        if (!((Boolean) this.c.a()).booleanValue()) {
            this.f.e.invoke();
            this.g.a(0);
        }
        this.e.b(false);
        return fctx.a;
    }
}
