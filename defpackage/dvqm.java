package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dvqm extends dvra {
    private final ejwi a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dvqm(ejwi ejwiVar) {
        this.a = ejwiVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dvra
    public final ejwi a() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof dvra) {
            dvra dvraVar = (dvra) obj;
            dvraVar.b();
            if (this.a.equals(dvraVar.a())) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.a.hashCode() ^ (-723379965);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "SendMessageResult{status=SUCCESS, serverTimestamp=" + String.valueOf(this.a) + "}";
    }

    @Override // defpackage.dvra
    public final void b() {
    }
}
