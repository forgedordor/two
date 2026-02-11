package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class yrx implements dkgq {
    public final divn a;
    public final dkgq b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public yrx(divn divnVar, dkgq dkgqVar) {
        this.a = divnVar;
        this.b = dkgqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dkgq
    public final String a() {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dkgq
    public final fdae b() {
        return this.a.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dkgq
    public final fdae c() {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dkgq
    public final boolean d() {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yrx)) {
            return false;
        }
        yrx yrxVar = (yrx) obj;
        return fdbq.f(this.a, yrxVar.a) && fdbq.f(this.b, yrxVar.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        dkgq dkgqVar = this.b;
        return iHashCode + (dkgqVar == null ? 0 : dkgqVar.hashCode());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "BugleBreadcrumbBubbleUiData(data=" + this.a + ", replacedData=" + this.b + ")";
    }
}
