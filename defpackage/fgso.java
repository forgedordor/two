package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fgso extends fgsu {
    private final StringBuilder a = new StringBuilder();
    private String b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fgso() {
        this.h = 4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void e() {
        String str = this.b;
        if (str != null) {
            this.a.append(str);
            this.b = null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgsu
    public final void a() {
        r(this.a);
        this.b = null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final String b() {
        String str = this.b;
        return str != null ? str : this.a.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void c(char c) {
        e();
        this.a.append(c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void d(String str) {
        e();
        StringBuilder sb = this.a;
        if (sb.length() == 0) {
            this.b = str;
        } else {
            sb.append(str);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "<!--" + b() + "-->";
    }
}
