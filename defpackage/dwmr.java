package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dwmr extends dwoz {
    public final int a;
    public final dwoy b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dwmr(int i, dwoy dwoyVar) {
        this.a = i;
        this.b = dwoyVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwoz
    public final int a() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwoz
    public final dwoy b() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof dwoz) {
            dwoz dwozVar = (dwoz) obj;
            if (this.a == dwozVar.a() && this.b.equals(dwozVar.b())) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return ((this.a ^ 1000003) * 1000003) ^ this.b.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "CloudAnnotation{type=" + this.a + ", metadata=" + this.b.toString() + "}";
    }
}
