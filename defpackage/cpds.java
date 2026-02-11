package defpackage;

import android.content.Context;
import android.util.TypedValue;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cpds {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static int a(Context context, int i) {
        return b(context, i).data;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static TypedValue b(Context context, int i) {
        TypedValue typedValue = new TypedValue();
        cqaz.k(context.getTheme().resolveAttribute(i, typedValue, true));
        return typedValue;
    }
}
