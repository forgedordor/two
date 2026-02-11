package defpackage;

/* compiled from: PG */
@fdac
/* loaded from: classes4.dex */
public final class dqcd {
    public final int a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void a(int i) {
        if (i < 0 || i >= 101) {
            throw new IllegalArgumentException(a.D(i, " is an invalid AudioLevel. Should be between 0 and 100."));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        return (obj instanceof dqcd) && this.a == ((dqcd) obj).a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "AudioLevel(value=" + this.a + ")";
    }
}
