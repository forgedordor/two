package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class ejnq extends ejnr {
    public final ekgb a;
    public final int b;
    public final int c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ejnq(ekgb ekgbVar, int i, int i2) {
        this.a = ekgbVar;
        this.b = i;
        this.c = i2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ejnr
    public final int a() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ejnr
    public final int b() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ejnr
    public final ekgb c() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ejnr) {
            ejnr ejnrVar = (ejnr) obj;
            if (ekjz.h(this.a, ejnrVar.c()) && this.b == ejnrVar.b() && this.c == ejnrVar.a()) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "ConversationStarterProviderParsedConfig{conversationStarters=" + this.a.toString() + ", maxSuggestionItems=" + this.b + ", maxStickerItems=" + this.c + "}";
    }
}
