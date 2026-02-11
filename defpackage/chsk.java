package defpackage;

import android.text.TextUtils;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class chsk {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final String a(String str) {
        str.getClass();
        return "~".concat(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ String b(String str, String str2, chpq chpqVar) {
        chpqVar.getClass();
        if (!TextUtils.isEmpty(str2)) {
            str = str2;
        } else if (TextUtils.isEmpty(str)) {
            str = null;
        }
        return (str == null || chpqVar != chpq.PROFILE_PEOPLE_SHARING_SOURCE) ? str : "~".concat(str);
    }
}
