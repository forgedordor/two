package defpackage;

import j$.util.DesugarCollections;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class eqgy extends fcyz implements fdap {
    Object a;
    int b;
    final /* synthetic */ eqhr c;
    final /* synthetic */ String d;
    final /* synthetic */ eqdi e;
    final /* synthetic */ eqgo f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eqgy(eqhr eqhrVar, String str, eqdi eqdiVar, eqgo eqgoVar, fcxy fcxyVar) {
        super(1, fcxyVar);
        this.c = eqhrVar;
        this.d = str;
        this.e = eqdiVar;
        this.f = eqgoVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x013e, code lost:
    
        if (r7 != r0) goto L24;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        if (i == 0) {
            fctl.b(obj);
            eqhr eqhrVar = this.c;
            String str = this.d;
            eqdi eqdiVar = this.e;
            this.b = 1;
            obj = eqhrVar.l(str, eqdiVar.d, this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        fctl.b(obj);
        if (i != 1) {
            if (i == 2) {
            }
            ezrb ezrbVar = (ezrb) obj;
            ezrp ezrpVar = ezrbVar.c;
            if (ezrpVar == null) {
                ezrpVar = ezrp.a;
            }
            ezrpVar.getClass();
            ezot ezotVar = ezrbVar.b;
            if (ezotVar == null) {
                ezotVar = ezot.a;
            }
            ezotVar.getClass();
            evvh evvhVarA = eyyk.a(ezotVar);
            return eqhr.t(ezrpVar, evvhVarA != null ? evvhVarA.b : null);
        }
        eqhr eqhrVar2 = this.c;
        eqhrVar2.a.a(this.f.b());
        this.a = eqhrVar2;
        this.b = 3;
        obj = eqhrVar2.c.a.a().d((ezqz) obj, new fbrg(), this);
        eqdi eqdiVar2 = this.e;
        ezpp ezppVar = (ezpp) obj;
        this.b = 2;
        ezqy ezqyVar = (ezqy) ezqz.a.createBuilder();
        ezqyVar.getClass();
        ezppVar.getClass();
        ezqyVar.copyOnWrite();
        ezqz ezqzVar = (ezqz) ezqyVar.instance;
        ezqzVar.c = ezppVar;
        ezqzVar.b |= 1;
        ezqyVar.copyOnWrite();
        ezqz ezqzVar2 = (ezqz) ezqyVar.instance;
        ezqzVar2.d = eqdiVar2.a.a;
        ezqzVar2.b = 2 | ezqzVar2.b;
        eqgq eqgqVar = new eqgq();
        eqed eqedVar = eqdiVar2.b;
        Object objFM = eqgqVar.fM(eqedVar.b);
        objFM.getClass();
        ezqyVar.copyOnWrite();
        ((ezqz) ezqyVar.instance).g = ((felk) objFM).a();
        DesugarCollections.unmodifiableList(((ezqz) ezqyVar.instance).f).getClass();
        ezqyVar.copyOnWrite();
        ezqz ezqzVar3 = (ezqz) ezqyVar.instance;
        evtg evtgVar = ezqzVar3.f;
        if (!evtgVar.c()) {
            ezqzVar3.f = evsn.mutableCopy(evtgVar);
        }
        evpz.addAll(eqdiVar2.c, ezqzVar3.f);
        ezox ezoxVar = (ezox) ezoz.a.createBuilder();
        ezoxVar.getClass();
        ezoxVar.copyOnWrite();
        ((ezoz) ezoxVar.instance).b = eqedVar.a;
        eqdp eqdpVar = eqedVar.d;
        if (!fdbq.f(eqdpVar, eqdp.a)) {
            ezoxVar.copyOnWrite();
            ((ezoz) ezoxVar.instance).c = eqdpVar.b;
        }
        DesugarCollections.unmodifiableMap(DesugarCollections.unmodifiableMap(((ezoz) ezoxVar.instance).g)).getClass();
        ezoxVar.copyOnWrite();
        ezoz ezozVar = (ezoz) ezoxVar.instance;
        evub evubVar = ezozVar.g;
        if (!evubVar.b) {
            ezozVar.g = evubVar.a();
        }
        ezozVar.g.putAll(eqedVar.c);
        evsn evsnVarBuild = ezoxVar.build();
        evsnVarBuild.getClass();
        ezqyVar.copyOnWrite();
        ezqz ezqzVar4 = (ezqz) ezqyVar.instance;
        ezqzVar4.e = (ezoz) evsnVarBuild;
        ezqzVar4.b |= 4;
        evsn evsnVarBuild2 = ezqyVar.build();
        evsnVarBuild2.getClass();
        obj = (ezqz) evsnVarBuild2;
        if (obj != fcylVar) {
            eqhr eqhrVar22 = this.c;
            eqhrVar22.a.a(this.f.b());
            this.a = eqhrVar22;
            this.b = 3;
            obj = eqhrVar22.c.a.a().d((ezqz) obj, new fbrg(), this);
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdap
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return new eqgy(this.c, this.d, this.e, this.f, (fcxy) obj).b(fctx.a);
    }
}
