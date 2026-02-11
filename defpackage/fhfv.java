package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fhfv {
    public final String a;
    public final boolean b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fhfv() {
        this("", false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fhfv)) {
            return false;
        }
        fhfv fhfvVar = (fhfv) obj;
        return fdbq.f(this.a, fhfvVar.a) && this.b == fhfvVar.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (this.a.hashCode() * 31) + (true != this.b ? 1237 : 1231);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "EntryPointUiData(accountName=" + this.a + ", hideEntryForBoundAccount=" + this.b + ")";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public fhfv(String str, boolean z) {
        str.getClass();
        this.a = str;
        this.b = z;
    }
}
