package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cdzl implements cdzm {
    public final int a;
    public final dijs b;
    private final fgle c;
    private final fgle d;
    private final String e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ cdzl(int i, dijs dijsVar, fgle fgleVar, fgle fgleVar2) {
        dijsVar.getClass();
        this.a = i;
        this.b = dijsVar;
        this.c = fgleVar;
        this.d = fgleVar2;
        this.e = null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cdzm
    public final fgle a() {
        return this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cdzm
    public final fgle b() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cdzl)) {
            return false;
        }
        cdzl cdzlVar = (cdzl) obj;
        if (this.a != cdzlVar.a || this.b != cdzlVar.b || !fdbq.f(this.c, cdzlVar.c) || !fdbq.f(this.d, cdzlVar.d)) {
            return false;
        }
        String str = cdzlVar.e;
        return fdbq.f(null, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        int iHashCode = (((this.a * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
        fgle fgleVar = this.d;
        return ((iHashCode * 31) + (fgleVar == null ? 0 : fgleVar.hashCode())) * 31;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "Standard(startPosition=" + this.a + ", type=" + this.b + ", node=" + this.c + ", closingChild=" + this.d + ", embeddedText=null)";
    }
}
