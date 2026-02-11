package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class cryv {
    public final String a;
    public final String b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cryv(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cryv)) {
            return false;
        }
        cryv cryvVar = (cryv) obj;
        return fdbq.f(this.a, cryvVar.a) && fdbq.f(this.b, cryvVar.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "UserIds(userId=" + this.a + ", urlUserId=" + this.b + ")";
    }
}
