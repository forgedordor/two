package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class adgz extends fcyz implements fdat {
    int a;
    final /* synthetic */ dorb b;
    final /* synthetic */ adhb c;
    private /* synthetic */ Object d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public adgz(fcxy fcxyVar, dorb dorbVar, adhb adhbVar) {
        super(2, fcxyVar);
        this.b = dorbVar;
        this.c = adhbVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((adgz) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0028, code lost:
    
        if (r4 == r0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002d, code lost:
    
        return (defpackage.adik) r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0038, code lost:
    
        if (r4 != r0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003c, code lost:
    
        return (defpackage.adik) r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x000a, code lost:
    
        if (r1 != 1) goto L15;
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
                this.a = 1;
                obj = adhbVar.a.f(this);
            } else {
                if (iOrdinal != 2) {
                    return null;
                }
                adhb adhbVar2 = this.c;
                this.a = 2;
                obj = adhbVar2.a.b(this);
            }
            return fcylVar;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        adgz adgzVar = new adgz(fcxyVar, this.b, this.c);
        adgzVar.d = obj;
        return adgzVar;
    }
}
