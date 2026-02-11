package defpackage;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.LocaleList;
import android.os.Process;
import android.os.UserManager;
import android.text.TextUtils;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class craf {
    public static final boolean a;
    public static final boolean b;
    public static final boolean c;
    public static final boolean d;
    public static final boolean e;
    public static final boolean f;
    public static final boolean g;
    public static final boolean h;
    public static final boolean i;
    public static final boolean j;
    static final AtomicReference n;
    static final AtomicInteger k = new AtomicInteger(0);
    private static final AtomicInteger o = new AtomicInteger(0);
    private static final AtomicInteger p = new AtomicInteger(0);
    private static final AtomicInteger q = new AtomicInteger(0);
    public static final AtomicBoolean l = new AtomicBoolean(false);
    public static final AtomicReference m = new AtomicReference(null);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        int i2 = Build.VERSION.SDK_INT;
        a = i2 >= 27;
        b = i2 >= 28;
        c = i2 >= 29;
        d = i2 >= 30;
        e = i2 >= 31;
        f = i2 >= 33;
        g = i2 == 33;
        h = i2 >= 34;
        i = Build.VERSION.CODENAME.charAt(0) == 'V' || i2 >= 35;
        j = Build.VERSION.CODENAME.charAt(0) == 'B' || i2 >= 36;
        n = new AtomicReference();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:61:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String a(Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        String processName;
        try {
            if (Build.VERSION.SDK_INT >= 28) {
                processName = Application.getProcessName();
                if (ejwk.c(processName)) {
                    throw new IllegalStateException("Application.getProcessName() returned Null or empty string");
                }
            } else {
                try {
                    try {
                        try {
                            processName = (String) Class.forName("android.app.ActivityThread").getMethod("currentProcessName", null).invoke(null, null);
                            if (ejwk.c(processName)) {
                                throw new IllegalStateException("currentProcessName (via reflection) returned Null or empty string");
                            }
                        } catch (IllegalAccessException e2) {
                            e = e2;
                            throw new IllegalStateException("invokeCurrentProcessName", e);
                        } catch (InvocationTargetException e3) {
                            e = e3;
                            throw new IllegalStateException("invokeCurrentProcessName", e);
                        }
                    } catch (NoSuchMethodException e4) {
                        throw new IllegalStateException("getCurrentProcessNameMethod", e4);
                    }
                } catch (ClassNotFoundException e5) {
                    throw new IllegalStateException("getActivityThreadClass", e5);
                }
            }
            if (ejwk.c(processName)) {
                throw new IllegalStateException("getProcessNameFromInProcessData returned null or empty string");
            }
            return processName;
        } catch (RuntimeException e6) {
            k(e6);
            l.set(true);
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            activityManager.getClass();
            runningAppProcesses = activityManager.getRunningAppProcesses();
            if (runningAppProcesses != null) {
                return "";
            }
            int iMyPid = Process.myPid();
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo != null && runningAppProcessInfo.pid == iMyPid) {
                    return runningAppProcessInfo.processName;
                }
            }
            return "";
        } catch (Throwable th) {
            k(th);
            l.set(true);
            ActivityManager activityManager2 = (ActivityManager) context.getSystemService("activity");
            activityManager2.getClass();
            runningAppProcesses = activityManager2.getRunningAppProcesses();
            if (runningAppProcesses != null) {
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String b(PackageManager packageManager) {
        ResolveInfo resolveInfoResolveActivity = packageManager.resolveActivity(new Intent("android.intent.action.VIEW", Uri.parse("http://")), 0);
        if (resolveInfoResolveActivity == null || resolveInfoResolveActivity.activityInfo == null || TextUtils.isEmpty(resolveInfoResolveActivity.activityInfo.packageName)) {
            return null;
        }
        return resolveInfoResolveActivity.activityInfo.packageName;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static Locale c(Context context) {
        LocaleList locales = context.getResources().getConfiguration().getLocales();
        return locales.size() > 0 ? locales.get(0) : Locale.getDefault();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void d(Context context) {
        context.startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:".concat(String.valueOf(context.getPackageName())))));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean e(Activity activity, boolean z) {
        return activity.isInMultiWindowMode() && !z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean f(Context context) {
        AtomicInteger atomicInteger = o;
        if (atomicInteger.get() != 0) {
            return atomicInteger.get() == 1;
        }
        Object systemService = context.getSystemService("activity");
        if (systemService == null) {
            return false;
        }
        boolean zIsLowRamDevice = ((ActivityManager) systemService).isLowRamDevice();
        atomicInteger.set(true != zIsLowRamDevice ? 2 : 1);
        return zIsLowRamDevice;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean g(Context context) {
        AtomicInteger atomicInteger = k;
        int i2 = atomicInteger.get();
        if (i2 != 0) {
            return i2 == 1;
        }
        boolean zEquals = a(context).equals(context.getPackageName());
        atomicInteger.set(true != zEquals ? 2 : 1);
        return zEquals;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean h(Context context) {
        AtomicInteger atomicInteger = q;
        int i2 = atomicInteger.get();
        if (i2 != 0) {
            return i2 == 1;
        }
        boolean zEquals = a(context).equals(context.getPackageName().concat(":rcs"));
        atomicInteger.set(true != zEquals ? 2 : 1);
        return zEquals;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean i(Context context) {
        AtomicInteger atomicInteger = p;
        boolean z = false;
        if (atomicInteger.get() != 0) {
            return atomicInteger.get() == 1;
        }
        if (!"Nexus 10".equals(Build.MODEL)) {
            z = !((Build.VERSION.SDK_INT < 34 || context.checkSelfPermission("android.permission.QUERY_USERS") != 0) ? new cral(context) : new crak(context)).a();
        }
        atomicInteger.set(true != z ? 2 : 1);
        return z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean j(Context context) {
        UserManager userManager = (UserManager) context.getSystemService("user");
        userManager.getClass();
        return !userManager.hasUserRestriction("no_sms");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static void k(Throwable th) {
        AtomicReference atomicReference = m;
        while (!atomicReference.compareAndSet(null, th) && atomicReference.get() == null) {
        }
    }
}
