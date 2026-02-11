package defpackage;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.os.StrictMode;
import java.io.BufferedReader;
import java.io.FileReader;
import java.lang.reflect.Method;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dryc {
    public static final ekrg a = ekrg.c("com/google/android/libraries/inputmethod/utils/ProcessUtil");
    private static final drjx b = new drjx();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private dryc() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean a(final Context context) {
        String str = (String) b.a(new ejxr() { // from class: dryb
            /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, INVOKE, MOVE_EXCEPTION] complete} */
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
            /* JADX WARN: Code restructure failed: missing block: B:38:0x00a5, code lost:
            
                if (r0 == null) goto L42;
             */
            @Override // defpackage.ejxr
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object get() {
                Object objInvoke;
                List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
                if (Build.VERSION.SDK_INT >= 28) {
                    return Application.getProcessName();
                }
                if (drxx.a) {
                    try {
                        Method declaredMethod = Class.forName("android.app.ActivityThread", false, dryc.class.getClassLoader()).getDeclaredMethod("currentProcessName", null);
                        declaredMethod.setAccessible(true);
                        objInvoke = declaredMethod.invoke(null, null);
                    } catch (Throwable th) {
                        ((ekrd) ((ekrd) ((ekrd) dryc.a.e()).g(th)).h("com/google/android/libraries/inputmethod/utils/ProcessUtil", "processNameFromActivityThread", (char) 178, "ProcessUtil.java")).q("Unable to check ActivityThread");
                    }
                    String strTrim = objInvoke instanceof String ? (String) objInvoke : null;
                    if (strTrim == null) {
                        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                        try {
                            try {
                                BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/self/cmdline"), 50);
                                try {
                                    String line = bufferedReader.readLine();
                                    strTrim = line != null ? line.trim() : null;
                                    bufferedReader.close();
                                } finally {
                                }
                            } catch (Exception e) {
                                ((ekrd) ((ekrd) ((ekrd) dryc.a.i()).g(e)).h("com/google/android/libraries/inputmethod/utils/ProcessUtil", "processNameFromProc", 155, "ProcessUtil.java")).q("Unable to read /proc/self/cmdline");
                                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                                strTrim = null;
                            }
                        } finally {
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                        }
                    }
                    return strTrim;
                }
                ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
                if (activityManager == null || (runningAppProcesses = activityManager.getRunningAppProcesses()) == null) {
                    return null;
                }
                int iMyPid = Process.myPid();
                for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                    if (runningAppProcessInfo.pid == iMyPid) {
                        return runningAppProcessInfo.processName;
                    }
                }
                return null;
            }
        });
        if (str != null) {
            return str.equals(context.getPackageName());
        }
        ((ekrd) ((ekrd) a.i()).h("com/google/android/libraries/inputmethod/utils/ProcessUtil", "isMainProcess", 54, "ProcessUtil.java")).q("Process name wasn't available. Assuming we're on the main process");
        return true;
    }
}
