package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class ehvz extends ehwk {
    private final boolean b;
    private final ehwb c;
    private final fcsu d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ehvz(boolean z, ehwb ehwbVar, fcsu fcsuVar) {
        this.b = z;
        this.c = ehwbVar;
        this.d = fcsuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ehwk
    public final ehwb a() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ehwk
    public final fcsu b() {
        return this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ehwk
    public final boolean c() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        ehwb ehwbVar;
        fcsu fcsuVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof ehwk) {
            ehwk ehwkVar = (ehwk) obj;
            if (this.b == ehwkVar.c() && ((ehwbVar = this.c) != null ? ehwbVar.equals(ehwkVar.a()) : ehwkVar.a() == null) && ((fcsuVar = this.d) != null ? fcsuVar.equals(ehwkVar.b()) : ehwkVar.b() == null)) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        ehwb ehwbVar = this.c;
        int iHashCode = (ehwbVar == null ? 0 : ehwbVar.hashCode()) ^ (((true != this.b ? 1237 : 1231) ^ 1000003) * 1000003);
        fcsu fcsuVar = this.d;
        return (iHashCode * 1000003) ^ (fcsuVar != null ? fcsuVar.hashCode() : 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        fcsu fcsuVar = this.d;
        return "SyncletBinding{enabled=" + this.b + ", syncConfig=" + String.valueOf(this.c) + ", syncletProvider=" + String.valueOf(fcsuVar) + "}";
    }
}
