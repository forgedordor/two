package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cfdx implements cfrj {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/net/handler/GetRcsAccountInfoRpcHandler");
    private final cfre b;
    private String c = "";
    private long d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cfdx(cfre cfreVar) {
        this.b = cfreVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cfrj
    public final long a() {
        return this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cfrj
    public final cfrh b() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cfrj
    public final String f() {
        return "GetAccountInfoRcsHandler";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cfrj
    public final String g() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cfrj
    public final /* synthetic */ void h(Throwable th) {
        cfri.c(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cfrj
    public final /* synthetic */ void i() {
        cfri.a(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cfrj
    public final /* synthetic */ void j() {
        cfri.b(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: c(Lezpp;)Lcom/google/common/util/concurrent/ListenableFuture; */
    @Override // defpackage.cfrj
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public final eiju c(ezpp ezppVar) {
        ezppVar.getClass();
        String str = ezppVar.c;
        str.getClass();
        this.c = str;
        ezip ezipVar = (ezip) eziq.a.createBuilder();
        ezipVar.getClass();
        ezipVar.copyOnWrite();
        eziq eziqVar = (eziq) ezipVar.instance;
        eziqVar.c = ezppVar;
        eziqVar.b |= 1;
        evsn evsnVarBuild = ezipVar.build();
        evsnVarBuild.getClass();
        eiju eijuVarE = eijx.e((eziq) evsnVarBuild);
        eijuVarE.getClass();
        return eijuVarE;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: d(Lcezv;Levuh;)Lcom/google/common/util/concurrent/ListenableFuture; */
    @Override // defpackage.cfrj
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public final eiju d(cezv cezvVar, eziq eziqVar) {
        cezvVar.getClass();
        eziqVar.getClass();
        ezok ezokVar = (ezok) ezol.a.createBuilder();
        ezokVar.getClass();
        String str = this.b.b;
        str.getClass();
        eymt.c(str, ezokVar);
        eiju eijuVarA = cezvVar.d(eymt.a(ezokVar)).a(eziqVar);
        eijuVarA.getClass();
        return eijuVarA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: e(Levuh;)Lcom/google/common/util/concurrent/ListenableFuture; */
    @Override // defpackage.cfrj
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public final eiju e(ezis ezisVar) {
        ezisVar.getClass();
        ezpr ezprVar = ezisVar.b;
        if (ezprVar == null) {
            ezprVar = ezpr.a;
        }
        this.d = ezprVar.b;
        ekrw ekrwVarE = a.e();
        ekrwVarE.X(eksq.a, "BugleNetwork");
        ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/shared/net/handler/GetRcsAccountInfoRpcHandler", "handleResponse", 51, "GetRcsAccountInfoRpcHandler.kt")).t("GetAccountInfoResponse is %s", ezisVar);
        eiju eijuVarE = eijx.e(ezisVar);
        eijuVarE.getClass();
        return eijuVarE;
    }

    @Override // defpackage.cfxa
    public final void k() {
    }

    @Override // defpackage.cfxa
    public final /* synthetic */ void l() {
    }
}
