package defpackage;

import android.content.Context;
import org.chromium.net.CronetEngine;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ecri {
    private final CronetEngine a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public ecri(CronetEngine cronetEngine) {
        this.a = cronetEngine;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ecro a(Context context, String str, String str2, String str3) {
        return new ecrh(context, str, str2, str3, new ecqy(this.a));
    }
}
