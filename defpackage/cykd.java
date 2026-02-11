package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class cykd extends fcyz implements fdat {
    int a;
    final /* synthetic */ cykk b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cykd(cykk cykkVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = cykkVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cykd) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x004c, code lost:
    
        if (r5 != r0) goto L15;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            defn defnVarA = this.b.e.a(cykk.b);
            this.a = 1;
            obj = cykk.c(defnVarA, this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        fctl.b(obj);
        if (i != 1) {
            if (i == 2) {
            }
            final cykk cykkVar = this.b;
            cqdq.e(new Runnable() { // from class: cykc
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.lang.Runnable
                public final void run() {
                    cykkVar.k.a("WearOS DataClient cleared", true);
                }
            });
            return fctx.a;
        }
        defn defnVarF = this.b.e.f(cykk.d);
        this.a = 3;
        obj = cykk.c(defnVarF, this);
        defn defnVarA2 = this.b.e.a(cykk.c);
        this.a = 2;
        obj = cykk.c(defnVarA2, this);
        if (obj != fcylVar) {
            defn defnVarF2 = this.b.e.f(cykk.d);
            this.a = 3;
            obj = cykk.c(defnVarF2, this);
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new cykd(this.b, fcxyVar);
    }
}
