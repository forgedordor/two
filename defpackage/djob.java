package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class djob extends fcyz implements fdat {
    int a;
    final /* synthetic */ ddp b;
    final /* synthetic */ evxt c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public djob(ddp ddpVar, evxt evxtVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = ddpVar;
        this.c = evxtVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((djob) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0055, code lost:
    
        if (defpackage.ddp.k(r1, r2, r3, null, r5, 12) == r0) goto L20;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        djob djobVar;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i != 0) {
            if (i == 1) {
                djobVar = this;
            }
            return fctx.a;
        }
        ddp ddpVar = this.b;
        Float f = new Float(1.0f);
        evxf evxfVar = this.c.c;
        if (evxfVar == null) {
            evxfVar = evxf.a;
        }
        evxfVar.getClass();
        dia diaVarB = djnx.b(evxfVar);
        this.a = 1;
        Object objK = ddp.k(ddpVar, f, diaVarB, null, this, 12);
        djobVar = this;
        if (objK != fcylVar) {
        }
        return fcylVar;
        ddp ddpVar2 = djobVar.b;
        Float f2 = new Float(0.0f);
        evxf evxfVar2 = djobVar.c.d;
        if (evxfVar2 == null) {
            evxfVar2 = evxf.a;
        }
        evxfVar2.getClass();
        dia diaVarB2 = djnx.b(evxfVar2);
        djobVar.a = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new djob(this.b, this.c, fcxyVar);
    }
}
