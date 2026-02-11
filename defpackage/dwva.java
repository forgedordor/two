package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dwva extends dwwc {
    private String a;
    private int b;
    private int c;
    private byte d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwwc
    public final dwwd a() {
        String str;
        if (this.d == 3 && (str = this.a) != null) {
            return new dwvb(str, this.b, this.c);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" text");
        }
        if ((this.d & 1) == 0) {
            sb.append(" backgroundColor");
        }
        if ((this.d & 2) == 0) {
            sb.append(" textColor");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwwc
    public final void b(int i) {
        this.b = i;
        this.d = (byte) (this.d | 1);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwwc
    public final void c(String str) {
        if (str == null) {
            throw new NullPointerException("Null text");
        }
        this.a = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwwc
    public final void d(int i) {
        this.c = i;
        this.d = (byte) (this.d | 2);
    }
}
