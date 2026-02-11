package defpackage;

import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bzlp extends cayv {
    public final aurx a;
    public final axlf b;
    public final bzll c;
    public final Optional d;
    public final ains e;
    public final cqce f;
    private final fdjx g;
    private final fcyh h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bzlp(fdjx fdjxVar, fcyh fcyhVar, aurx aurxVar, axlf axlfVar, bzll bzllVar, Optional optional, aukz aukzVar, ains ainsVar) {
        fdjxVar.getClass();
        fcyhVar.getClass();
        aurxVar.getClass();
        axlfVar.getClass();
        aukzVar.getClass();
        ainsVar.getClass();
        this.g = fdjxVar;
        this.h = fcyhVar;
        this.a = aurxVar;
        this.b = axlfVar;
        this.c = bzllVar;
        this.d = optional;
        this.e = ainsVar;
        this.f = cqce.g("BugleCmsBatchBackup", "DropUnscheduledItemToDlqWorkHandler");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cayv, defpackage.cazg
    public final caya a() {
        caxz caxzVarL = caya.l();
        caxzVarL.b(caze.WORKMANAGER_ONLY);
        caxzVarL.f(pza.a);
        Object objE = bzlq.a.e();
        objE.getClass();
        caxzVarL.c(((Number) objE).intValue());
        return caxzVarL.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cazg
    public final eieu b() {
        return eiiy.a("DropUnscheduledItemToDlqWorkHandler");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cazg
    public final evuo d() {
        evuo parserForType = bzzx.a.getParserForType();
        parserForType.getClass();
        return parserForType;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cayv
    public final /* bridge */ /* synthetic */ eiju j(cayy cayyVar, evuh evuhVar) {
        bzzx bzzxVar = (bzzx) evuhVar;
        bzzxVar.getClass();
        return auvw.c(this.g, fcyi.a, fdjz.a, new bzlo(this, cayyVar, bzzxVar, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(fcxy fcxyVar) {
        bzln bzlnVar;
        if (fcxyVar instanceof bzln) {
            bzlnVar = (bzln) fcxyVar;
            int i = bzlnVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bzlnVar.c = i - Integer.MIN_VALUE;
            } else {
                bzlnVar = new bzln(this, fcxyVar);
            }
        }
        Object objA = bzlnVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = bzlnVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            fcyh fcyhVarA = eicg.a(this.h);
            bzlm bzlmVar = new bzlm(null, this);
            bzlnVar.c = 1;
            objA = fdin.a(fcyhVarA, bzlmVar, bzlnVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        objA.getClass();
        return objA;
    }
}
