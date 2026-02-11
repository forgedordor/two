package defpackage;

import android.app.Activity;
import android.content.Context;
import android.util.ArrayMap;
import android.util.Log;
import androidx.window.extensions.WindowExtensions;
import androidx.window.extensions.WindowExtensionsProvider;
import androidx.window.extensions.embedding.ActivityEmbeddingComponent;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class pru {
    private final pst a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public pru(pst pstVar) {
        this.a = pstVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005f A[Catch: all -> 0x009a, TryCatch #0 {all -> 0x009a, blocks: (B:9:0x0023, B:11:0x002c, B:13:0x0032, B:15:0x003a, B:17:0x0040, B:19:0x0048, B:23:0x0068, B:25:0x0078, B:28:0x0080, B:29:0x0095, B:21:0x005f, B:22:0x0064), top: B:42:0x0023, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0078 A[Catch: all -> 0x009a, TryCatch #0 {all -> 0x009a, blocks: (B:9:0x0023, B:11:0x002c, B:13:0x0032, B:15:0x003a, B:17:0x0040, B:19:0x0048, B:23:0x0068, B:25:0x0078, B:28:0x0080, B:29:0x0095, B:21:0x005f, B:22:0x0064), top: B:42:0x0023, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0080 A[Catch: all -> 0x009a, TryCatch #0 {all -> 0x009a, blocks: (B:9:0x0023, B:11:0x002c, B:13:0x0032, B:15:0x003a, B:17:0x0040, B:19:0x0048, B:23:0x0068, B:25:0x0078, B:28:0x0080, B:29:0x0095, B:21:0x005f, B:22:0x0064), top: B:42:0x0023, outer: #1 }] */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.lang.Object, pst] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final pru a(Context context) {
        ClassLoader classLoader;
        ActivityEmbeddingComponent activityEmbeddingComponentA;
        ClassLoader classLoader2;
        context.getClass();
        fdap fdapVar = pss.a;
        if (pto.a == null) {
            ReentrantLock reentrantLock = pto.b;
            reentrantLock.lock();
            try {
                if (pto.a == null) {
                    Context applicationContext = context.getApplicationContext();
                    applicationContext.getClass();
                    int i = new prh().a;
                    ptg ptgVar = null;
                    try {
                        Integer.valueOf(i).getClass();
                        if (i > 0 && ptf.b() && (classLoader = pst.class.getClassLoader()) != null) {
                            if (!ptf.b() || (classLoader2 = ptg.class.getClassLoader()) == null) {
                                activityEmbeddingComponentA = ptf.a();
                                psk pskVar = new psk();
                                prm prmVar = new prm(classLoader);
                                if (i >= 8) {
                                    new ptu(activityEmbeddingComponentA, pskVar);
                                }
                                if (i >= 6) {
                                    activityEmbeddingComponentA.getClass();
                                    new ReentrantLock();
                                    new ArrayMap();
                                    new prh().a(6);
                                }
                                ptgVar = new ptg(activityEmbeddingComponentA, pskVar, prmVar);
                            } else {
                                prm prmVar2 = new prm(classLoader2);
                                WindowExtensions windowExtensions = WindowExtensionsProvider.getWindowExtensions();
                                windowExtensions.getClass();
                                activityEmbeddingComponentA = new pvz(classLoader2, prmVar2, windowExtensions).a();
                                if (activityEmbeddingComponentA == null) {
                                }
                                psk pskVar2 = new psk();
                                prm prmVar3 = new prm(classLoader);
                                if (i >= 8) {
                                }
                                if (i >= 6) {
                                }
                                ptgVar = new ptg(activityEmbeddingComponentA, pskVar2, prmVar3);
                            }
                        }
                    } catch (Throwable th) {
                        th.toString();
                        Log.d("EmbeddingBackend", "Failed to load embedding extension: ".concat(th.toString()));
                    }
                    if (ptgVar == null) {
                        Log.d("EmbeddingBackend", "No supported embedding extension found");
                    }
                    pto.a = new pto(applicationContext, ptgVar);
                }
            } finally {
                reentrantLock.unlock();
            }
        }
        pto ptoVar = pto.a;
        ptoVar.getClass();
        return new pru(fdapVar.invoke(ptoVar));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean b(Activity activity) {
        activity.getClass();
        return this.a.a(activity);
    }
}
