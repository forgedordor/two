package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class dazr {
    public final int a;
    public final dazq b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dazr(int i, dazq dazqVar) {
        this.a = i;
        this.b = dazqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dazr)) {
            return false;
        }
        dazr dazrVar = (dazr) obj;
        return this.a == dazrVar.a && fdbq.f(this.b, dazrVar.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (this.a * 31) + this.b.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "FeatureUiData(description=" + this.a + ", image=" + this.b + ")";
    }
}
