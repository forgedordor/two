package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
final class cjql extends cjtj {
    private final String a;
    private final cjsa b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cjql(String str, cjsa cjsaVar) {
        if (str == null) {
            throw new NullPointerException("Null simId");
        }
        this.a = str;
        if (cjsaVar == null) {
            throw new NullPointerException("Null uiVariant");
        }
        this.b = cjsaVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cjtj
    public final cjsa a() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cjtj
    public final String b() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof cjtj) {
            cjtj cjtjVar = (cjtj) obj;
            if (this.a.equals(cjtjVar.b()) && this.b.equals(cjtjVar.a())) {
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
        return "PhoneNumberInputRequest{simId=" + this.a + ", uiVariant=" + this.b.toString() + "}";
    }
}
