package defpackage;

import android.content.Context;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class czwe {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final String a(Context context, String str) {
        String strConcat = str != null ? ":".concat(str) : "";
        return context.getPackageName() + ":reminder" + strConcat;
    }
}
