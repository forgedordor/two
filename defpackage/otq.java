package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class otq extends fcyz implements fdat {
    Object a;
    Object b;
    Object c;
    int d;
    final /* synthetic */ ots e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public otq(ots otsVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.e = otsVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((otq) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v5, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0059, code lost:
    
        if (((defpackage.ots) r1).a(r7, r2, r6) == r0) goto L19;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        feav feavVar;
        Object obj2;
        Object obj3;
        fcyl fcylVar = fcyl.a;
        int i = this.d;
        try {
            if (i == 0) {
                fctl.b(obj);
                ots otsVar = this.e;
                ott ottVar = otsVar.h;
                this.a = ottVar;
                feav feavVar2 = ottVar.a;
                this.b = feavVar2;
                this.c = otsVar;
                this.d = 1;
                if (feavVar2.b(this) != fcylVar) {
                    feavVar = feavVar2;
                    obj3 = otsVar;
                    obj2 = ottVar;
                }
                return fcylVar;
            }
            if (i != 1) {
                fctl.b(obj);
                return fctx.a;
            }
            Object obj4 = this.c;
            Object obj5 = this.b;
            Object obj6 = this.a;
            fctl.b(obj);
            obj3 = obj4;
            feavVar = obj5;
            obj2 = obj6;
            otw otwVar = ((ott) obj2).b;
            fdqz fdqzVar = new fdqz(new otv(otwVar, null), new fdpf(otwVar.g));
            feavVar.d();
            orr orrVar = orr.b;
            this.a = null;
            this.b = null;
            this.c = null;
            this.d = 2;
        } catch (Throwable th) {
            feavVar.d();
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new otq(this.e, fcxyVar);
    }
}
