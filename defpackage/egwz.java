package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class egwz extends egxa {
    private final fctx a = fctx.a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof egwz) && fdbq.f(this.a, ((egwz) obj).a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.a.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "Reading(unit=" + this.a + ")";
    }
}
