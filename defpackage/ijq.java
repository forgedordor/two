package defpackage;

/* compiled from: PG */
@fdac
/* loaded from: classes.dex */
public final class ijq {
    public final int a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean a(int i, Object obj) {
        return (obj instanceof ijq) && i == ((ijq) obj).a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean b(int i, int i2) {
        return i == i2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        return a(this.a, obj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        int i = this.a;
        return b(i, 0) ? "Argb8888" : b(i, 1) ? "Alpha8" : b(i, 2) ? "Rgb565" : b(i, 3) ? "F16" : b(i, 4) ? "Gpu" : "Unknown";
    }
}
