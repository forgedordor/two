package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class escp {
    public final boolean a;
    private final esde b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public escp(esde esdeVar, boolean z) {
        this.b = esdeVar;
        this.a = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj instanceof escp) {
            escp escpVar = (escp) obj;
            if (escpVar.b.equals(this.b) && escpVar.a == this.a) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return ((this.b.hashCode() ^ 1000003) * 1000003) ^ Boolean.valueOf(this.a).hashCode();
    }
}
