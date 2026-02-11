package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dnug {
    public final dnkf a;
    public final dnmj b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dnug(dnkf dnkfVar, dnmj dnmjVar) {
        dnkfVar.getClass();
        dnmjVar.getClass();
        this.a = dnkfVar;
        this.b = dnmjVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dnug)) {
            return false;
        }
        dnug dnugVar = (dnug) obj;
        return fdbq.f(this.a, dnugVar.a) && fdbq.f(this.b, dnugVar.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "EmojiWithEmojiSet(emoji=" + this.a + ", emojiSet=" + this.b + ")";
    }
}
