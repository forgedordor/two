package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class eaun extends eavn {
    private final Boolean a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eaun(Boolean bool) {
        this.a = bool;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eavn
    public final Boolean a() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof eavn)) {
            return false;
        }
        eavn eavnVar = (eavn) obj;
        Boolean bool = this.a;
        return bool == null ? eavnVar.a() == null : bool.equals(eavnVar.a());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        Boolean bool = this.a;
        return (bool == null ? 0 : bool.hashCode()) ^ 1000003;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "IsOpenResponse{isOpen=" + this.a + "}";
    }
}
