package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class yxg {
    public final ajlt a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public yxg(ajlt ajltVar) {
        ajltVar.getClass();
        this.a = ajltVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof yxg) && fdbq.f(this.a, ((yxg) obj).a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.a.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "ProgressBarOverlayArgs(message=" + this.a + ")";
    }
}
