package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dwtv extends dwtx {
    private final dwvz b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dwtv(dwvz dwvzVar) {
        this.b = dwvzVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwvx
    public final dwvw b() {
        return dwvw.STACK_CARD;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwtx, defpackage.dwvx
    public final dwvz c() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj instanceof dwvx) {
            dwvx dwvxVar = (dwvx) obj;
            if (dwvw.STACK_CARD == dwvxVar.b() && this.b.equals(dwvxVar.c())) {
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
        return "RichCard{stackCard=" + this.b.toString() + "}";
    }
}
