package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dirk extends fcyz implements fdat {
    int a;
    final /* synthetic */ qqr b;
    final /* synthetic */ boolean c;
    final /* synthetic */ qrs d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dirk(qqr qqrVar, boolean z, qrs qrsVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = qqrVar;
        this.c = z;
        this.d = qrsVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dirk) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0035, code lost:
    
        if (defpackage.qqq.b(r1, r2, 1, 0.0f, null, r6, 0, r10, 1850) == r0) goto L15;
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
        qqr qqrVar = this.b;
        this.a = 1;
        if (qrb.b(qqrVar, this) != fcylVar) {
        }
        return fcylVar;
        if (!this.c) {
            qqr qqrVar2 = this.b;
            qnm qnmVarA = this.d.a();
            float fE = qqrVar2.e();
            this.a = 2;
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new dirk(this.b, this.c, this.d, fcxyVar);
    }
}
