package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class eipx extends eipz {
    private final Object a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eipx(Object obj) {
        this.a = obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eipz
    public final Object a() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof eipz) {
            eipz eipzVar = (eipz) obj;
            eipzVar.b();
            Object obj2 = this.a;
            if (obj2 != null ? obj2.equals(eipzVar.a()) : eipzVar.a() == null) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        Object obj = this.a;
        return (obj == null ? 0 : obj.hashCode()) ^ 385623362;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "ExecutionResult{startDictation=false, output=" + String.valueOf(this.a) + "}";
    }

    @Override // defpackage.eipz
    public final void b() {
    }
}
