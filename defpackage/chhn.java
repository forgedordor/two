package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class chhn extends chho {
    public static final chhn a = new chhn();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private chhn() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.chho
    public final long a(long j, int i) {
        if (i > 0) {
            return fdhi.k(j, i);
        }
        throw new IllegalArgumentException("Attempt count must be a positive integer.");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof chhn)) {
            return false;
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return 1319589771;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "LinearRetryBackoffStrategy";
    }
}
