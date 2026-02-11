package defpackage;

import android.os.Build;
import android.os.Trace;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class exf {
    public static final /* synthetic */ int a = 0;
    private static final hpt b = new hsg(new fdae() { // from class: exd
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.fdae
        public final Object invoke() {
            int i = exf.a;
            return null;
        }
    });
    private static Boolean c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:10:0x003c A[Catch: RejectedExecutionException -> 0x008b, TryCatch #0 {RejectedExecutionException -> 0x008b, blocks: (B:8:0x0036, B:14:0x0043, B:16:0x0053, B:21:0x005e, B:23:0x0073, B:26:0x0086, B:25:0x0077, B:18:0x0059, B:10:0x003c), top: B:32:0x0036 }] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(final String str, final jyq jyqVar, final kbi kbiVar, hml hmlVar, int i) {
        Executor executor = (Executor) hmlVar.e(b);
        if (executor == null || !c(str.length())) {
            hmlVar.v(1255082759);
            ((hmw) hmlVar).ab();
            return;
        }
        hmlVar.v(1254323569);
        final kji kjiVar = (kji) hmlVar.e(jmh.j);
        final kio kioVar = (kio) hmlVar.e(jmh.e);
        if (((i & 112) ^ 48) > 32) {
            try {
                if (!hmlVar.D(jyqVar)) {
                    boolean z = (i & 48) == 32;
                    boolean zB = z | hmlVar.B(kjiVar.ordinal()) | ((((i & 14) ^ 6) > 4 && hmlVar.D(str)) || (i & 6) == 4) | hmlVar.D(kioVar) | hmlVar.F(kbiVar);
                    Object objS = ((hmw) hmlVar).S();
                    if (zB || objS == hmk.a) {
                        Runnable runnable = new Runnable() { // from class: exe
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i2 = exf.a;
                                Trace.beginSection("BackgroundTextMeasurement");
                                jyq jyqVar2 = jyqVar;
                                String str2 = str;
                                kbi kbiVar2 = kbiVar;
                                kio kioVar2 = kioVar;
                                try {
                                    jyq jyqVarB = jyr.b(jyqVar2, kjiVar);
                                    fcvo fcvoVar = fcvo.a;
                                    new kfz(str2, jyqVarB, fcvoVar, fcvoVar, kbiVar2, kioVar2).a();
                                } finally {
                                    Trace.endSection();
                                }
                            }
                        };
                        ((hmw) hmlVar).af(runnable);
                        objS = runnable;
                    }
                    executor.execute((Runnable) objS);
                }
            } catch (RejectedExecutionException unused) {
            }
        }
        ((hmw) hmlVar).ab();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:10:0x003c A[Catch: RejectedExecutionException -> 0x0091, TryCatch #0 {RejectedExecutionException -> 0x0091, blocks: (B:8:0x0036, B:14:0x0043, B:16:0x0058, B:21:0x0063, B:23:0x0078, B:26:0x008c, B:25:0x007c, B:18:0x005e, B:10:0x003c), top: B:32:0x0036 }] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(final juo juoVar, final jyq jyqVar, final kbi kbiVar, final List list, hml hmlVar, int i) {
        Executor executor = (Executor) hmlVar.e(b);
        if (executor == null || !c(juoVar.a())) {
            hmlVar.v(-517921801);
            ((hmw) hmlVar).ab();
            return;
        }
        hmlVar.v(-518712704);
        final kji kjiVar = (kji) hmlVar.e(jmh.j);
        final kio kioVar = (kio) hmlVar.e(jmh.e);
        if (((i & 112) ^ 48) > 32) {
            try {
                if (!hmlVar.D(jyqVar)) {
                    boolean z = (i & 48) == 32;
                    boolean zB = z | hmlVar.B(kjiVar.ordinal()) | hmlVar.F(list) | ((((i & 14) ^ 6) > 4 && hmlVar.D(juoVar)) || (i & 6) == 4) | hmlVar.D(kioVar) | hmlVar.F(kbiVar);
                    Object objS = ((hmw) hmlVar).S();
                    if (zB || objS == hmk.a) {
                        Runnable runnable = new Runnable() { // from class: exc
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i2 = exf.a;
                                Trace.beginSection("BackgroundTextMeasurement");
                                kio kioVar2 = kioVar;
                                jyq jyqVar2 = jyqVar;
                                juo juoVar2 = juoVar;
                                kbi kbiVar2 = kbiVar;
                                try {
                                    jyq jyqVarB = jyr.b(jyqVar2, kjiVar);
                                    List list2 = list;
                                    if (list2 == null) {
                                        list2 = fcvo.a;
                                    }
                                    new jvf(juoVar2, jyqVarB, list2, kioVar2, kbiVar2).a();
                                } finally {
                                    Trace.endSection();
                                }
                            }
                        };
                        ((hmw) hmlVar).af(runnable);
                        objS = runnable;
                    }
                    executor.execute((Runnable) objS);
                }
            } catch (RejectedExecutionException unused) {
            }
        }
        ((hmw) hmlVar).ab();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean c(int i) {
        if (Build.VERSION.SDK_INT >= 28 && i >= 8 && i < 1000) {
            if (c == null) {
                c = Boolean.valueOf(Runtime.getRuntime().availableProcessors() >= 4);
            }
            Boolean bool = c;
            bool.getClass();
            if (bool.booleanValue()) {
                return true;
            }
        }
        return false;
    }
}
