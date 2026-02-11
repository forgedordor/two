package defpackage;

/* compiled from: PG */
@fdac
/* loaded from: classes.dex */
public final class ifq {
    public final int a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String a(int i) {
        return b(i, 1) ? "Next" : b(i, 2) ? "Previous" : b(i, 3) ? "Left" : b(i, 4) ? "Right" : b(i, 5) ? "Up" : b(i, 6) ? "Down" : b(i, 7) ? "Enter" : b(i, 8) ? "Exit" : "Invalid FocusDirection";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean b(int i, int i2) {
        return i == i2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        return (obj instanceof ifq) && this.a == ((ifq) obj).a;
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
