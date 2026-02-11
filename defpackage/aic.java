package defpackage;

import android.content.Context;
import java.util.concurrent.Executor;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class aic {
    private final Context a;
    private final String b;
    private Executor c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aic(Context context, String str) {
        this.a = context;
        if (str.contains("/")) {
            throw new IllegalArgumentException("Database name cannot contain '/'");
        }
        this.b = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final aid a() {
        if (this.c == null) {
            this.c = aie.a;
        }
        return new aid(this.a, this.b, this.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(Executor executor) {
        lcg.i(executor);
        this.c = executor;
    }
}
