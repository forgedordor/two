package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ergg extends RuntimeException {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ergg(String str) {
        super(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static Object a(ergf ergfVar) {
        try {
            return ergfVar.a();
        } catch (Exception e) {
            throw new ergg(e);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public ergg(String str, Throwable th) {
        super(str, th);
    }

    public ergg(Throwable th) {
        super(th);
    }
}
