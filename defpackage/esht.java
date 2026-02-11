package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class esht extends eshy {
    public final String a;
    public final String b;
    public final esib c;
    public final int d;
    private final String e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public esht(String str, String str2, String str3, esib esibVar, int i) {
        this.e = str;
        this.a = str2;
        this.b = str3;
        this.c = esibVar;
        this.d = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eshy
    public final esib a() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eshy
    public final String b() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eshy
    public final String c() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eshy
    public final String d() {
        return this.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eshy
    public final int e() {
        return this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof eshy) {
            eshy eshyVar = (eshy) obj;
            String str = this.e;
            if (str != null ? str.equals(eshyVar.d()) : eshyVar.d() == null) {
                String str2 = this.a;
                if (str2 != null ? str2.equals(eshyVar.b()) : eshyVar.b() == null) {
                    String str3 = this.b;
                    if (str3 != null ? str3.equals(eshyVar.c()) : eshyVar.c() == null) {
                        esib esibVar = this.c;
                        if (esibVar != null ? esibVar.equals(eshyVar.a()) : eshyVar.a() == null) {
                            int i = this.d;
                            if (i != 0 ? i == eshyVar.e() : eshyVar.e() == 0) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        String str = this.e;
        int iHashCode = str == null ? 0 : str.hashCode();
        String str2 = this.a;
        int iHashCode2 = str2 == null ? 0 : str2.hashCode();
        int i = iHashCode ^ 1000003;
        String str3 = this.b;
        int iHashCode3 = ((((i * 1000003) ^ iHashCode2) * 1000003) ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        esib esibVar = this.c;
        int iHashCode4 = (iHashCode3 ^ (esibVar == null ? 0 : esibVar.hashCode())) * 1000003;
        int i2 = this.d;
        return iHashCode4 ^ (i2 != 0 ? i2 : 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        int i = this.d;
        String strValueOf = String.valueOf(this.c);
        String str = i != 1 ? i != 2 ? "null" : "BAD_CONFIG" : "OK";
        String str2 = this.b;
        String str3 = this.a;
        return "InstallationResponse{uri=" + this.e + ", fid=" + str3 + ", refreshToken=" + str2 + ", authToken=" + strValueOf + ", responseCode=" + str + "}";
    }
}
