package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cilh extends cayv {
    private final cilg a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cilh(cilg cilgVar) {
        this.a = cilgVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cazg
    public final eieu b() {
        return eiiy.k("UpdateRcsGroupNameHandler");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cazg
    public final evuo d() {
        return cilj.a.getParserForType();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0032  */
    @Override // defpackage.cayv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected final /* bridge */ /* synthetic */ eiju j(cayy cayyVar, evuh evuhVar) {
        cilj ciljVar = (cilj) evuhVar;
        boolean z = false;
        ejwl.b((ciljVar.h.isEmpty() && ciljVar.c.isEmpty()) ? false : true, "Conversation ID and RCS group ID are empty");
        if ((ciljVar.b & 1) == 0) {
            z = true;
        } else {
            evvp evvpVar = ciljVar.f;
            if (evvpVar == null) {
                evvpVar = evvp.a;
            }
            if (evxc.a(evvpVar) >= 0) {
            }
        }
        ejwl.b(z, "The timestamp provided is negative");
        return this.a.c(ciljVar);
    }
}
