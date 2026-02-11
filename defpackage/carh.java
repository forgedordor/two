package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class carh {
    public final String a;
    public final int b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public carh(String str, int i) {
        str.getClass();
        this.a = str;
        this.b = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof carh)) {
            return false;
        }
        carh carhVar = (carh) obj;
        return fdbq.f(this.a, carhVar.a) && this.b == carhVar.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (this.a.hashCode() * 31) + this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "StageNameAndDurationData(stageName=" + this.a + ", stageDuration=" + this.b + ")";
    }
}
