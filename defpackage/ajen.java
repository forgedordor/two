package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class ajen extends ajfw {
    private final dzfh a;
    private final int b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ajen(dzfh dzfhVar, int i) {
        if (dzfhVar == null) {
            throw new NullPointerException("Null eventName");
        }
        this.a = dzfhVar;
        this.b = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajfw
    public final int a() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajfw
    public final dzfh b() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ajfw) {
            ajfw ajfwVar = (ajfw) obj;
            if (this.a.equals(ajfwVar.b()) && this.b == ajfwVar.a()) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "TraceSectionKey{eventName=" + this.a.a + ", cookie=" + this.b + "}";
    }
}
