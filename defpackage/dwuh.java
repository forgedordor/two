package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dwuh extends dwuj {
    private final dwsa a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dwuh(dwsa dwsaVar) {
        this.a = dwsaVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwwj
    public final dwwl a() {
        return dwwl.RICH_TEXT;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj instanceof dwwj) {
            dwwj dwwjVar = (dwwj) obj;
            if (dwwl.RICH_TEXT == dwwjVar.a() && this.a.equals(dwwjVar.g())) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwuj, defpackage.dwwj
    public final dwsa g() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.a.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "Element{richText=" + this.a.toString() + "}";
    }
}
