package defpackage;

/* compiled from: PG */
@fdac
/* loaded from: classes.dex */
public final class ked {
    public final int a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String a(int i) {
        return b(i, 0) ? "Unspecified" : b(i, 1) ? "Text" : b(i, 2) ? "Ascii" : b(i, 3) ? "Number" : b(i, 4) ? "Phone" : b(i, 5) ? "Uri" : b(i, 6) ? "Email" : b(i, 7) ? "Password" : b(i, 8) ? "NumberPassword" : b(i, 9) ? "Decimal" : "Invalid";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean b(int i, int i2) {
        return i == i2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        return (obj instanceof ked) && this.a == ((ked) obj).a;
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
