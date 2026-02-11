package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dwgw extends dwgx {
    private final String a;
    private final dwhf b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dwgw(String str, dwhf dwhfVar) {
        this.a = str;
        this.b = dwhfVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwgx
    public final dwhf a() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwgx
    public final String b() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof dwgx) {
            dwgx dwgxVar = (dwgx) obj;
            if (this.a.equals(dwgxVar.b()) && this.b.equals(dwgxVar.a())) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "GetDecorationResult{messageId=" + this.a + ", linkPreview=" + this.b.toString() + "}";
    }
}
