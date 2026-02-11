package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dwtq extends dwts {
    private final dwsu b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dwtq(dwsu dwsuVar) {
        this.b = dwsuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwts, defpackage.dwvu
    public final dwsu a() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwvu
    public final dwvt b() {
        return dwvt.MEDIA_ID;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj instanceof dwvu) {
            dwvu dwvuVar = (dwvu) obj;
            if (dwvt.MEDIA_ID == dwvuVar.b() && this.b.equals(dwvuVar.a())) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.b.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "MediaSource{mediaId=" + this.b.toString() + "}";
    }
}
