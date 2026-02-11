package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class awhn extends awhp {
    private final ekgp a;
    private final boolean b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public awhn(ekgp ekgpVar, boolean z) {
        this.a = ekgpVar;
        this.b = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.awhp
    public final ekgp b() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.awhp
    public final boolean c() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof awhp) {
            awhp awhpVar = (awhp) obj;
            if (ekmi.m(this.a, awhpVar.b()) && this.b == awhpVar.c()) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ (true != this.b ? 1237 : 1231);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "RcsCapabilities{capabilities=" + ekmi.g(this.a) + ", isValid=" + this.b + "}";
    }
}
