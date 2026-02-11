package defpackage;

import android.os.Build;
import android.view.View;
import java.lang.reflect.Method;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class zy {
    public static boolean a;
    public static Method b;
    public static final boolean c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        c = Build.VERSION.SDK_INT >= 27;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean a(View view) {
        return view.getLayoutDirection() == 1;
    }
}
