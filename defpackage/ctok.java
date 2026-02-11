package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class ctok {
    public final boolean a;
    public final String b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ctok(boolean z, String str) {
        this.a = z;
        this.b = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ctok)) {
            return false;
        }
        ctok ctokVar = (ctok) obj;
        return this.a == ctokVar.a && fdbq.f(this.b, ctokVar.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return ((true != this.a ? 1237 : 1231) * 31) + this.b.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "ChatBotInfo(isAvailable=" + this.a + ", uri=" + this.b + ")";
    }
}
