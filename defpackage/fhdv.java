package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fhdv<T> {
    public final fezh a;
    public final Object b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fhdv(fezh fezhVar, Object obj) {
        this.a = fezhVar;
        this.b = obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static fhdv b(Object obj, fezh fezhVar) {
        if (fezhVar.a()) {
            return new fhdv(fezhVar, obj);
        }
        throw new IllegalArgumentException("rawResponse must be successful response");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int a() {
        return this.a.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean c() {
        return this.a.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return this.a.toString();
    }
}
