package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class adgw extends fcyz implements fdat {
    int a;
    final /* synthetic */ dorb b;
    final /* synthetic */ adhb c;
    final /* synthetic */ adik d;
    private /* synthetic */ Object e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public adgw(fcxy fcxyVar, dorb dorbVar, adhb adhbVar, adik adikVar) {
        super(2, fcxyVar);
        this.b = dorbVar;
        this.c = adhbVar;
        this.d = adikVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((adgw) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0027, code lost:
    
        if (r4.a.d(r2, r3) == r0) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0036, code lost:
    
        if (r4.a.e(r1, r3) == r0) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0038, code lost:
    
        return r0;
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
            int iOrdinal = this.b.ordinal();
            if (iOrdinal == 1) {
                adhb adhbVar = this.c;
                adik adikVar = this.d;
                this.a = 1;
            } else if (iOrdinal == 2) {
                adhb adhbVar2 = this.c;
                adik adikVar2 = this.d;
                this.a = 2;
            }
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        adgw adgwVar = new adgw(fcxyVar, this.b, this.c, this.d);
        adgwVar.e = obj;
        return adgwVar;
    }
}
