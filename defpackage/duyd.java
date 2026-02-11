package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class duyd extends duyu {
    private final dtns a;
    private final ekgp b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public duyd(dtns dtnsVar, ekgp ekgpVar) {
        this.a = dtnsVar;
        this.b = ekgpVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.duyu
    public final dtns a() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.duyu
    public final ekgp b() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof duyu) {
            duyu duyuVar = (duyu) obj;
            if (this.a.equals(duyuVar.a()) && ekmi.m(this.b, duyuVar.b())) {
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
        return "GroupAndInlineFileMap{group=" + this.a.toString() + ", inlineFileMap=" + ekmi.g(this.b) + "}";
    }
}
