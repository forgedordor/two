package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ekcw {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void a(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException("null key in entry: null=".concat(String.valueOf(String.valueOf(obj2))));
        }
        if (obj2 == null) {
            throw new NullPointerException(a.b(obj, "null value in entry: ", "=null"));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static void b(boolean z) {
        ejwl.m(z, "no calls to next() since the last call to remove()");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void c(int i, String str) {
        if (i < 0) {
            throw new IllegalArgumentException(a.f(i, str, " cannot be negative but was: "));
        }
    }
}
