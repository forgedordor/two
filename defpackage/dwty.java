package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dwty extends dwua {
    private final dwwg a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dwty(dwwg dwwgVar) {
        this.a = dwwgVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwwh
    public final dwwe a() {
        return dwwe.STACK_COMPONENT;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwua, defpackage.dwwh
    public final dwwg b() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj instanceof dwwh) {
            dwwh dwwhVar = (dwwh) obj;
            if (dwwe.STACK_COMPONENT == dwwhVar.a() && this.a.equals(dwwhVar.b())) {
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
        return "UiComponent{stackComponent=" + this.a.toString() + "}";
    }
}
