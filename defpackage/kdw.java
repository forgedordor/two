package defpackage;

/* compiled from: PG */
@fdac
/* loaded from: classes.dex */
public final class kdw {
    public final int a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String a(int i) {
        return b(i, -1) ? "Unspecified" : b(i, 0) ? "None" : b(i, 1) ? "Default" : b(i, 2) ? "Go" : b(i, 3) ? "Search" : b(i, 4) ? "Send" : b(i, 5) ? "Previous" : b(i, 6) ? "Next" : b(i, 7) ? "Done" : "Invalid";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean b(int i, int i2) {
        return i == i2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        return (obj instanceof kdw) && this.a == ((kdw) obj).a;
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
