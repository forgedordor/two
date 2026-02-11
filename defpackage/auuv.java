package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class auuv extends fcyz implements fdat {
    Object a;
    Object b;
    int c;
    final /* synthetic */ fdap d;
    final /* synthetic */ fdos e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public auuv(fdos fdosVar, fdap fdapVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.e = fdosVar;
        this.d = fdapVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((auuv) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0044, code lost:
    
        if (((defpackage.fdob) r1).a(r2, r3) == r0) goto L19;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object obj2;
        fcyl fcylVar = fcyl.a;
        int i = this.c;
        if (i == 0) {
            fctl.b(obj);
            obj2 = this.e;
            try {
                fdap fdapVar = this.d;
                this.a = obj2;
                this.b = obj2;
                this.c = 1;
                obj = fdapVar.invoke(this);
            } catch (Throwable th) {
                th = th;
                obj = fctl.a(th);
                fctk fctkVar = new fctk(obj);
                this.a = null;
                this.b = null;
                this.c = 2;
            }
            if (obj != fcylVar) {
                fctk fctkVar2 = new fctk(obj);
                this.a = null;
                this.b = null;
                this.c = 2;
            }
            return fcylVar;
        }
        if (i != 1) {
            fctl.b(obj);
            return fctx.a;
        }
        obj2 = this.b;
        Object obj3 = this.a;
        try {
            fctl.b(obj);
        } catch (Throwable th2) {
            th = th2;
            obj2 = obj3;
            obj = fctl.a(th);
            fctk fctkVar22 = new fctk(obj);
            this.a = null;
            this.b = null;
            this.c = 2;
        }
        fctk fctkVar222 = new fctk(obj);
        this.a = null;
        this.b = null;
        this.c = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new auuv(this.e, this.d, fcxyVar);
    }
}
