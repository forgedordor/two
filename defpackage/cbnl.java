package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cbnl {
    public final qap a;
    public final fdkf b;
    public final int c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cbnl(int i, qap qapVar, fdkf fdkfVar) {
        this.c = i;
        this.a = qapVar;
        this.b = fdkfVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cbnl)) {
            return false;
        }
        cbnl cbnlVar = (cbnl) obj;
        return this.c == cbnlVar.c && fdbq.f(this.a, cbnlVar.a) && fdbq.f(this.b, cbnlVar.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        int iHashCode = (this.c * 31) + this.a.hashCode();
        fdkf fdkfVar = this.b;
        return (iHashCode * 31) + (fdkfVar == null ? 0 : fdkfVar.hashCode());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "RunResult(finalStatus=" + ((Object) cbmp.a(this.c)) + ", workerResult=" + this.a + ", followUpWork=" + this.b + ")";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public cbnl(int i, qap qapVar) {
        this(i, qapVar, null);
    }
}
