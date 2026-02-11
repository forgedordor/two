package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class awet extends cayv {
    public final eksp a = eksp.c("BugleBCM");
    private final awen b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public awet(awen awenVar) {
        this.b = awenVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cazg
    public final eieu b() {
        return eiiy.a("ConversationDedupingWorkHandler");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cazg
    public final evuo d() {
        evuo parserForType = awej.a.getParserForType();
        parserForType.getClass();
        return parserForType;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cayv
    public final /* bridge */ /* synthetic */ eiju j(cayy cayyVar, evuh evuhVar) {
        ((awej) evuhVar).getClass();
        fdae fdaeVar = new fdae() { // from class: awes
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                ((eksl) this.a.a.h()).q("ConversationDedupingWorkHandler finished proccessing work item");
                return cbcw.i();
            }
        };
        awer awerVar = (awer) this.b;
        return auvw.c(awerVar.a, fcyi.a, fdjz.a, new aweq(awerVar, fdaeVar, null));
    }
}
