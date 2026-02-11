package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dwnm extends dwqh {
    private final String a;
    private final dwjr b;
    private final ejwi c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dwnm(String str, dwjr dwjrVar, ejwi ejwiVar) {
        this.a = str;
        this.b = dwjrVar;
        this.c = ejwiVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwqh
    public final dwjr a() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwqh
    public final ejwi b() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwqh
    public final String c() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof dwqh) {
            dwqh dwqhVar = (dwqh) obj;
            if (this.a.equals(dwqhVar.c()) && this.b.equals(dwqhVar.a()) && this.c.equals(dwqhVar.b())) {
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
        ejwi ejwiVar = this.c;
        return "LighterMenuItem{menuName=" + this.a + ", action=" + this.b.toString() + ", icon=" + String.valueOf(ejwiVar) + "}";
    }
}
