package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class batv extends baxj {
    private final bvea a;
    private final ekgp b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public batv(bvea bveaVar, ekgp ekgpVar) {
        this.a = bveaVar;
        this.b = ekgpVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.baxj
    public final bvea a() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.baxj
    public final ekgp b() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof baxj) {
            baxj baxjVar = (baxj) obj;
            if (this.a.equals(baxjVar.a()) && ekmi.m(this.b, baxjVar.b())) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "MessageSendReceiveAttempt{transportProtocol=" + this.a.toString() + ", regionCodes=" + ekmi.g(this.b) + "}";
    }
}
