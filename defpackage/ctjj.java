package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class ctjj extends fcyz implements fdat {
    Object a;
    Object b;
    int c;
    final /* synthetic */ ctjm d;
    final /* synthetic */ alqm e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ctjj(ctjm ctjmVar, alqm alqmVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.d = ctjmVar;
        this.e = alqmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((ctjj) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v3, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r2v3, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x003c, code lost:
    
        if (r2.a(r1, (defpackage.aoer) r5, r4) == r0) goto L15;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        ctxf ctxfVar;
        alqm alqmVar;
        fcyl fcylVar = fcyl.a;
        int i = this.c;
        if (i == 0) {
            fctl.b(obj);
            ctjm ctjmVar = this.d;
            alqm alqmVar2 = this.e;
            alqmVar2.getClass();
            ctxf ctxfVar2 = ctjmVar.c;
            this.a = ctxfVar2;
            this.b = alqmVar2;
            this.c = 1;
            obj = ctjmVar.e();
            if (obj != fcylVar) {
                ctxfVar = ctxfVar2;
                alqmVar = alqmVar2;
            }
            return fcylVar;
        }
        if (i != 1) {
            fctl.b(obj);
            return fctx.a;
        }
        Object obj2 = this.b;
        Object obj3 = this.a;
        fctl.b(obj);
        alqmVar = obj2;
        ctxfVar = obj3;
        this.a = null;
        this.b = null;
        this.c = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new ctjj(this.d, this.e, fcxyVar);
    }
}
