package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dkuq {
    public final int a;
    public final int b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dkuq(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dkuq)) {
            return false;
        }
        dkuq dkuqVar = (dkuq) obj;
        return this.a == dkuqVar.a && this.b == dkuqVar.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (this.a * 31) + this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "SizeConfigurations(cardWidthDp=" + this.a + ", cardMaxHeightDp=" + this.b + ")";
    }
}
