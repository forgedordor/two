package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class amxj extends amxn {
    private long a;
    private long b;
    private boolean c;
    private byte d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.amxn
    public final amxo a() {
        if (this.d == 7) {
            return new amxk(this.a, this.b, this.c);
        }
        StringBuilder sb = new StringBuilder();
        if ((this.d & 1) == 0) {
            sb.append(" bytesTransferred");
        }
        if ((this.d & 2) == 0) {
            sb.append(" totalBytesInFile");
        }
        if ((this.d & 4) == 0) {
            sb.append(" isFinished");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.amxn
    public final void b(long j) {
        this.a = j;
        this.d = (byte) (this.d | 1);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.amxn
    public final void c(boolean z) {
        this.c = z;
        this.d = (byte) (this.d | 4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.amxn
    public final void d(long j) {
        this.b = j;
        this.d = (byte) (this.d | 2);
    }
}
