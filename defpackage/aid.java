package defpackage;

import android.content.Context;
import java.util.concurrent.Executor;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class aid {
    final Context a;
    public final String b;
    final Executor c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aid(Context context, String str, Executor executor) {
        this.a = context;
        this.b = str;
        lcg.i(executor);
        this.c = executor;
    }
}
