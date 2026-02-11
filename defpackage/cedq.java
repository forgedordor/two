package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class cedq extends cedt {
    private final eows a;
    private final boolean b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cedq(eows eowsVar, boolean z) {
        if (eowsVar == null) {
            throw new NullPointerException("Null type");
        }
        this.a = eowsVar;
        this.b = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cedt
    public final eows a() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cedt
    public final boolean b() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof cedt) {
            cedt cedtVar = (cedt) obj;
            if (this.a.equals(cedtVar.a()) && this.b == cedtVar.b()) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ (true != this.b ? 1237 : 1231);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "ConversationTypeInfo{type=" + this.a.toString() + ", needsRefresh=" + this.b + "}";
    }
}
