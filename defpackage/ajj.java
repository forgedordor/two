package defpackage;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;

/* compiled from: PG */
/* loaded from: classes.dex */
final class ajj {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static long a(PackageInfo packageInfo) {
        return packageInfo.getLongVersionCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static String b(PackageManager packageManager) {
        return packageManager.getModuleInfo("com.android.appsearch", 1).getPackageName();
    }
}
