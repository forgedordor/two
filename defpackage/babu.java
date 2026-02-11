package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public abstract class babu {
    private String sz;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void fY(String str) {
        if (i() || str == null) {
            throw new IllegalStateException();
        }
        this.sz = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void g(String str) {
        if (!j(str)) {
            throw new IllegalStateException();
        }
        this.sz = null;
        h();
    }

    protected abstract void h();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected boolean i() {
        return this.sz != null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean j(String str) {
        return str.equals(this.sz);
    }
}
