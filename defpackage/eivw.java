package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class eivw extends eivx {
    private final Enum a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eivw(Enum r1) {
        this.a = r1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eivx, defpackage.eiwc
    public final Enum a() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj instanceof eiwc) {
            eiwc eiwcVar = (eiwc) obj;
            eiwcVar.b();
            if (this.a.equals(eiwcVar.a())) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.a.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "PossibleValue{enumValue=" + this.a.toString() + "}";
    }

    @Override // defpackage.eiwc
    public final void b() {
    }
}
