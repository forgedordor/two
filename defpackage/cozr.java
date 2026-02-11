package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cozr {
    public final dggp a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cozr(dggp dggpVar) {
        dggpVar.getClass();
        this.a = dggpVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof cozr) && fdbq.f(this.a, ((cozr) obj).a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.a.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "Tachygram(simId=" + this.a + ")";
    }
}
