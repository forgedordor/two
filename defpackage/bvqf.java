package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bvqf {
    public final boolean a;
    private final String b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bvqf(boolean z, String str) {
        this.a = z;
        this.b = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bvqf)) {
            return false;
        }
        bvqf bvqfVar = (bvqf) obj;
        return this.a == bvqfVar.a && fdbq.f(this.b, bvqfVar.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return ((true != this.a ? 1237 : 1231) * 31) + this.b.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "ThrottleResult(shouldThrottle=" + this.a + ", reason=" + this.b + ")";
    }
}
