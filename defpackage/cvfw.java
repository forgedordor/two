package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cvfw {
    private final dggn a;
    private final String b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cvfw(dggn dggnVar, String str) {
        this.a = dggnVar;
        this.b = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cvfw)) {
            return false;
        }
        cvfw cvfwVar = (cvfw) obj;
        return fdbq.f(this.a, cvfwVar.a) && fdbq.f(this.b, cvfwVar.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "DisableRcsSimCheckboxClicked(rcsProvisioningId=" + this.a + ", rcsMsisdn=" + this.b + ")";
    }
}
