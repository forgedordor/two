package defpackage;

import android.content.Context;
import android.os.Build;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class atdk {
    private final Context a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public atdk(Context context) {
        this.a = context;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static String b(String str) {
        return ejwk.b(str).replace(' ', '_');
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String a() {
        return String.format("%s %s/%s-%s %s/%s", "IM-client/OMA1.0", b(Build.MANUFACTURER), b(Build.MODEL), b(Build.VERSION.RELEASE), b("Goog"), b(cswl.a(this.a).a));
    }
}
