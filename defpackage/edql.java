package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class edql extends edrb {
    private final edra a;
    private final boolean b;
    private final ekgb c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public edql(edra edraVar, boolean z, ekgb ekgbVar) {
        this.a = edraVar;
        this.b = z;
        this.c = ekgbVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.edrb
    public final edra a() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.edrb
    public final ekgb b() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.edrb
    public final boolean c() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof edrb) {
            edrb edrbVar = (edrb) obj;
            if (this.a.equals(edrbVar.a()) && this.b == edrbVar.c() && ekjz.h(this.c, edrbVar.b())) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ (true != this.b ? 1237 : 1231)) * 1000003) ^ this.c.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        ekgb ekgbVar = this.c;
        return "GooglePhotosSection{content=" + this.a.toString() + ", hasMore=" + this.b + ", eventLogs=" + ekgbVar.toString() + "}";
    }
}
