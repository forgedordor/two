package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class afts {
    public final ekgb a;
    public final boolean b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public afts(ekgb ekgbVar) {
        this.a = ekgbVar;
        this.b = ekgbVar.isEmpty();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof afts) && fdbq.f(this.a, ((afts) obj).a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.a.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "HeaderIndexUiData(headers=" + this.a + ")";
    }
}
