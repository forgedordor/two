package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cubq {
    public final fdvc a;
    public final fdae b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cubq(fdvc fdvcVar, fdae fdaeVar) {
        this.a = fdvcVar;
        this.b = fdaeVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cubq)) {
            return false;
        }
        cubq cubqVar = (cubq) obj;
        return fdbq.f(this.a, cubqVar.a) && fdbq.f(this.b, cubqVar.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "ToastUiData(text=" + this.a + ", onToastShown=" + this.b + ")";
    }
}
