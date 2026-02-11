package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cqlu {
    private final String a;
    private final boolean b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cqlu(String str, boolean z) {
        this.a = str;
        this.b = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cqlu)) {
            return false;
        }
        cqlu cqluVar = (cqlu) obj;
        return fdbq.f(this.a, cqluVar.a) && this.b == cqluVar.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        String str = this.a;
        return ((str == null ? 0 : str.hashCode()) * 31) + (true != this.b ? 1237 : 1231);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "EmojiStatusCacheKey(messageText=" + this.a + ", stopAtFirstNonEmoji=" + this.b + ")";
    }
}
