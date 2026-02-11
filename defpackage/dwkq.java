package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dwkq extends dwks {
    private static final long serialVersionUID = 0;
    private final dwpr a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dwkq(dwpr dwprVar) {
        this.a = dwprVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwks, defpackage.dwpw
    public final dwpr a() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwpw
    public final dwpu b() {
        return dwpu.GROUP;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj instanceof dwpw) {
            dwpw dwpwVar = (dwpw) obj;
            if (dwpu.GROUP == dwpwVar.b() && this.a.equals(dwpwVar.a())) {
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
        return "OneOfId{group=" + this.a.toString() + "}";
    }
}
