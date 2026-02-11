package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dwkb extends dwkf {
    private final dwjq a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dwkb(dwjq dwjqVar) {
        this.a = dwjqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwji
    public final dwjj a() {
        return dwjj.SEND_MESSAGE;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwkf, defpackage.dwji
    public final dwjq d() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj instanceof dwji) {
            dwji dwjiVar = (dwji) obj;
            if (dwjj.SEND_MESSAGE == dwjiVar.a() && this.a.equals(dwjiVar.d())) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.a.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "ActionPayload{sendMessage=" + this.a.toString() + "}";
    }
}
