package defpackage;

/* compiled from: PG */
@fdac
/* loaded from: classes.dex */
public final class dns {
    public final int a = 0;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean a(int i) {
        return i == 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String b() {
        if (a(0)) {
            return "Immediately";
        }
        if (a(1)) {
            return "WhileFocused";
        }
        throw new IllegalStateException("invalid value: 0");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (!(obj instanceof dns)) {
            return false;
        }
        int i = ((dns) obj).a;
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return b();
    }
}
