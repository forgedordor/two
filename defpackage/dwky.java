package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dwky extends dwlb {
    private final dwsa a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dwky(dwsa dwsaVar) {
        this.a = dwsaVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwqo
    public final int a() {
        return 4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwlb, defpackage.dwqo
    public final dwsa c() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj instanceof dwqo) {
            dwqo dwqoVar = (dwqo) obj;
            if (dwqoVar.a() == 4 && this.a.equals(dwqoVar.c())) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.a.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "MessageContent{richText=" + this.a.toString() + "}";
    }
}
