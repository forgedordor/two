package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class atye extends cayv {
    private static final cqce a = cqce.g("BugleDataModel", "RevokeChatMessageResponseHandler");
    private final cden b;
    private final axyh c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public atye(axyh axyhVar, cden cdenVar) {
        this.c = axyhVar;
        this.b = cdenVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cazg
    public final eieu b() {
        return eiiy.k("RevokeChatMessageResponseHandler");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cazg
    public final evuo d() {
        return augq.a.getParserForType();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cayv, defpackage.cazg
    public final String f() {
        return "incoming_chat_api_queue";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cayv
    protected final /* bridge */ /* synthetic */ eiju j(cayy cayyVar, evuh evuhVar) {
        try {
            basd basdVarA = basd.a(((augs) evsn.parseFrom(augs.a, ((augq) evuhVar).d, evrr.a())).c);
            if (!basdVarA.f().isEmpty()) {
                return this.c.b(basdVarA).p().h(new ejvr() { // from class: atyd
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejvr
                    public final Object apply(Object obj) {
                        return cbcw.i();
                    }
                }, eoqg.a);
            }
            a.r("RevokeChatMessageResponse.opaque_data contained empty messageId");
            return eijx.e(cbcw.k());
        } catch (evtj e) {
            a.s("Unable to decode RevokeChatMessageResponse.opaque_data", e);
            return this.b.b(e).h(new ejvr() { // from class: atyc
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ejvr
                public final Object apply(Object obj) {
                    return cbcw.k();
                }
            }, eoqg.a);
        }
    }
}
