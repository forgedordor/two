package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dhqf extends fcyz implements fdat {
    int a;
    final /* synthetic */ dhqg b;
    final /* synthetic */ dhnv c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dhqf(dhqg dhqgVar, dhnv dhnvVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = dhqgVar;
        this.c = dhnvVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dhqf) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0031, code lost:
    
        if (r5.a.a(r1, r4) == r0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0041, code lost:
    
        if (r5.a.e(r1, r4) == r0) goto L19;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i != 0) {
            fctl.b(obj);
            if (i == 1) {
            }
            return fctx.a;
        }
        fctl.b(obj);
        dhqg dhqgVar = this.b;
        dhnv dhnvVar = this.c;
        this.a = 1;
        obj = dhqgVar.a(dhnvVar, this);
        if (obj != fcylVar) {
        }
        return fcylVar;
        if (((Boolean) obj).booleanValue()) {
            dhqg dhqgVar2 = this.b;
            dhnv dhnvVar2 = this.c;
            this.a = 2;
        } else {
            dhqg dhqgVar3 = this.b;
            dhnv dhnvVar3 = this.c;
            this.a = 3;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new dhqf(this.b, this.c, fcxyVar);
    }
}
