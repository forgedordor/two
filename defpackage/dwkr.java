package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dwkr extends dwks {
    private static final long serialVersionUID = 0;
    private final dwpk a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dwkr(dwpk dwpkVar) {
        this.a = dwpkVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwpw
    public final dwpu b() {
        return dwpu.ONE_TO_ONE;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwks, defpackage.dwpw
    public final dwpk c() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj instanceof dwpw) {
            dwpw dwpwVar = (dwpw) obj;
            if (dwpu.ONE_TO_ONE == dwpwVar.b() && this.a.equals(dwpwVar.c())) {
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
        return "OneOfId{oneToOne=" + this.a.toString() + "}";
    }
}
