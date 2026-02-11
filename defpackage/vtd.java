package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class vtd implements vte, vta {
    public final vvo a;
    private final vup b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public vtd(vvo vvoVar, vup vupVar) {
        vvoVar.getClass();
        this.a = vvoVar;
        this.b = vupVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.vta
    public final vup b() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vtd)) {
            return false;
        }
        vtd vtdVar = (vtd) obj;
        return fdbq.f(this.a, vtdVar.a) && fdbq.f(this.b, vtdVar.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "DraftedAttachment.Unresolved(unresolvedAttachment=" + this.a + ", compressionInfo=" + this.b + ")";
    }
}
