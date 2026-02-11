package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class csdb {
    public final sck a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public csdb(sck sckVar) {
        this.a = sckVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof csdb) && fdbq.f(this.a, ((csdb) obj).a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        sck sckVar = this.a;
        if (sckVar == null) {
            return 0;
        }
        return sckVar.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "ReinforcementParams(serverInfoParams=" + this.a + ")";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public csdb() {
        this(null);
    }
}
