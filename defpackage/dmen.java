package defpackage;

import j$.time.Duration;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dmen extends fcyz implements fdat {
    int a;
    final /* synthetic */ ddp b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dmen(ddp ddpVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = ddpVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dmen) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0056, code lost:
    
        if (defpackage.ddp.k(r5, r6, r7, null, r9, 12) == r0) goto L14;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        dmen dmenVar;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i != 0) {
            if (i == 1) {
                dmenVar = this;
            }
            return fctx.a;
        }
        ddp ddpVar = this.b;
        Float f = new Float(1.1f);
        Duration duration = dmcc.a;
        dia diaVarC = dea.c((int) dmcc.a.toMillis(), 0, null, 6);
        this.a = 1;
        dmenVar = this;
        if (ddp.k(ddpVar, f, diaVarC, null, this, 12) != fcylVar) {
        }
        return fcylVar;
        ddp ddpVar2 = dmenVar.b;
        Float f2 = new Float(1.0f);
        Duration duration2 = dmcc.a;
        dia diaVarC2 = dea.c((int) dmcc.b.toMillis(), 0, null, 6);
        dmenVar.a = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new dmen(this.b, fcxyVar);
    }
}
