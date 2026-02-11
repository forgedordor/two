package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class bzoo extends bzue {
    private final String a;
    private final evqs b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bzoo(String str, evqs evqsVar) {
        this.a = str;
        this.b = evqsVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bzue
    public final evqs a() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bzue
    public final String b() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        evqs evqsVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof bzue) {
            bzue bzueVar = (bzue) obj;
            if (this.a.equals(bzueVar.b()) && ((evqsVar = this.b) != null ? evqsVar.equals(bzueVar.a()) : bzueVar.a() == null)) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        int iHashCode = this.a.hashCode() ^ 1000003;
        evqs evqsVar = this.b;
        return (iHashCode * 1000003) ^ (evqsVar == null ? 0 : evqsVar.hashCode());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "UploadResult{fileId=" + this.a + ", encryptionKey=" + String.valueOf(this.b) + "}";
    }
}
