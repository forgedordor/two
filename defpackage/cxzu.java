package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class cxzu extends fcyz implements fdap {
    int a;
    final /* synthetic */ cxze b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cxzu(cxze cxzeVar, fcxy fcxyVar) {
        super(1, fcxyVar);
        this.b = cxzeVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x003c, code lost:
    
        if (r4 == r0) goto L16;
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
            cxze cxzeVar = this.b;
            this.a = 1;
            obj = cxzeVar.e.c(this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i == 1) {
        }
        evvp evvpVar = ((eqiz) obj).h;
        if (evvpVar == null) {
            evvpVar = evvp.a;
        }
        evvpVar.getClass();
        return evxd.d(evvpVar);
        evrv evrvVar = (evrv) evrw.a.createBuilder();
        evrvVar.a("create_time");
        eiju eijuVarK = ((cpmc) obj).k((evrw) evrvVar.build());
        eijuVarK.getClass();
        this.a = 2;
        obj = fdxs.c(eijuVarK, this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdap
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return new cxzu(this.b, (fcxy) obj).b(fctx.a);
    }
}
