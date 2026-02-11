package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class atcq extends atcr {
    private final ekhe a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public atcq(ekhe ekheVar) {
        this.a = ekheVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.atdc
    public final int b() {
        return 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.atcr, defpackage.atdc
    public final ekhe c() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj instanceof atdc) {
            atdc atdcVar = (atdc) obj;
            if (atdcVar.b() == 1 && this.a.equals(atdcVar.c())) {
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
        return "HttpHeadersOrError{httpHeaders=" + this.a.toString() + "}";
    }
}
