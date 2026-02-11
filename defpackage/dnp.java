package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class dnp extends fcyz implements fdat {
    int a;
    final /* synthetic */ dnq b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dnp(dnq dnqVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = dnqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dnp) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002d, code lost:
    
        if (defpackage.hos.b(r4, r3) == r0) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0030, code lost:
    
        r4 = r3.b.o;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0034, code lost:
    
        if (r4 == null) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0036, code lost:
    
        r4.a.update();
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x000a, code lost:
    
        if (r1 != 1) goto L15;
     */
    /* JADX WARN: Path cross not found for [B:15:0x0030, B:10:0x001b], limit reached: 17 */
    /* JADX WARN: Path cross not found for [B:8:0x0013, B:10:0x001b], limit reached: 17 */
    /* JADX WARN: Removed duplicated region for block: B:6:0x000d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:7:0x0011 -> B:10:0x001b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:9:0x0019 -> B:10:0x001b). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i == 0) {
            fdoa fdoaVar = this.b.n;
            if (fdoaVar != null) {
                this.a = 1;
                if (fdoaVar.i(this) != fcylVar) {
                }
                return fcylVar;
            }
        }
        if (this.b.o != null) {
            fdap fdapVar = new fdap() { // from class: dno
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj2) {
                    ((Long) obj2).longValue();
                    return fctx.a;
                }
            };
            this.a = 2;
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new dnp(this.b, fcxyVar);
    }
}
