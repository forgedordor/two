package org.chromium.base;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.ApplicationInfo;
import android.util.ArrayMap;
import dalvik.system.BaseDexClassLoader;
import dalvik.system.PathClassLoader;
import defpackage.ffxu;
import defpackage.ffyj;
import defpackage.ffyr;
import defpackage.ffys;
import defpackage.ffyt;
import defpackage.ffyv;
import j$.util.DesugarCollections;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class BundleUtils {
    public static final ArrayMap a = new ArrayMap();
    private static Boolean b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        DesugarCollections.synchronizedMap(new ArrayMap());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005b A[Catch: all -> 0x00fd, TryCatch #4 {, blocks: (B:15:0x003d, B:17:0x0043, B:18:0x0053, B:20:0x005b, B:22:0x0065, B:25:0x0071, B:23:0x0069), top: B:70:0x003d }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0069 A[Catch: all -> 0x00fd, TryCatch #4 {, blocks: (B:15:0x003d, B:17:0x0043, B:18:0x0053, B:20:0x005b, B:22:0x0065, B:25:0x0071, B:23:0x0069), top: B:70:0x003d }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c3 A[Catch: all -> 0x00d2, TRY_LEAVE, TryCatch #1 {all -> 0x00d2, blocks: (B:30:0x009f, B:32:0x00a7, B:34:0x00af, B:35:0x00b5, B:36:0x00bd, B:38:0x00c3), top: B:65:0x009f }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Context a(String str) {
        ClassLoader classLoader;
        if (!isBundle()) {
            return ffxu.a;
        }
        ffyj ffyjVarA = ffyj.a();
        try {
            Context contextCreateContextForSplit = ffxu.a.createContextForSplit(str);
            ffyjVarA.close();
            ClassLoader parent = contextCreateContextForSplit.getClassLoader().getParent();
            Context context = ffxu.a;
            int i = 1;
            int i2 = 0;
            if (!parent.equals(BundleUtils.class.getClassLoader()) && context != null && !parent.equals(context.getClassLoader())) {
                i2 = 1;
            }
            ArrayMap arrayMap = a;
            synchronized (arrayMap) {
                if (i2 != 0) {
                    if (!arrayMap.containsKey(str)) {
                        arrayMap.put(str, new PathClassLoader(e(str), context.getClassLoader()));
                    }
                    classLoader = (ClassLoader) arrayMap.get(str);
                    if (classLoader != null) {
                        arrayMap.put(str, contextCreateContextForSplit.getClassLoader());
                    } else if (!classLoader.equals(contextCreateContextForSplit.getClassLoader())) {
                        b(contextCreateContextForSplit, classLoader);
                    }
                    i = i2;
                } else {
                    classLoader = (ClassLoader) arrayMap.get(str);
                    if (classLoader != null) {
                    }
                    i = i2;
                }
            }
            String strConcat = "Android.IsolatedSplits.ClassLoaderReplaced.".concat(String.valueOf(str));
            ffyt ffytVar = ffyv.a;
            ReentrantReadWriteLock reentrantReadWriteLock = ffytVar.a;
            reentrantReadWriteLock.readLock().lock();
            try {
                Map map = ffytVar.b;
                ffys ffysVar = (ffys) map.get(strConcat);
                if (ffysVar != null) {
                    if (!ffysVar.a(i)) {
                        ffytVar.c.incrementAndGet();
                    }
                    return contextCreateContextForSplit;
                }
                reentrantReadWriteLock.readLock().unlock();
                reentrantReadWriteLock.writeLock().lock();
                try {
                    ffys ffysVar2 = (ffys) map.get(strConcat);
                    if (ffysVar2 != null) {
                        if (!ffysVar2.a(i)) {
                            ffytVar.c.incrementAndGet();
                        }
                    } else if (map.size() >= 256) {
                        ffytVar.c.incrementAndGet();
                    } else {
                        ffysVar2 = new ffys();
                        map.put(strConcat, ffysVar2);
                        if (!ffysVar2.a(i)) {
                        }
                    }
                    return contextCreateContextForSplit;
                } finally {
                    ffytVar.a.writeLock().unlock();
                }
            } finally {
                ffytVar.a.readLock().unlock();
            }
        } catch (Throwable th) {
            try {
                ffyjVarA.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void b(Context context, ClassLoader classLoader) throws IllegalAccessException, NoSuchFieldException, IllegalArgumentException {
        while (context instanceof ContextWrapper) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        Field declaredField = context.getClass().getDeclaredField("mClassLoader");
        declaredField.setAccessible(true);
        declaredField.set(context, classLoader);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean c(String str) {
        return isBundle() && e(str) != null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static String d(String str, String str2) {
        String strE = e(str2);
        if (strE == null) {
            return null;
        }
        ApplicationInfo applicationInfo = ffxu.a.getApplicationInfo();
        return strE + "!/lib/" + ((String) applicationInfo.getClass().getField("primaryCpuAbi").get(applicationInfo)) + "/" + System.mapLibraryName(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static String e(String str) {
        int iBinarySearch;
        ApplicationInfo applicationInfo = ffxu.a.getApplicationInfo();
        String[] strArr = applicationInfo.splitNames;
        if (strArr != null && (iBinarySearch = Arrays.binarySearch(strArr, str)) >= 0) {
            return applicationInfo.splitSourceDirs[iBinarySearch];
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String getNativeLibraryPath(String str, String str2) {
        ffyj ffyjVarA = ffyj.a();
        try {
            String strFindLibrary = ((BaseDexClassLoader) BundleUtils.class.getClassLoader()).findLibrary(str);
            if (strFindLibrary != null) {
                ffyjVarA.close();
                return strFindLibrary;
            }
            ClassLoader classLoader = ffxu.a.getClassLoader();
            if (classLoader instanceof BaseDexClassLoader) {
                strFindLibrary = ((BaseDexClassLoader) classLoader).findLibrary(str);
            } else if (classLoader instanceof ffyr) {
                throw null;
            }
            if (strFindLibrary != null) {
                ffyjVarA.close();
                return strFindLibrary;
            }
            String strD = d(str, str2);
            ffyjVarA.close();
            return strD;
        } catch (Throwable th) {
            try {
                ffyjVarA.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean isBundle() {
        if (b == null) {
            String[] strArr = ffxu.a.getApplicationInfo().splitNames;
            boolean z = false;
            if (strArr != null && strArr.length > 0) {
                z = true;
            }
            b = Boolean.valueOf(z);
        }
        return b.booleanValue();
    }
}
