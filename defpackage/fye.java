package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class fye extends fcyz implements fdap {
    int a;
    final /* synthetic */ fyf b;
    final /* synthetic */ float c;
    final /* synthetic */ boolean d;
    final /* synthetic */ ddz e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fye(fyf fyfVar, float f, boolean z, ddz ddzVar, fcxy fcxyVar) {
        super(1, fcxyVar);
        this.b = fyfVar;
        this.c = f;
        this.d = z;
        this.e = ddzVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x006b, code lost:
    
        if (r9.e(r3, r8) != r0) goto L18;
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
            fyf fyfVar = this.b;
            if (hbk.b(fyfVar.f(), 0)) {
                float fN = (fyf.n(this.c) % 12) * 0.5235988f;
                fyfVar.c = fN;
                fyfVar.a.h((fyf.n(fN) % 12) + (true == hbj.A(fyfVar) ? 12 : 0));
            } else {
                float fO = fyf.o(this.c) * 0.10471976f;
                fyfVar.d = fO;
                fyfVar.a.i(fyf.o(fO));
            }
            if (this.d) {
                float fA = fyfVar.a(fyf.m(this.c));
                ddp ddpVar = fyfVar.e;
                Float f = new Float(fA);
                ddz ddzVar = this.e;
                this.a = 2;
                Object objK = ddp.k(ddpVar, f, ddzVar, null, this, 12);
                if (objK != fcylVar) {
                    return objK;
                }
            } else {
                ddp ddpVar2 = fyfVar.e;
                Float f2 = new Float(fyf.m(this.c));
                this.a = 1;
            }
            return fcylVar;
        }
        if (i != 1) {
            return obj;
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdap
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return new fye(this.b, this.c, this.d, this.e, (fcxy) obj).b(fctx.a);
    }
}
