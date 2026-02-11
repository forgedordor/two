package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dwxf extends dwxh {
    private final dwpr a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dwxf(dwpr dwprVar) {
        this.a = dwprVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwxh, defpackage.dwxj
    public final dwpr a() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwxj
    public final dwpu b() {
        return dwpu.GROUP;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj instanceof dwxj) {
            dwxj dwxjVar = (dwxj) obj;
            if (dwpu.GROUP == dwxjVar.b() && this.a.equals(dwxjVar.a())) {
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
        return "BlockId{group=" + this.a.toString() + "}";
    }
}
