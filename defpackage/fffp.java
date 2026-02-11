package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fffp implements ffgb {
    private final fffb a;
    private final ffez b;
    private fffw c;
    private int d;
    private boolean e;
    private long f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fffp(fffb fffbVar) {
        this.a = fffbVar;
        ffez ffezVar = ((fffv) fffbVar).b;
        this.b = ffezVar;
        fffw fffwVar = ffezVar.a;
        this.c = fffwVar;
        this.d = fffwVar != null ? fffwVar.b : -1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ffgb
    public final ffgd a() {
        return this.a.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0015, code lost:
    
        if (r8 == r9.b) goto L13;
     */
    @Override // defpackage.ffgb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long b(ffez ffezVar, long j) {
        fffw fffwVar;
        if (this.e) {
            throw new IllegalStateException("closed");
        }
        fffw fffwVar2 = this.c;
        if (fffwVar2 != null) {
            fffw fffwVar3 = this.b.a;
            if (fffwVar2 == fffwVar3) {
                int i = this.d;
                fffwVar3.getClass();
            }
            throw new IllegalStateException("Peek source is invalid because upstream source was used");
        }
        if (!this.a.F(this.f + 1)) {
            return -1L;
        }
        if (this.c == null && (fffwVar = this.b.a) != null) {
            this.c = fffwVar;
            this.d = fffwVar.b;
        }
        ffez ffezVar2 = this.b;
        long jMin = Math.min(8192L, ffezVar2.b - this.f);
        ffezVar2.I(ffezVar, this.f, jMin);
        this.f += jMin;
        return jMin;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ffgb, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.e = true;
    }
}
