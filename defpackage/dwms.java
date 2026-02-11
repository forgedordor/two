package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dwms extends dwpa {
    private final dwpx a;
    private final dwpb b;
    private final ekgb c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dwms(dwpx dwpxVar, dwpb dwpbVar, ekgb ekgbVar) {
        this.a = dwpxVar;
        this.b = dwpbVar;
        this.c = ekgbVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwpa
    public final dwpb a() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwpa
    public final dwpx b() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwpa
    public final ekgb c() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof dwpa) {
            dwpa dwpaVar = (dwpa) obj;
            if (this.a.equals(dwpaVar.b()) && this.b.equals(dwpaVar.a()) && ekjz.h(this.c, dwpaVar.c())) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        ekgb ekgbVar = this.c;
        dwpb dwpbVar = this.b;
        return "CloudConversation{conversationId=" + this.a.toString() + ", cloudConversationMetadata=" + dwpbVar.toString() + ", annotations=" + ekgbVar.toString() + "}";
    }
}
