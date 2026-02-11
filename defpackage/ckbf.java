package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
final class ckbf extends fcyz implements fdat {
    int a;
    final /* synthetic */ ckbk b;
    final /* synthetic */ dggn c;
    final /* synthetic */ ckcc d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ckbf(ckbk ckbkVar, dggn dggnVar, ckcc ckccVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = ckbkVar;
        this.c = dggnVar;
        this.d = ckccVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((ckbf) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x002a, code lost:
    
        if (r5.q(r4) == r0) goto L15;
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
            this.b.l();
            return null;
        }
        ckbk ckbkVar = this.b;
        dggn dggnVar = this.c;
        ckcc ckccVar = this.d;
        this.a = 1;
        if (ckbkVar.z(dggnVar, ckccVar, this) != fcylVar) {
        }
        return fcylVar;
        if (this.d == ckcc.PER_SIM_TOGGLE_STATE_DISABLED) {
            ckbk ckbkVar2 = this.b;
            this.a = 2;
        }
        this.b.l();
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new ckbf(this.b, this.c, this.d, fcxyVar);
    }
}
