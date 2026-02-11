package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dwlf extends dwlh {
    private final dwqs a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dwlf(dwqs dwqsVar) {
        this.a = dwqsVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwqt
    public final dwqv a() {
        return dwqv.OVERLAY;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwlh, defpackage.dwqt
    public final dwqs b() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj instanceof dwqt) {
            dwqt dwqtVar = (dwqt) obj;
            if (dwqv.OVERLAY == dwqtVar.a() && this.a.equals(dwqtVar.b())) {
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
        return "RenderingDetails{overlay=" + this.a.toString() + "}";
    }
}
