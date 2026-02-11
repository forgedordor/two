package defpackage;

import android.util.Log;
import java.lang.reflect.Method;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class abst extends absu {
    private final String a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public abst(String str) {
        this.a = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.absu
    public final /* bridge */ /* synthetic */ Object a() {
        Method method = ecek.a;
        String str = this.a;
        boolean zBooleanValue = false;
        try {
            Method method2 = ecek.a;
            if (method2 != null) {
                zBooleanValue = ((Boolean) method2.invoke(null, str, false)).booleanValue();
            }
        } catch (Exception e) {
            Log.e("SystemProperties", "get error", e);
        }
        return Boolean.valueOf(zBooleanValue);
    }
}
