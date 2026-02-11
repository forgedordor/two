package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class efbq extends efdf {
    private final String b;
    private final String c;
    private final ekgp d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public efbq(String str, String str2, ekgp ekgpVar) {
        this.b = str;
        this.c = str2;
        this.d = ekgpVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.efdf
    public final ekgp a() {
        return this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.efdf
    public final String b() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.efdf
    public final String c() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof efdf) {
            efdf efdfVar = (efdf) obj;
            if (this.b.equals(efdfVar.c()) && this.c.equals(efdfVar.b()) && ekmi.m(this.d, efdfVar.a())) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return ((((this.b.hashCode() ^ 1000003) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode();
    }
}
