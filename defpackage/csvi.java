package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class csvi extends cswi {
    private final csup a;
    private final ekgp b;
    private final ekgp c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public csvi(csup csupVar, ekgp ekgpVar, ekgp ekgpVar2) {
        if (csupVar == null) {
            throw new NullPointerException("Null storedData");
        }
        this.a = csupVar;
        this.b = ekgpVar;
        this.c = ekgpVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cswi
    public final csup a() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cswi
    public final ekgp b() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cswi
    public final ekgp c() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof cswi) {
            cswi cswiVar = (cswi) obj;
            if (this.a.equals(cswiVar.a()) && ekmi.m(this.b, cswiVar.b()) && ekmi.m(this.c, cswiVar.c())) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "VerifiedSmsDataWithDecryptedKeyPairs{storedData=" + this.a.toString() + ", activeKeyPairs=" + ekmi.g(this.b) + ", evictedKeyPairs=" + ekmi.g(this.c) + "}";
    }
}
