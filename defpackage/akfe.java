package defpackage;

import android.content.Context;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class akfe {
    public final cqtq a;
    private final Context b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public akfe(Context context, cqtp cqtpVar) {
        context.getClass();
        cqtpVar.getClass();
        this.b = context;
        this.a = cqtpVar.a(new akfd());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean a() {
        return kxj.c(this.b, "android.permission.ACCESS_FINE_LOCATION") == 0;
    }
}
