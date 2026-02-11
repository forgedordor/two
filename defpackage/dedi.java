package defpackage;

import android.content.Context;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.dynamite.DynamiteModule;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class dedi {
    private static final Object a;
    private static Method b;
    private static boolean c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        int i = dcdu.c;
        a = new Object();
        b = null;
        c = false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0049 A[Catch: all -> 0x00a5, TRY_LEAVE, TryCatch #2 {, blocks: (B:4:0x0012, B:7:0x0017, B:12:0x0039, B:13:0x003e, B:15:0x0040, B:26:0x008f, B:27:0x0094, B:29:0x0096, B:30:0x00a4, B:18:0x0049, B:20:0x004e, B:23:0x007d, B:10:0x0023), top: B:38:0x0012, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008f A[Catch: all -> 0x00a5, TryCatch #2 {, blocks: (B:4:0x0012, B:7:0x0017, B:12:0x0039, B:13:0x003e, B:15:0x0040, B:26:0x008f, B:27:0x0094, B:29:0x0096, B:30:0x00a4, B:18:0x0049, B:20:0x004e, B:23:0x007d, B:10:0x0023), top: B:38:0x0012, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0096 A[Catch: all -> 0x00a5, TryCatch #2 {, blocks: (B:4:0x0012, B:7:0x0017, B:12:0x0039, B:13:0x003e, B:15:0x0040, B:26:0x008f, B:27:0x0094, B:29:0x0096, B:30:0x00a4, B:18:0x0049, B:20:0x004e, B:23:0x007d, B:10:0x0023), top: B:38:0x0012, inners: #0, #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void a(Context context) throws dcen, dceo {
        Context context2;
        Context contextC;
        dclh.n(context, "Context must not be null");
        dceq.d(context, 11925000);
        long jUptimeMillis = SystemClock.uptimeMillis();
        synchronized (a) {
            Context context3 = null;
            if (!c) {
                try {
                    context2 = DynamiteModule.d(context, DynamiteModule.b, "com.google.android.gms.providerinstaller.dynamite").c;
                } catch (dcvv e) {
                    Log.w("ProviderInstaller", "Failed to load providerinstaller module: ".concat(String.valueOf(e.getMessage())));
                    context2 = null;
                }
                if (context2 != null) {
                    b(context2, "com.google.android.gms.providerinstaller.ProviderInstallerImpl");
                    return;
                }
                boolean z = c;
                contextC = dceq.c(context);
                if (contextC == null) {
                    c = true;
                    if (!z) {
                        try {
                            ddnb.a(contextC.getClassLoader().loadClass("com.google.android.gms.common.security.ProviderInstallerImpl"), "reportRequestStats2", new ddna(Context.class, context), ddmz.a(jUptimeMillis), ddmz.a(SystemClock.uptimeMillis()));
                        } catch (Exception e2) {
                            Log.w("ProviderInstaller", "Failed to report request stats: ".concat(e2.toString()));
                        }
                    }
                    context3 = contextC;
                }
                if (context3 == null) {
                    b(context3, "com.google.android.gms.common.security.ProviderInstallerImpl");
                    return;
                } else {
                    Log.e("ProviderInstaller", "Failed to get remote context");
                    throw new dcen(8);
                }
            }
            boolean z2 = c;
            contextC = dceq.c(context);
            if (contextC == null) {
            }
            if (context3 == null) {
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static void b(Context context, String str) throws IllegalAccessException, dcen, IllegalArgumentException, InvocationTargetException {
        try {
            if (b == null) {
                b = context.getClassLoader().loadClass(str).getMethod("insertProvider", Context.class);
            }
            b.invoke(null, context);
        } catch (Exception e) {
            Throwable cause = e.getCause();
            if (Log.isLoggable("ProviderInstaller", 6)) {
                Log.e("ProviderInstaller", "Failed to install provider: ".concat(String.valueOf(cause == null ? e.toString() : cause.toString())));
            }
            throw new dcen(8);
        }
    }
}
