package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dyrs extends dyud {
    public final dyuc a;
    public final dyuo b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dyrs(dyuc dyucVar, dyuo dyuoVar) {
        this.a = dyucVar;
        this.b = dyuoVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dyud
    public final dyuc a() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dyud
    public final dyuo b() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof dyud) {
            dyud dyudVar = (dyud) obj;
            if (this.a.equals(dyudVar.a()) && this.b.equals(dyudVar.b())) {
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
        dyuo dyuoVar = this.b;
        return "ExpressSignInSpec{onContinueWithAccountListenerWithAsyncCallback=" + this.a.toString() + ", features=" + dyuoVar.toString() + "}";
    }
}
