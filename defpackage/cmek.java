package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cmek {
    private static final cqce b = cqce.g("Bugle", "MessageSendingMetadata");
    public final cmfo a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cmek(cmfo cmfoVar) {
        this.a = cmfoVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final cmei a() {
        try {
            return (cmei) this.a.l();
        } catch (evtj e) {
            cqbd cqbdVarB = b.b();
            cqbdVarB.I("Couldn't load MessageSendingMetadata from store");
            cqbdVarB.s(e);
            return cmei.a;
        }
    }
}
