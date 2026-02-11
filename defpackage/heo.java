package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class heo {
    public final int a;
    public final int b;
    public final float c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public heo(int i, int i2, float f) {
        this.a = i;
        this.b = i2;
        this.c = f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof heo)) {
            return false;
        }
        heo heoVar = (heo) obj;
        return this.a == heoVar.a && this.b == heoVar.b && Float.compare(this.c, heoVar.c) == 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (((this.a * 31) + this.b) * 31) + Float.floatToIntBits(this.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "ShiftPointRange(fromStepIndex=" + this.a + ", toStepIndex=" + this.b + ", steppedInterpolation=" + this.c + ')';
    }
}
