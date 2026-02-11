package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class atdq extends atdr {
    private final coiz a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public atdq(coiz coizVar) {
        this.a = coizVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.atef
    public final int b() {
        return 3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.atdr, defpackage.atef
    public final coiz d() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj instanceof atef) {
            atef atefVar = (atef) obj;
            if (atefVar.b() == 3 && this.a.equals(atefVar.d())) {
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
        return "DownloadResultOrError{unsupportedNetwork=" + this.a.toString() + "}";
    }
}
