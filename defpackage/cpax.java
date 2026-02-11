package defpackage;

import android.content.Context;
import android.provider.Settings;

/* compiled from: PG */
@Deprecated
/* loaded from: classes8.dex */
final class cpax {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static long a(Context context, long j) {
        return (long) (Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f) * j);
    }
}
