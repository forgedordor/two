package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dvzp extends dvyz {
    public final dwpx a;
    public final dwaw b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dvzp(dwpx dwpxVar, dwaw dwawVar) {
        this.a = dwpxVar;
        this.b = dwawVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dvyz
    public final dwaw a() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dvyz
    public final dwpx b() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof dvyz) {
            dvyz dvyzVar = (dvyz) obj;
            if (this.a.equals(dvyzVar.b()) && this.b.equals(dvyzVar.a())) {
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
        dwaw dwawVar = this.b;
        return "AddKickGroupUsers{conversationId=" + this.a.toString() + ", groupInfoChanges=" + dwawVar.toString() + "}";
    }
}
