package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class camp extends fcyz implements fdat {
    int a;
    final /* synthetic */ cams b;
    final /* synthetic */ evvp c;
    final /* synthetic */ caly d;
    private /* synthetic */ Object e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public camp(fcxy fcxyVar, cams camsVar, evvp evvpVar, caly calyVar) {
        super(2, fcxyVar);
        this.b = camsVar;
        this.c = evvpVar;
        this.d = calyVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((camp) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0035  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i != 0) {
            return obj;
        }
        if (this.b.h()) {
            evvp evvpVar = this.c;
            if (evvpVar.equals(evxc.c)) {
                eiju eijuVarP = this.d.fs().p();
                this.a = 2;
                Object objC = fdxs.c(eijuVarP, this);
                if (objC != fcylVar) {
                    return objC;
                }
            } else {
                eiju eijuVarAf = this.d.fs().af(evvpVar);
                this.a = 1;
                Object objC2 = fdxs.c(eijuVarAf, this);
                if (objC2 != fcylVar) {
                    return objC2;
                }
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        camp campVar = new camp(fcxyVar, this.b, this.c, this.d);
        campVar.e = obj;
        return campVar;
    }
}
