package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class iny extends inz {
    private final long a;
    private float b = 1.0f;
    private ijf c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public iny(long j) {
        this.a = j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.inz
    public final long a() {
        return 9205357640488583168L;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.inz
    protected final void b(imz imzVar) {
        imzVar.r(this.a, 0L, (126 & 4) != 0 ? imy.c(imzVar.b(), 0L) : 0L, (126 & 8) != 0 ? 1.0f : this.b, (126 & 16) != 0 ? inc.a : null, (126 & 32) != 0 ? null : this.c, (126 & 64) != 0 ? 3 : 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.inz
    protected final void c(float f) {
        this.b = f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.inz
    protected final void d(ijf ijfVar) {
        this.c = ijfVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iny)) {
            return false;
        }
        long j = this.a;
        long j2 = ((iny) obj).a;
        long j3 = ije.a;
        return fcts.a(j, j2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        long j = ije.a;
        return fctr.a(this.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "ColorPainter(color=" + ((Object) ije.g(this.a)) + ')';
    }
}
