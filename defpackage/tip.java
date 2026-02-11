package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class tip {
    public final fdvc a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public tip(fdvc fdvcVar) {
        fdvcVar.getClass();
        this.a = fdvcVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof tip) && fdbq.f(this.a, ((tip) obj).a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.a.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "BlockedParticipantsScreenUiData(blockedParticipantListFlow=" + this.a + ")";
    }
}
