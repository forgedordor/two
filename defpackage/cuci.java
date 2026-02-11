package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cuci {
    public final dloh a;
    public final boolean b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cuci(dloh dlohVar, boolean z) {
        this.a = dlohVar;
        this.b = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cuci)) {
            return false;
        }
        cuci cuciVar = (cuci) obj;
        return fdbq.f(this.a, cuciVar.a) && this.b == cuciVar.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (this.a.hashCode() * 31) + (true != this.b ? 1237 : 1231);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "ExtendedTopAppBarUiData(topAppBarUiData=" + this.a + ", overrideSystemBack=" + this.b + ")";
    }
}
