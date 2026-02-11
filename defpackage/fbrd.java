package defpackage;

import java.io.InputStream;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fbrd {
    private final fbra a;
    private final Object b;
    private volatile byte[] c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fbrd(fbra fbraVar, Object obj) {
        this.a = fbraVar;
        this.b = obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static fbra a(fbrb fbrbVar) {
        Object obj = fbrbVar.c;
        return (fbra) (fbra.class.isInstance(obj) ? fbra.class.cast(obj) : null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final InputStream b() {
        return this.a.a(this.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final byte[] c() {
        if (this.c == null) {
            synchronized (this) {
                if (this.c == null) {
                    this.c = fbrg.l(b());
                }
            }
        }
        return this.c;
    }
}
