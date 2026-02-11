package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ResolveInfo;
import android.os.Process;
import android.os.UserManager;
import android.util.Log;
import com.google.android.libraries.directboot.DirectBootHelperService;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dqyw {
    public static final /* synthetic */ int a = 0;
    private static UserManager b = null;
    private static volatile boolean c = false;
    private static boolean d = false;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private dqyw() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static Context a(Context context) {
        return context.isDeviceProtectedStorage() ? context : context.createDeviceProtectedStorageContext();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static ListenableFuture b(final Context context, Callable callable, Executor executor) {
        if (h(context)) {
            return eork.m(callable, executor);
        }
        final SettableFuture settableFutureCreate = SettableFuture.create();
        final AtomicBoolean atomicBoolean = new AtomicBoolean();
        final dqyv dqyvVar = new dqyv(atomicBoolean, context, settableFutureCreate, callable, executor);
        context.registerReceiver(dqyvVar, new IntentFilter("android.intent.action.USER_UNLOCKED"));
        if (!h(context) || !atomicBoolean.compareAndSet(false, true)) {
            settableFutureCreate.b(new Runnable() { // from class: dqyu
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.lang.Runnable
                public final void run() {
                    int i = dqyw.a;
                    if (settableFutureCreate.isCancelled() && atomicBoolean.compareAndSet(false, true)) {
                        dqyw.e(context, dqyvVar);
                    }
                }
            }, eoqg.a);
            return settableFutureCreate;
        }
        e(context, dqyvVar);
        settableFutureCreate.o(eork.m(callable, executor));
        return settableFutureCreate;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static ListenableFuture c(Context context, Runnable runnable) {
        return b(context, Executors.callable(runnable, null), eoqg.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static ListenableFuture d(Context context, Runnable runnable, Executor executor) {
        return b(context, Executors.callable(runnable, null), executor);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void e(Context context, BroadcastReceiver broadcastReceiver) {
        try {
            context.unregisterReceiver(broadcastReceiver);
        } catch (IllegalArgumentException e) {
            Log.w("DirectBootUtils", "Failed to unregister receiver", e);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static synchronized void f() {
        d = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean g(Context context) {
        return !i(context);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean h(Context context) {
        return i(context);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static boolean i(Context context) {
        boolean zJ;
        if (c) {
            return true;
        }
        synchronized (dqyw.class) {
            if (c) {
                return true;
            }
            if (d) {
                List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(new Intent().setClassName(context, DirectBootHelperService.class.getName()), 268435968);
                zJ = false;
                if (listQueryIntentServices != null && !listQueryIntentServices.isEmpty()) {
                    Iterator<ResolveInfo> it = listQueryIntentServices.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            zJ = true;
                            break;
                        }
                        if (it.next().serviceInfo.directBootAware) {
                            Log.w("DirectBootUtils", "Falling back to user manager.");
                            d = false;
                            zJ = j(context);
                            break;
                        }
                    }
                }
            } else {
                zJ = j(context);
            }
            if (zJ) {
                c = true;
            }
            return zJ;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0038, code lost:
    
        r0 = false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean j(Context context) {
        boolean z = true;
        int i = 1;
        while (true) {
            if (i > 2) {
                break;
            }
            if (b == null) {
                b = (UserManager) context.getSystemService(UserManager.class);
            }
            UserManager userManager = b;
            if (userManager == null) {
                return true;
            }
            try {
                if (userManager.isUserUnlocked()) {
                    break;
                }
                if (userManager.isUserRunning(Process.myUserHandle())) {
                    break;
                }
            } catch (NullPointerException e) {
                Log.w("DirectBootUtils", "Failed to check if user is unlocked.", e);
                b = null;
                i++;
            }
        }
        if (z) {
            b = null;
        }
        return z;
    }
}
