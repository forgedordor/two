package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dxxm extends dxxo {
    public final boolean a;
    public final int b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dxxm(boolean z, int i) {
        this.a = z;
        this.b = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dxxo
    public final boolean a() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dxxo
    public final int b() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof dxxo) {
            dxxo dxxoVar = (dxxo) obj;
            if (this.a == dxxoVar.a() && this.b == dxxoVar.b()) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (((true != this.a ? 1237 : 1231) ^ 1000003) * 1000003) ^ this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        int i = this.b;
        return "GaiaAccountData{isG1User=" + this.a + ", isUnicornUser=" + (i != 1 ? i != 2 ? "FALSE" : "TRUE" : "UNKNOWN") + "}";
    }
}
