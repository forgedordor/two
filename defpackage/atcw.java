package defpackage;

import android.text.TextUtils;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class atcw {
    public static final eksp a = eksp.c("BugleFileTransfer");

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String a(String... strArr) {
        int i = elcz.a;
        return elcw.a.b(TextUtils.join(":", strArr).getBytes()).toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String b(String str) {
        return a.a(str, "\"", "\"");
    }
}
