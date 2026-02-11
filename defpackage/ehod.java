package defpackage;

import java.util.Stack;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ehod {
    private static final ThreadLocal a = new ehob();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void a(Object obj) {
        ((ehoc) ((Stack) a.get()).pop()).a(obj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void b(ehoc ehocVar) {
        ejwl.l(((ehoc) ((Stack) a.get()).pop()) == ehocVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void c(ehoc ehocVar) {
        ((Stack) a.get()).push(ehocVar);
    }
}
