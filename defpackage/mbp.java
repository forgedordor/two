package defpackage;

import java.util.HashSet;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class mbp {
    private static final HashSet a = new HashSet();
    private static String b = "media3.common";

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static synchronized String a() {
        return b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static synchronized void b(String str) {
        if (a.add(str)) {
            b = b + ", " + str;
        }
    }
}
