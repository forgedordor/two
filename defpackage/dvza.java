package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dvza extends dvzb {
    public final dwau a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dvza(dwau dwauVar) {
        this.a = dwauVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dvzb, defpackage.dwar
    public final dwau a() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj instanceof dwar) {
            dwar dwarVar = (dwar) obj;
            dwarVar.b();
            if (this.a.equals(dwarVar.a())) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.a.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "OneOfType{deleteConversation=" + this.a.toString() + "}";
    }

    @Override // defpackage.dwar
    public final void b() {
    }
}
