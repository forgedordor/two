package defpackage;

import android.content.Context;
import android.os.Handler;
import java.util.concurrent.TimeUnit;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ecii {
    public Context a;
    public eooz b;
    public String c;
    public Handler d;
    public final ejxr e = new ejxw(10);
    public final TimeUnit f = TimeUnit.SECONDS;
    public final ejxr g = new ejxw(false);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a() {
        this.c = "com.google.android.gms.permission.INTERNAL_BROADCAST";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(Context context) {
        this.a = context.getApplicationContext();
    }
}
