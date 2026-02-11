package defpackage;

import java.util.HashSet;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fbrl {
    private static fbrl a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fbrl() {
        new HashSet();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static synchronized void a() {
        if (a == null) {
            a = new fbrl();
        }
    }
}
