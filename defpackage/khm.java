package defpackage;

/* compiled from: PG */
@fdac
/* loaded from: classes.dex */
public final class khm {
    public final int a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String a(int i) {
        return b(i, 1) ? "Ltr" : b(i, 2) ? "Rtl" : b(i, 3) ? "Content" : b(i, 4) ? "ContentOrLtr" : b(i, 5) ? "ContentOrRtl" : b(i, Integer.MIN_VALUE) ? "Unspecified" : "Invalid";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean b(int i, int i2) {
        return i == i2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        return (obj instanceof khm) && this.a == ((khm) obj).a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return a(this.a);
    }
}
