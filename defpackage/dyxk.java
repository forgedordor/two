package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dyxk extends dyxj {
    private final String a;
    private final int b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dyxk(int i, String str) {
        this.b = i;
        this.a = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dyxj
    public final String b() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dyxj
    public final int c() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof dyxj) {
            dyxj dyxjVar = (dyxj) obj;
            if (this.b == dyxjVar.c() && ((str = this.a) != null ? str.equals(dyxjVar.b()) : dyxjVar.b() == null)) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        String str = this.a;
        return (str == null ? 0 : str.hashCode()) ^ ((this.b ^ 1000003) * 1000003);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        int i = this.b;
        return "AuthChannel{type=" + (i != 1 ? i != 2 ? "PSEUDONYMOUS" : "ANONYMOUS" : "GAIA") + ", account=" + this.a + "}";
    }
}
