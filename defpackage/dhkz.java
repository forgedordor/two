package defpackage;

import android.os.Looper;
import java.util.Arrays;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dhkz {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void a() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            dhja.u("Cannot be called from the main thread!", new Object[0]);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static List b(String str) {
        return Arrays.asList(str.split("\\s*,\\s*"));
    }
}
