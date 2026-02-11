package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cakq implements cakt {
    public final Exception a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cakq(Exception exc) {
        exc.getClass();
        this.a = exc;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof cakq) && fdbq.f(this.a, ((cakq) obj).a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.a.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "HaltRestore(failure=" + this.a + ")";
    }
}
