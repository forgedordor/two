package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dwad extends dwba {
    public dwbc a;
    private String b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwba
    public final dwbd a() {
        dwbc dwbcVar;
        String str = this.b;
        if (str != null && (dwbcVar = this.a) != null) {
            return new dwae(str, dwbcVar);
        }
        StringBuilder sb = new StringBuilder();
        if (this.b == null) {
            sb.append(" pushId");
        }
        if (this.a == null) {
            sb.append(" oneOfType");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwba
    public final void b(dwbc dwbcVar) {
        this.a = dwbcVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwba
    public final void c(String str) {
        if (str == null) {
            throw new NullPointerException("Null pushId");
        }
        this.b = str;
    }
}
