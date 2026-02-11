package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ebny extends ebob {
    protected Integer a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ebny() {
        super("Expires");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ebob
    public final String a() {
        return this.a.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int b() {
        return this.a.intValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ebob
    public final ebmk d() {
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e(int i) {
        if (i < 0) {
            throw new IllegalArgumentException(a.g(i, "bad argument "));
        }
        this.a = Integer.valueOf(i);
    }
}
