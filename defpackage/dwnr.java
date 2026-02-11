package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dwnr extends dwrb {
    private final dwra a;
    private final String b;
    private final dwqy c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dwnr(dwra dwraVar, String str, dwqy dwqyVar) {
        this.a = dwraVar;
        this.b = str;
        this.c = dwqyVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwrb
    public final dwqy a() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwrb
    public final dwra b() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwrb
    public final String c() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof dwrb) {
            dwrb dwrbVar = (dwrb) obj;
            if (this.a.equals(dwrbVar.b()) && this.b.equals(dwrbVar.c()) && this.c.equals(dwrbVar.a())) {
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
        dwqy dwqyVar = this.c;
        return "MessageDecoration{renderCriteria=" + this.a.toString() + ", decorationId=" + this.b + ", content=" + dwqyVar.toString() + "}";
    }
}
