package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dwxg extends dwxh {
    private final dwpk a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dwxg(dwpk dwpkVar) {
        this.a = dwpkVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwxj
    public final dwpu b() {
        return dwpu.ONE_TO_ONE;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwxh, defpackage.dwxj
    public final dwpk c() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj instanceof dwxj) {
            dwxj dwxjVar = (dwxj) obj;
            if (dwpu.ONE_TO_ONE == dwxjVar.b() && this.a.equals(dwxjVar.c())) {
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
        return "BlockId{oneToOne=" + this.a.toString() + "}";
    }
}
