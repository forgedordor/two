package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class cdvp extends cdvs {
    private final int a;
    private final ekgb b;
    private final boolean c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cdvp(int i, ekgb ekgbVar, boolean z) {
        this.a = i;
        this.b = ekgbVar;
        this.c = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cdvs
    public final int a() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cdvs
    public final ekgb b() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cdvs
    public final boolean c() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof cdvs) {
            cdvs cdvsVar = (cdvs) obj;
            if (this.a == cdvsVar.a() && ekjz.h(this.b, cdvsVar.b()) && this.c == cdvsVar.c()) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return ((((this.a ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ (true != this.c ? 1237 : 1231);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "ConversationDeletionResult{numberOfDeletedMessages=" + this.a + ", messageUrisDeleted=" + this.b.toString() + ", isConversationDeleted=" + this.c + "}";
    }
}
