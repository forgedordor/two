package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
final class cgyk extends fcyz implements fdat {
    int a;
    final /* synthetic */ cgzi b;
    final /* synthetic */ chbd c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cgyk(cgzi cgziVar, chbd chbdVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = cgziVar;
        this.c = chbdVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cgyk) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0026, code lost:
    
        if (r4.l(r3) == r0) goto L13;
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
        cgzi cgziVar = this.b;
        chbd chbdVar = this.c;
        this.a = 1;
        if (cgziVar.f.f(chbdVar.a, this) != fcylVar) {
        }
        return fcylVar;
        cgzi cgziVar2 = this.b;
        this.a = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new cgyk(this.b, this.c, fcxyVar);
    }
}
