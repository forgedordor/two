package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class dff implements ddz {
    private final der a;
    private final long b;
    private final int c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dff(der derVar, int i, long j) {
        this.a = derVar;
        this.c = i;
        this.b = j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ddz
    public final diw a(dib dibVar) {
        return new djf(this.a.b(dibVar), this.c, this.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (!(obj instanceof dff)) {
            return false;
        }
        dff dffVar = (dff) obj;
        return fdbq.f(dffVar.a, this.a) && dffVar.c == this.c && dgm.a(dffVar.b, this.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        int i = this.c;
        dge.a(i);
        return ((iHashCode + i) * 31) + dgl.a(this.b);
    }
}
