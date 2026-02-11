package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dfvo extends dfwe {
    public final dgzn a;
    public final int b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dfvo(int i, dgzn dgznVar) {
        this.b = i;
        this.a = dgznVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dfwe
    public final dgzn a() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dfwe
    public final int b() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof dfwe) {
            dfwe dfweVar = (dfwe) obj;
            if (this.b == dfweVar.b() && this.a.equals(dfweVar.a())) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return ((this.b ^ 1000003) * 1000003) ^ this.a.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        int i = this.b;
        return "SessionStoreResult{action=" + (i != 1 ? i != 2 ? "REPLACED" : "REUSED" : "CREATED") + ", session=" + this.a.toString() + "}";
    }
}
