package defpackage;

/* compiled from: PG */
@fdac
/* loaded from: classes.dex */
public final class ieq {
    public static final ikp a = ikj.a;
    public final ikp b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        return (obj instanceof ieq) && fdbq.f(this.b, ((ieq) obj).b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.b.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "BlurredEdgeTreatment(shape=" + this.b + ')';
    }
}
