package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dwko extends dwkp {
    public final dwrc a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dwko(dwrc dwrcVar) {
        this.a = dwrcVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwkp, defpackage.dwoy
    public final dwrc a() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj instanceof dwoy) {
            dwoy dwoyVar = (dwoy) obj;
            dwoyVar.b();
            if (this.a.equals(dwoyVar.a())) {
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
        return "Metadata{receiptMetadata=" + this.a.toString() + "}";
    }

    @Override // defpackage.dwoy
    public final void b() {
    }
}
