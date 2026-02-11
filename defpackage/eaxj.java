package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class eaxj extends eayn {
    private final ejsu a;
    private final ekgb b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eaxj(ejsu ejsuVar, ekgb ekgbVar) {
        this.a = ejsuVar;
        if (ekgbVar == null) {
            throw new NullPointerException("Null eventRecords");
        }
        this.b = ekgbVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eayn
    public final ejsu a() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eayn
    public final ekgb b() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof eayn) {
            eayn eaynVar = (eayn) obj;
            if (this.a.equals(eaynVar.a()) && ekjz.h(this.b, eaynVar.b())) {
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
        ekgb ekgbVar = this.b;
        return "EventData{systemProfile=" + this.a.toString() + ", eventRecords=" + ekgbVar.toString() + "}";
    }
}
