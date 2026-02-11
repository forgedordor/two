package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class esvd extends esvi {
    private boolean a;
    private boolean b;
    private boolean c;
    private byte d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.esvi
    public final esvj a() {
        if (this.d == 7) {
            return new esve(this.a, this.b, this.c);
        }
        StringBuilder sb = new StringBuilder();
        if ((this.d & 1) == 0) {
            sb.append(" enableCelLogsiteMetadata");
        }
        if ((this.d & 2) == 0) {
            sb.append(" enableSafeFormatArgs");
        }
        if ((this.d & 4) == 0) {
            sb.append(" includeSuppressedExceptions");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.esvi
    public final void b(boolean z) {
        this.a = z;
        this.d = (byte) (this.d | 1);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.esvi
    public final void c(boolean z) {
        this.b = z;
        this.d = (byte) (this.d | 2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.esvi
    public final void d(boolean z) {
        this.c = z;
        this.d = (byte) (this.d | 4);
    }
}
