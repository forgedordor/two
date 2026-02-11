package defpackage;

import j$.util.DesugarCollections;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class eqhk extends fcyz implements fdap {
    int a;
    final /* synthetic */ eqhr b;
    final /* synthetic */ String c;
    final /* synthetic */ eqcz d;
    final /* synthetic */ eqdr e;
    final /* synthetic */ Iterable f;
    final /* synthetic */ eqgk g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eqhk(eqhr eqhrVar, String str, eqcz eqczVar, eqdr eqdrVar, Iterable iterable, eqgk eqgkVar, fcxy fcxyVar) {
        super(1, fcxyVar);
        this.b = eqhrVar;
        this.c = str;
        this.d = eqczVar;
        this.e = eqdrVar;
        this.f = iterable;
        this.g = eqgkVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x00aa, code lost:
    
        if (r8 != r0) goto L18;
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
            eqhr eqhrVar = this.b;
            String str = this.c;
            eqcz eqczVar = this.d;
            this.a = 1;
            obj = eqhrVar.l(str, eqczVar, this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        fctl.b(obj);
        if (i != 1) {
            if (i == 2) {
            }
            return ((ezry) obj).b;
        }
        eqhr eqhrVar2 = this.b;
        eqhrVar2.a.a(this.g.b());
        this.a = 3;
        obj = eqhrVar2.c.a.a().h((ezrw) obj, new fbrg(), this);
        eqdr eqdrVar = this.e;
        Iterable iterable = this.f;
        ezpp ezppVar = (ezpp) obj;
        this.a = 2;
        ezrv ezrvVar = (ezrv) ezrw.a.createBuilder();
        ezrvVar.getClass();
        ezppVar.getClass();
        ezrvVar.copyOnWrite();
        ezrw ezrwVar = (ezrw) ezrvVar.instance;
        ezrwVar.c = ezppVar;
        ezrwVar.b |= 1;
        ezrvVar.copyOnWrite();
        ezrw ezrwVar2 = (ezrw) ezrvVar.instance;
        ezrwVar2.d = eqdrVar.a;
        ezrwVar2.b |= 2;
        DesugarCollections.unmodifiableList(ezrwVar2.e).getClass();
        iterable.getClass();
        ezrvVar.copyOnWrite();
        ezrw ezrwVar3 = (ezrw) ezrvVar.instance;
        evtg evtgVar = ezrwVar3.e;
        if (!evtgVar.c()) {
            ezrwVar3.e = evsn.mutableCopy(evtgVar);
        }
        evpz.addAll(iterable, ezrwVar3.e);
        evsn evsnVarBuild = ezrvVar.build();
        evsnVarBuild.getClass();
        obj = (ezrw) evsnVarBuild;
        if (obj != fcylVar) {
            eqhr eqhrVar22 = this.b;
            eqhrVar22.a.a(this.g.b());
            this.a = 3;
            obj = eqhrVar22.c.a.a().h((ezrw) obj, new fbrg(), this);
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdap
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return new eqhk(this.b, this.c, this.d, this.e, this.f, this.g, (fcxy) obj).b(fctx.a);
    }
}
