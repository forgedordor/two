package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class csvh extends cswh {
    private final evqs a;
    private final evvp b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public csvh(evqs evqsVar, evvp evvpVar) {
        this.a = evqsVar;
        if (evvpVar == null) {
            throw new NullPointerException("Null creationTime");
        }
        this.b = evvpVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cswh
    public final evqs a() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cswh
    public final evvp b() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof cswh) {
            cswh cswhVar = (cswh) obj;
            if (this.a.equals(cswhVar.a()) && this.b.equals(cswhVar.b())) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        evvp evvpVar = this.b;
        return "DecryptedKeyPair{publicKey=" + this.a.toString() + ", creationTime=" + evvpVar.toString() + "}";
    }
}
