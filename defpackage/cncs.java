package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cncs extends cayv {
    public static final eksp a = eksp.c("BugleTachygram");
    private final cnfv b;
    private final fcsu c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cncs(cnfv cnfvVar, fcsu fcsuVar) {
        this.b = cnfvVar;
        this.c = fcsuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cayv, defpackage.cazg
    public final caya a() {
        caxz caxzVarA = cnht.a();
        ((caxk) caxzVarA).b = ((cgbn) this.c.b()).b();
        return caxzVarA.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cazg
    public final eieu b() {
        return eiiy.k("TachygramGetGroupInfoWorkHandler");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cazg
    public final evuo d() {
        return auii.a.getParserForType();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cayv, defpackage.cazg
    public final String f() {
        return "tachygram_group_handler_queue";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cayv
    protected final /* bridge */ /* synthetic */ eiju j(cayy cayyVar, evuh evuhVar) {
        return this.b.c(cayyVar, (auii) evuhVar);
    }
}
