package defpackage;

import android.content.Context;
import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dfdr {
    public static final Object a = new Object();
    public static dfdp b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static dfdp a(Context context) {
        dfdp dfdpVar;
        synchronized (a) {
            if (b == null) {
                b(context);
                eyik eyikVar = dfdo.a;
                context.getClass();
                b = new dfdn(context);
            }
            dfdpVar = b;
            dfdpVar.getClass();
        }
        return dfdpVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void b(final Context context) {
        eotp.a = context;
        dfds.a.set(new Supplier() { // from class: dfdq
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Supplier
            public final Object get() {
                return dfdr.a(context);
            }
        });
    }
}
