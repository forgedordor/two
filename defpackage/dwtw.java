package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dwtw extends dwtx {
    private final dwwb b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dwtw(dwwb dwwbVar) {
        this.b = dwwbVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwvx
    public final dwvw b() {
        return dwvw.STANDALONE_CARD;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwtx, defpackage.dwvx
    public final dwwb d() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj instanceof dwvx) {
            dwvx dwvxVar = (dwvx) obj;
            if (dwvw.STANDALONE_CARD == dwvxVar.b() && this.b.equals(dwvxVar.d())) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.b.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "RichCard{standaloneCard=" + this.b.toString() + "}";
    }
}
