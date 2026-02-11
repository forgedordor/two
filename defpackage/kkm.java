package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class kkm extends fcyz implements fdat {
    int a;
    final /* synthetic */ boolean b;
    final /* synthetic */ kkt c;
    final /* synthetic */ long d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kkm(boolean z, kkt kktVar, long j, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = z;
        this.c = kktVar;
        this.d = j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((kkm) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0023, code lost:
    
        if (r10 != r0) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x003a, code lost:
    
        if (r10 == r0) goto L14;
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
                kkt kktVar = this.c;
                long j = this.d;
                this.a = 2;
                obj = kktVar.b.d(j, 0L, this);
            } else {
                kkt kktVar2 = this.c;
                long j2 = this.d;
                this.a = 1;
                obj = kktVar2.b.d(0L, j2, this);
            }
            return fcylVar;
        }
        if (i == 1) {
            long j3 = ((kjo) obj).a;
        }
        long j4 = ((kjo) obj).a;
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new kkm(this.b, this.c, this.d, fcxyVar);
    }
}
