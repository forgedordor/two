package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dwir extends dwpp {
    private dwpk a;
    private dwpw b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwpp
    public final dwpx a() {
        dwpw dwpwVar;
        dwpk dwpkVar = this.a;
        if (dwpkVar != null && (dwpwVar = this.b) != null) {
            return new dwnc(dwpkVar, dwpwVar);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" owner");
        }
        if (this.b == null) {
            sb.append(" oneOfId");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwpp
    public final void b(dwpw dwpwVar) {
        this.b = dwpwVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwpp
    public final void c(dwpk dwpkVar) {
        if (dwpkVar == null) {
            throw new NullPointerException("Null owner");
        }
        this.a = dwpkVar;
    }
}
