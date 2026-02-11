package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ecno {
    private final StringBuilder a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ecno(String str) {
        StringBuilder sb = new StringBuilder();
        this.a = sb;
        sb.append("CREATE TEMP TRIGGER ");
        sb.append(str);
        sb.append(" ");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ecnp a() {
        return new ecnp(this.a.toString());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(int i) {
        this.a.append(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(String str) {
        this.a.append(str);
    }
}
