package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fctl {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final Object a(Throwable th) {
        th.getClass();
        return new fctj(th);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void b(Object obj) throws Throwable {
        if (obj instanceof fctj) {
            throw ((fctj) obj).a;
        }
    }
}
