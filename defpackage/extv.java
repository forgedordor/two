package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public abstract class extv implements Comparable {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static int c(byte b) {
        return (b >> 5) & 7;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final extv g(Class cls) throws extu {
        if (cls.isInstance(this)) {
            return (extv) cls.cast(this);
        }
        throw new extu("Expected a " + cls.getName() + " value, but got " + getClass().getName());
    }

    protected abstract int a();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected int b() {
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final exto d() {
        return (exto) g(exto.class);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final extq e() {
        return (extq) g(extq.class);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final exts f() {
        return (exts) g(exts.class);
    }
}
