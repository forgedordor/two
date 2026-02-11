package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class icb implements ibx {
    private final float a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public icb(float f) {
        this.a = f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ibx
    public final int a(int i, int i2, kji kjiVar) {
        return Math.round(((i2 - i) / 2.0f) * ((kjiVar == kji.a ? this.a : -this.a) + 1.0f));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof icb) && Float.compare(this.a, ((icb) obj).a) == 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return Float.floatToIntBits(this.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "Horizontal(bias=" + this.a + ')';
    }
}
