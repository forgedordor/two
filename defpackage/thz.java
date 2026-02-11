package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class thz extends fcyz implements fdat {
    int a;
    final /* synthetic */ tib b;
    final /* synthetic */ String c;
    final /* synthetic */ fdat d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public thz(tib tibVar, String str, fdat fdatVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = tibVar;
        this.c = str;
        this.d = fdatVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((thz) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0033, code lost:
    
        if (r1.a(r6, r5) == r0) goto L13;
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
        tib tibVar = this.b;
        String str = this.c;
        this.a = 1;
        obj = fdin.a(eicg.a(tibVar.a), new tia(null, tibVar, str), this);
        if (obj != fcylVar) {
        }
        return fcylVar;
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        fdat fdatVar = this.d;
        this.a = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new thz(this.b, this.c, this.d, fcxyVar);
    }
}
