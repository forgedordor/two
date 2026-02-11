package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ebgu extends ebhy {
    public final String a;
    public final ewmm b;
    public final String c;
    public final long d;
    public final boolean e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ebgu(String str, ewmm ewmmVar, String str2, long j, boolean z) {
        this.a = str;
        if (ewmmVar == null) {
            throw new NullPointerException("Null type");
        }
        this.b = ewmmVar;
        this.c = str2;
        this.d = j;
        this.e = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ebhy
    public final long a() {
        return this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ebhy
    public final ewmm b() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ebhy
    public final String c() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ebhy
    public final String d() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ebhy
    public final boolean e() {
        return this.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof ebhy) {
            ebhy ebhyVar = (ebhy) obj;
            if (this.a.equals(ebhyVar.d()) && this.b.equals(ebhyVar.b()) && ((str = this.c) != null ? str.equals(ebhyVar.c()) : ebhyVar.c() == null) && this.d == ebhyVar.a() && this.e == ebhyVar.e()) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        int iHashCode = ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode();
        String str = this.c;
        int iHashCode2 = ((iHashCode * 1000003) ^ (str == null ? 0 : str.hashCode())) * 1000003;
        long j = this.d;
        return ((iHashCode2 ^ ((int) (j ^ (j >>> 32)))) * 1000003) ^ (true != this.e ? 1237 : 1231);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "LoggableQuery{target=" + this.a + ", type=" + this.b.toString() + ", dnsServer=" + this.c + ", queryTimeMillis=" + this.d + ", isFallbackAttempt=" + this.e + "}";
    }
}
