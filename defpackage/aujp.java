package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class aujp extends aujk {
    public final aubq a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aujp(aubq aubqVar) {
        aubqVar.getClass();
        this.a = aubqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof aujp) && fdbq.f(this.a, ((aujp) obj).a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.a.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "RefreshRegistrationData(selfChatEndpoint=" + this.a + ")";
    }
}
