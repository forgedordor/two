package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dirl extends fcyz implements fdat {
    int a;
    final /* synthetic */ boolean b;
    final /* synthetic */ qqr c;
    final /* synthetic */ qrs d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dirl(boolean z, qqr qqrVar, qrs qrsVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = z;
        this.c = qqrVar;
        this.d = qrsVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dirl) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0040, code lost:
    
        if (defpackage.qqq.b(r1, r2, 1, 0.0f, null, r6, 0, r10, 1850) == r0) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0042, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0023, code lost:
    
        if (defpackage.qqq.a(r1, r11, r3, r10, 8) == r0) goto L12;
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
            if (this.b) {
                qrs qrsVar = this.d;
                qqr qqrVar = this.c;
                qnm qnmVarA = qrsVar.a();
                float fE = qqrVar.e();
                this.a = 1;
            } else {
                qqr qqrVar2 = this.c;
                qnm qnmVarA2 = this.d.a();
                float fE2 = qqrVar2.e();
                this.a = 2;
            }
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new dirl(this.b, this.c, this.d, fcxyVar);
    }
}
