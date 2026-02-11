package defpackage;

import java.io.Closeable;
import java.io.IOException;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class rzn {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void a(Closeable closeable, boolean z) throws IOException {
        if (!z) {
            closeable.close();
            return;
        }
        try {
            closeable.close();
        } catch (IOException e) {
            rzl.b(e, "Hiding IOException because another is pending");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void b(boolean z) {
        if (!z) {
            throw new IllegalStateException();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void c(Object obj) {
        obj.getClass();
    }
}
