package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ejce {
    public final String a;
    public final epiv b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ejce(String str, epiv epivVar) {
        epivVar.getClass();
        this.a = str;
        this.b = epivVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ejce)) {
            return false;
        }
        ejce ejceVar = (ejce) obj;
        return fdbq.f(this.a, ejceVar.a) && this.b == ejceVar.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "MagicRewriteResponse(message=" + this.a + ", style=" + this.b + ")";
    }
}
