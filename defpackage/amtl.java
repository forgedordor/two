package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class amtl extends amup {
    public int a;
    private String b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.amup
    public final amuq a() {
        String str;
        int i = this.a;
        if (i != 0 && (str = this.b) != null) {
            return new amtm(i, str);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == 0) {
            sb.append(" type");
        }
        if (this.b == null) {
            sb.append(" text");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.amup
    public final void b(String str) {
        if (str == null) {
            throw new NullPointerException("Null text");
        }
        this.b = str;
    }
}
