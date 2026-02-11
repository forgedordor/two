package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dwuy extends dwwa {
    public dwvz a;
    private String b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwwa
    public final dwwb a() {
        if (this.b != null && this.a != null) {
            return new dwuz(this.b, this.a);
        }
        StringBuilder sb = new StringBuilder();
        if (this.b == null) {
            sb.append(" jsonSource");
        }
        if (this.a == null) {
            sb.append(" stackCard");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwwa
    public final void b(String str) {
        if (str == null) {
            throw new NullPointerException("Null jsonSource");
        }
        this.b = str;
    }
}
