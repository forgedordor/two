package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class qqo extends fcyz implements fdat {
    int a;
    final /* synthetic */ boolean b;
    final /* synthetic */ boolean c;
    final /* synthetic */ qqr d;
    final /* synthetic */ qnm e;
    final /* synthetic */ int f;
    final /* synthetic */ float g;
    final /* synthetic */ qrn h;
    final /* synthetic */ hox i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qqo(boolean z, boolean z2, qqr qqrVar, qnm qnmVar, int i, float f, qrn qrnVar, hox hoxVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = z;
        this.c = z2;
        this.d = qqrVar;
        this.e = qnmVar;
        this.f = i;
        this.g = f;
        this.h = qrnVar;
        this.i = hoxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((qqo) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0053, code lost:
    
        if (defpackage.qqq.b(r3, r4, r5, r6, r7, r8, 1, r12, 514) == r0) goto L18;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i != 0) {
            if (i == 1) {
            }
            return fctx.a;
        }
        if (this.b && !((Boolean) this.i.a()).booleanValue() && this.c) {
            qqr qqrVar = this.d;
            this.a = 1;
            if (qrb.b(qqrVar, this) != fcylVar) {
            }
            return fcylVar;
        }
        hox hoxVar = this.i;
        boolean z = this.b;
        hoxVar.b(Boolean.valueOf(z));
        if (z) {
            qqr qqrVar2 = this.d;
            qnm qnmVar = this.e;
            int i2 = this.f;
            float f = this.g;
            qrn qrnVar = this.h;
            float fE = qqrVar2.e();
            this.a = 2;
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new qqo(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, fcxyVar);
    }
}
