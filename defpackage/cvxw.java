package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cvxw {
    public final String a;
    public final int b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cvxw(int i, String str) {
        this.b = i;
        this.a = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cvxw)) {
            return false;
        }
        cvxw cvxwVar = (cvxw) obj;
        return this.b == cvxwVar.b && fdbq.f(this.a, cvxwVar.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        String str = this.a;
        return (this.b * 31) + (str == null ? 0 : str.hashCode());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        StringBuilder sb = new StringBuilder("E2eeStatusUiData(e2eeStatus=");
        sb.append((Object) (this.b != 1 ? "OFF" : "ON"));
        sb.append(", e2eeMessage=");
        sb.append(this.a);
        sb.append(")");
        return sb.toString();
    }
}
