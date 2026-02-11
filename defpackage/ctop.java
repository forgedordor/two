package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class ctop extends fcyz implements fdat {
    int a;
    final /* synthetic */ ctor b;
    private /* synthetic */ Object c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ctop(ctor ctorVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = ctorVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((ctop) c((fdpm) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0040, code lost:
    
        if (r1.fO(r6, r5) == r0) goto L14;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fdpm fdpmVar;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            fdpmVar = (fdpm) this.c;
            ctor ctorVar = this.b;
            this.c = fdpmVar;
            this.a = 1;
            ctom ctomVar = ctorVar.a;
            obj = fdin.a(eicg.a(ctomVar.a), new ctol(null, ctomVar), this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            fctl.b(obj);
            return fctx.a;
        }
        fdpmVar = (fdpm) this.c;
        fctl.b(obj);
        this.c = null;
        this.a = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        ctop ctopVar = new ctop(this.b, fcxyVar);
        ctopVar.c = obj;
        return ctopVar;
    }
}
