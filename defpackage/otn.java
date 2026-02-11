package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class otn extends fcyz implements fdat {
    Object a;
    Object b;
    int c;
    final /* synthetic */ ots d;
    private /* synthetic */ Object e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public otn(ots otsVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.d = otsVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((otn) c((fdpm) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v4, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r2v5, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0054, code lost:
    
        if (r1.fO(r2, r4) == r0) goto L19;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        ott ottVar;
        feav feavVar;
        fdpm fdpmVar;
        fcyl fcylVar = fcyl.a;
        int i = this.c;
        try {
            if (i == 0) {
                fctl.b(obj);
                fdpm fdpmVar2 = (fdpm) this.e;
                ottVar = this.d.h;
                this.e = ottVar;
                feav feavVar2 = ottVar.a;
                this.a = feavVar2;
                this.b = fdpmVar2;
                this.c = 1;
                if (feavVar2.b(this) != fcylVar) {
                    feavVar = feavVar2;
                    fdpmVar = fdpmVar2;
                }
                return fcylVar;
            }
            if (i != 1) {
                fctl.b(obj);
                return fctx.a;
            }
            Object obj2 = this.b;
            Object obj3 = this.a;
            ottVar = (ott) this.e;
            fctl.b(obj);
            fdpmVar = obj2;
            feavVar = obj3;
            orq orqVarB = ottVar.b.j.b();
            feavVar.d();
            ose oseVar = new ose(orqVarB);
            this.e = null;
            this.a = null;
            this.b = null;
            this.c = 2;
        } catch (Throwable th) {
            feavVar.d();
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        otn otnVar = new otn(this.d, fcxyVar);
        otnVar.e = obj;
        return otnVar;
    }
}
