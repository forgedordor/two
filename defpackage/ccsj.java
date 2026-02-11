package defpackage;

import j$.time.Instant;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class ccsj extends fcyz implements fdat {
    int a;
    final /* synthetic */ ccsm b;
    final /* synthetic */ basd c;
    final /* synthetic */ aubq d;
    final /* synthetic */ String e;
    final /* synthetic */ asrg f;
    final /* synthetic */ Instant g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ccsj(ccsm ccsmVar, basd basdVar, aubq aubqVar, String str, asrg asrgVar, Instant instant, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = ccsmVar;
        this.c = basdVar;
        this.d = aubqVar;
        this.e = str;
        this.f = asrgVar;
        this.g = instant;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((ccsj) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, INVOKE, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0083, code lost:
    
        if (r0 == r6) goto L22;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        chwo chwoVarE;
        Object objA;
        eyga eygaVar;
        cmnp cmnpVar;
        basd basdVar;
        asrg asrgVar;
        auhk auhkVar;
        Instant instant;
        cmst cmstVar;
        aufx aufxVarA;
        aubq aubqVar;
        eieu eieuVarK;
        Object objC;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        try {
            try {
            } catch (ccsn e) {
                return ccsm.e(this.c, auhk.DELIVERY, false, "Failed to send message receipt due to missing signature", e);
            }
        } catch (fbtf e2) {
            chwoVarE = ccsm.e(this.c, auhk.DELIVERY, false, "Failed to send message receipt due to a StatusRuntimeException", e2);
        }
        try {
            if (i == 0) {
                fctl.b(obj);
                ccso ccsoVar = this.b.c;
                basd basdVar2 = this.c;
                aubq aubqVar2 = this.d;
                String str = this.e;
                auhk auhkVar2 = auhk.DELIVERY;
                this.a = 1;
                objA = ccsoVar.a(basdVar2, aubqVar2, str, auhkVar2, this);
                if (objA == fcylVar) {
                }
                return fcylVar;
            }
            if (i != 1) {
                fctl.b(obj);
                objC = obj;
                chwoVarE = (chwo) objC;
                chwoVarE.getClass();
                return chwoVarE;
            }
            fctl.b(obj);
            objA = obj;
            eiju eijuVarI = cmnpVar.i(basdVar, asrgVar, auhkVar, instant, cmstVar, aufxVarA, aubqVar, eygaVar);
            eieuVarK.b(eijuVarI);
            eieuVarK.close();
            eijuVarI.getClass();
            this.a = 2;
            objC = fdxs.c(eijuVarI, this);
        } finally {
        }
        eygaVar = (eyga) objA;
        ccsm ccsmVar = this.b;
        cmnpVar = ccsmVar.a;
        basdVar = this.c;
        asrgVar = this.f;
        auhkVar = auhk.DELIVERY;
        instant = this.g;
        cmstVar = ccsmVar.b;
        aufs aufsVar = (aufs) aufx.a.createBuilder();
        aufsVar.getClass();
        aufy.c(aufw.CONTROL, aufsVar);
        aufy.b(aufu.HIGH, aufsVar);
        aufy.d(aufsVar);
        aufxVarA = aufy.a(aufsVar);
        aubqVar = this.d;
        eieuVarK = eiiy.k("ChatApiSender::sendMessageReceiptForUnsavedMessage");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new ccsj(this.b, this.c, this.d, this.e, this.f, this.g, fcxyVar);
    }
}
