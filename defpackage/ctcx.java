package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class ctcx extends fcyz implements fdat {
    int a;
    final /* synthetic */ ctdg b;
    final /* synthetic */ egbv c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ctcx(ctdg ctdgVar, egbv egbvVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = ctdgVar;
        this.c = egbvVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((ctcx) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0037, code lost:
    
        if (r3.m(r5) == r0) goto L17;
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
        ctdg ctdgVar = this.b;
        this.a = 1;
        obj = ctdgVar.a.c(this);
        if (obj != fcylVar) {
        }
        return fcylVar;
        egbv egbvVar = this.c;
        ctdg ctdgVar2 = this.b;
        ctcl ctclVar = (ctcl) obj;
        if ((1 & ctclVar.b) != 0 && ctclVar.c == ((egdc) egbvVar).a.a()) {
            this.a = 2;
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new ctcx(this.b, this.c, fcxyVar);
    }
}
