package defpackage;

import android.content.Context;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class dbgy {
    private static volatile dbgy b;
    public final Context a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private dbgy(Context context) {
        this.a = context;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static dbgy a() {
        dbgy dbgyVar = b;
        if (dbgyVar != null) {
            return dbgyVar;
        }
        throw new IllegalStateException("Not initialized!");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void b(Context context) {
        if (b == null) {
            synchronized (dbgy.class) {
                if (b == null) {
                    b = new dbgy(context);
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final dbgu c() {
        return new dbgx(this.a);
    }
}
