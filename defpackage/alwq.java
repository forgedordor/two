package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class alwq extends amei {
    private final boolean b;
    private final ekgb c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public alwq(boolean z, ekgb ekgbVar) {
        this.b = z;
        if (ekgbVar == null) {
            throw new NullPointerException("Null readByList");
        }
        this.c = ekgbVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.amei, defpackage.ajmw
    public final ekgb a() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.amei, defpackage.ajmw
    public final boolean b() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof amei) {
            amei ameiVar = (amei) obj;
            if (this.b == ameiVar.b() && ekjz.h(this.c, ameiVar.a())) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (((true != this.b ? 1237 : 1231) ^ 1000003) * 1000003) ^ this.c.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "DefaultReadReport{isReadByAll=" + this.b + ", readByList=" + this.c.toString() + "}";
    }
}
