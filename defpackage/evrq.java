package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class evrq {
    private final Object a;
    private final int b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public evrq(Object obj, int i) {
        this.a = obj;
        this.b = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (!(obj instanceof evrq)) {
            return false;
        }
        evrq evrqVar = (evrq) obj;
        return this.a == evrqVar.a && this.b == evrqVar.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (System.identityHashCode(this.a) * 65535) + this.b;
    }
}
