package defpackage;

/* compiled from: PG */
@fdac
/* loaded from: classes.dex */
public final class qrw implements qrz {
    public final String a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        return (obj instanceof qrw) && fdbq.f(this.a, ((qrw) obj).a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.a.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "JsonString(jsonString=" + this.a + ")";
    }
}
