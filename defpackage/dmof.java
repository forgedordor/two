package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dmof extends fcyz implements fdat {
    int a;
    final /* synthetic */ int b;
    final /* synthetic */ dmoo c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dmof(int i, dmoo dmooVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = i;
        this.c = dmooVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dmof) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x002b, code lost:
    
        if (r4.c.r(r1, r3) == r0) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x002d, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001b, code lost:
    
        if (r4.c.e(r1, r3) == r0) goto L12;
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
            if (this.b == 1) {
                dmoo dmooVar = this.c;
                dmbu dmbuVar = dmbu.b;
                this.a = 1;
            } else {
                dmoo dmooVar2 = this.c;
                dmbu dmbuVar2 = dmbu.b;
                this.a = 2;
            }
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new dmof(this.b, this.c, fcxyVar);
    }
}
