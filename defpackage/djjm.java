package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class djjm {
    public final int a;
    public final fdau b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public djjm(int i, fdau fdauVar) {
        this.a = i;
        this.b = fdauVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof djjm)) {
            return false;
        }
        djjm djjmVar = (djjm) obj;
        return this.a == djjmVar.a && fdbq.f(this.b, djjmVar.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (this.a * 31) + this.b.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "VoiceInputErrorUiData(errorMessage=" + this.a + ", onError=" + this.b + ")";
    }
}
