package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dpvk {
    public final long a;
    public final int b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dpvk(long j, int i) {
        this.a = j;
        this.b = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dpvk)) {
            return false;
        }
        dpvk dpvkVar = (dpvk) obj;
        return this.a == dpvkVar.a && this.b == dpvkVar.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        long j = this.a;
        return (((int) (j ^ (j >>> 32))) * 31) + this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "ScrollEvent(time=" + this.a + ", delta=" + this.b + ")";
    }
}
