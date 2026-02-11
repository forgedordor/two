package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dzeh extends dzfr {
    public eosd a;
    public int b;
    public int c;
    public byte d;
    private boolean e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dzfr
    public final dzfs a() {
        if (this.d == 7) {
            return new dzei(this.a, this.b, this.c, this.e);
        }
        StringBuilder sb = new StringBuilder();
        if ((this.d & 1) == 0) {
            sb.append(" primesMetricExecutorPriority");
        }
        if ((this.d & 2) == 0) {
            sb.append(" primesMetricExecutorPoolSize");
        }
        if ((this.d & 4) == 0) {
            sb.append(" enableDeferredTasks");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dzfr
    public final void b() {
        this.e = true;
        this.d = (byte) (this.d | 4);
    }
}
