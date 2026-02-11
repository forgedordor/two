package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class alei extends fcyz implements fdat {
    int a;
    final /* synthetic */ aleq b;
    private /* synthetic */ Object c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public alei(aleq aleqVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = aleqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((alei) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0070, code lost:
    
        if (r11 != r0) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x007c, code lost:
    
        return defpackage.ekfv.a(defpackage.fcva.q((java.lang.Iterable) r11));
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0099, code lost:
    
        if (r11 == r0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00a8, code lost:
    
        return defpackage.ekfv.a(defpackage.fcva.q(defpackage.fcva.b(r11)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x000d, code lost:
    
        if (r1 != 2) goto L20;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fdjx fdjxVar;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            fdjxVar = (fdjx) this.c;
            eiju eijuVarB = this.b.b.b();
            eijuVarB.getClass();
            this.c = fdjxVar;
            this.a = 1;
            obj = fdxs.c(eijuVarB, this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            fctl.b(obj);
        } else {
            fdjxVar = (fdjx) this.c;
            fctl.b(obj);
        }
        if (((ajlk) obj).c() == ajlj.RBM) {
            aleq aleqVar = this.b;
            fcyi fcyiVar = fcyi.a;
            fdjz fdjzVar = fdjz.a;
            fdkf[] fdkfVarArr = {fdin.b(fdjxVar, eicg.a(fcyiVar), fdjzVar, new alef(null, aleqVar)), fdin.b(fdjxVar, eicg.a(fcyiVar), fdjzVar, new aleg(null, aleqVar))};
            this.c = null;
            this.a = 2;
            obj = fdii.b(fdkfVarArr, this);
        } else {
            aleq aleqVar2 = this.b;
            fdkf fdkfVarB = fdin.b(fdjxVar, eicg.a(fcyi.a), fdjz.a, new aleh(null, aleqVar2));
            this.c = null;
            this.a = 3;
            obj = fdkfVarB.c(this);
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        alei aleiVar = new alei(this.b, fcxyVar);
        aleiVar.c = obj;
        return aleiVar;
    }
}
