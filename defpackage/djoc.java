package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class djoc extends fcyz implements fdat {
    int a;
    final /* synthetic */ ddp b;
    final /* synthetic */ evxt c;
    final /* synthetic */ long d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public djoc(ddp ddpVar, evxt evxtVar, long j, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = ddpVar;
        this.c = evxtVar;
        this.d = j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((djoc) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x006c, code lost:
    
        if (defpackage.ddp.k(r1, r2, r3, null, r5, 12) == r0) goto L20;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        djoc djocVar;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i != 0) {
            if (i == 1) {
                djocVar = this;
            }
            return fctx.a;
        }
        ddp ddpVar = this.b;
        evxt evxtVar = this.c;
        evta evtaVar = evxtVar.b;
        evtaVar.getClass();
        Object objN = fcva.N(evtaVar);
        objN.getClass();
        ije ijeVar = new ije(ijg.d(((Number) objN).longValue()));
        evxf evxfVar = evxtVar.c;
        if (evxfVar == null) {
            evxfVar = evxf.a;
        }
        evxfVar.getClass();
        dia diaVarA = djnx.a(evxfVar);
        this.a = 1;
        Object objK = ddp.k(ddpVar, ijeVar, diaVarA, null, this, 12);
        djocVar = this;
        if (objK != fcylVar) {
        }
        return fcylVar;
        ddp ddpVar2 = djocVar.b;
        ije ijeVar2 = new ije(djocVar.d);
        evxf evxfVar2 = djocVar.c.d;
        if (evxfVar2 == null) {
            evxfVar2 = evxf.a;
        }
        evxfVar2.getClass();
        dia diaVarA2 = djnx.a(evxfVar2);
        djocVar.a = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new djoc(this.b, this.c, this.d, fcxyVar);
    }
}
