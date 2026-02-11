package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class cveo {
    public final boolean a;
    public final boolean b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cveo(boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cveo)) {
            return false;
        }
        cveo cveoVar = (cveo) obj;
        return this.a == cveoVar.a && this.b == cveoVar.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (cven.a(this.a) * 31) + cven.a(this.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "AapmSpamState(isAapmEnabled=" + this.a + ", isSpamEnabled=" + this.b + ")";
    }
}
