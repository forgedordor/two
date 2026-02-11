package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import androidx.car.app.model.Alert;
import j$.util.function.Predicate$CC;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.util.IllegalFormatException;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Predicate;
import java.util.logging.Level;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dhja {
    public static String a = "CarrierServices";
    private static boolean g;
    private static boolean h;
    private static boolean i;
    private static final ekrg d = ekrg.c("com/google/android/ims/util/log/CarrierServicesLog");
    public static final dhip b = new dhip("");
    private static final String e = dhja.class.getName();
    private static final AtomicReference f = new AtomicReference();
    public static int c = 4;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private dhja() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public static String a(Object obj) {
        return dhiz.UNKNOWN.c(obj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String b(Object obj) {
        if (obj == null) {
            return "null";
        }
        if (Log.isLoggable(a, 3)) {
            return obj.toString();
        }
        return "Redacted-" + obj.toString().length() + "-chars";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public static void c(String str, Object... objArr) {
        n(3, b, null, str, objArr);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void d(dhip dhipVar, String str, Object... objArr) {
        n(3, dhipVar, null, str, objArr);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public static void e(Throwable th, String str, Object... objArr) {
        n(3, b, th, str, objArr);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void f(PrintWriter printWriter) {
        dhjh dhjhVar = (dhjh) f.get();
        if (dhjhVar != null) {
            dhjhVar.a(printWriter);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public static void g(String str, Object... objArr) {
        n(6, b, null, str, objArr);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void h(dhip dhipVar, String str, Object... objArr) {
        n(6, dhipVar, null, str, objArr);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public static void i(Throwable th, String str, Object... objArr) {
        n(6, b, th, str, objArr);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void j(Throwable th, dhip dhipVar, String str, Object... objArr) {
        n(6, dhipVar, th, str, objArr);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public static void k(String str, Object... objArr) {
        n(4, b, null, str, objArr);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void l(dhip dhipVar, String str, Object... objArr) {
        n(4, dhipVar, null, str, objArr);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void m(dhip dhipVar, String str, Object... objArr) {
        Predicate predicate = new Predicate() { // from class: dhio
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Predicate and(Predicate predicate2) {
                return Predicate$CC.$default$and(this, predicate2);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Predicate
            /* renamed from: negate */
            public final /* synthetic */ Predicate mo538negate() {
                return Predicate$CC.$default$negate(this);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Predicate or(Predicate predicate2) {
                return Predicate$CC.$default$or(this, predicate2);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                String str2 = dhja.a;
                return Thread.currentThread().getId() == ((Thread) obj).getId();
            }
        };
        if (((Boolean) dfbu.h.a()).booleanValue()) {
            p(dhipVar, str, objArr);
            Map<Thread, StackTraceElement[]> allStackTraces = Thread.getAllStackTraces();
            for (Thread thread : allStackTraces.keySet()) {
                if (predicate.test(thread)) {
                    p(dhipVar, "Thread: %s, ", thread);
                    StackTraceElement[] stackTraceElementArr = allStackTraces.get(thread);
                    StringBuilder sb = new StringBuilder();
                    for (StackTraceElement stackTraceElement : stackTraceElementArr) {
                        sb.append("at ");
                        sb.append(stackTraceElement);
                        sb.append("\n");
                    }
                    p(dhipVar, "stack: %s", sb.toString());
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void n(int i2, dhip dhipVar, Throwable th, String str, Object... objArr) {
        StackTraceElement stackTraceElement;
        if (Log.isLoggable(a, i2)) {
            StackTraceElement[] stackTrace = new Throwable().fillInStackTrace().getStackTrace();
            int i3 = 1;
            while (true) {
                if (i3 >= stackTrace.length) {
                    stackTraceElement = new StackTraceElement("<unknown>", "<unknown>", "<unknown>", 0);
                    break;
                }
                stackTraceElement = stackTrace[i3];
                String className = stackTraceElement.getClassName();
                if (!className.equals(e) && !className.endsWith("Log")) {
                    break;
                } else {
                    i3++;
                }
            }
            String str2 = (dhipVar == b || dhipVar == null) ? null : dhipVar.a;
            try {
                ekrd ekrdVarA = d.a(i2 != 3 ? i2 != 4 ? i2 != 5 ? (i2 == 6 || i2 == Integer.MAX_VALUE) ? Level.SEVERE : Level.FINEST : Level.WARNING : Level.INFO : Level.FINE);
                ekrdVarA.X(eksq.a, a);
                ekrdVarA.X(cqnc.U, str2);
                ekrdVarA.X(cqnc.P, Long.valueOf(Thread.currentThread().getId()));
                ((ekrd) ((ekrd) ((ekrd) ekrdVarA.h(stackTraceElement.getClassName(), stackTraceElement.getMethodName(), stackTraceElement.getLineNumber(), null)).g(th)).h("com/google/android/ims/util/log/CarrierServicesLog", "logWithFlogger", 510, "third_party/java_src/android_libs/carrierservices/java/com/google/android/ims/util/log/CarrierServicesLog.java")).P(str, objArr);
            } catch (IllegalFormatException e2) {
                ekrg ekrgVar = d;
                ekrd ekrdVar = (ekrd) ekrgVar.i();
                ekrz ekrzVar = eksq.a;
                ekrdVar.X(ekrzVar, a);
                ekrz ekrzVar2 = cqnc.U;
                ekrdVar.X(ekrzVar2, str2);
                ((ekrd) ekrdVar.h(stackTraceElement.getClassName(), stackTraceElement.getMethodName(), stackTraceElement.getLineNumber(), null)).q(str);
                ekrd ekrdVar2 = (ekrd) ekrgVar.i();
                ekrdVar2.X(ekrzVar, a);
                ekrdVar2.X(ekrzVar2, str2);
                ((ekrd) ((ekrd) ekrdVar2.g(e2)).h("com/google/android/ims/util/log/CarrierServicesLog", "logWithFlogger", 527, "third_party/java_src/android_libs/carrierservices/java/com/google/android/ims/util/log/CarrierServicesLog.java")).q("IllegalFormatException while formatting logging.");
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public static void o(String str, Object... objArr) {
        n(2, b, null, str, objArr);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void p(dhip dhipVar, String str, Object... objArr) {
        n(2, dhipVar, null, str, objArr);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public static void q(String str, Object... objArr) {
        n(5, b, null, str, objArr);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void r(dhip dhipVar, String str, Object... objArr) {
        n(5, dhipVar, null, str, objArr);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public static void s(Throwable th, String str, Object... objArr) {
        n(5, b, th, str, objArr);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void t(Throwable th, dhip dhipVar, String str, Object... objArr) {
        n(5, dhipVar, th, str, objArr);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public static void u(String str, Object... objArr) {
        n(Alert.DURATION_SHOW_INDEFINITELY, b, null, str, objArr);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean v() {
        return c <= 3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void w(int i2, int i3, String str, Object... objArr) {
        String str2;
        if (TextUtils.isEmpty((CharSequence) dfbu.j.a())) {
            return;
        }
        switch (i2) {
            case 1:
                str2 = "EVENT_SENT_VIA_EVENT_HUB";
                break;
            case 2:
                str2 = "IMDN_REPORT_PAGER_MSG_QUEUED";
                break;
            case 3:
                str2 = "IMDN_REPORT_PAGER_MSG_SENDING";
                break;
            case 4:
                str2 = "IMDN_REPORT_PAGER_RESPONSE_RECEIVED";
                break;
            case 5:
                str2 = "IMDN_REPORT_PAGER_MSG_CREATED";
                break;
            case 6:
                str2 = "IMDN_REPORT_PAGER_MSG_RECEIVED";
                break;
            case 7:
                str2 = "INTENT_SENT_TO_BUGLE";
                break;
            case 8:
                str2 = "MSRP_CONNECTION_ESTABLISHED";
                break;
            case 9:
                str2 = "MSRP_CONNECTION_DISCONNECTED";
                break;
            case 10:
                str2 = "MSRP_INIT_MSG_QUEUED";
                break;
            case 11:
                str2 = "MSRP_MSG_CANCELLED";
                break;
            case 12:
                str2 = "MSRP_MSG_GENERATED";
                break;
            case 13:
                str2 = "MSRP_MSG_QUEUED";
                break;
            case 14:
                str2 = "MSRP_MSG_RESPONSE_RECEIVED";
                break;
            case 15:
                str2 = "MSRP_MSG_SENDING";
                break;
            case 16:
                str2 = "MSRP_MSG_SENT";
                break;
            case 17:
                str2 = "MSRP_MSG_RECEIVED";
                break;
            case 18:
                str2 = "MSRP_REQUEST_RECEIVED";
                break;
            case 19:
                str2 = "MSRP_RESPONSE_RECEIVED";
                break;
            case 20:
                str2 = "MSRP_RESPONSE_SENT";
                break;
            case 21:
                str2 = "SIP_CONNECTION_ESTABLISHED";
                break;
            case 22:
                str2 = "SIP_CONNECTION_DISCONNECTED";
                break;
            case 23:
                str2 = "SIP_INVITE_CREATED";
                break;
            case 24:
                str2 = "SIP_INVITE_SENDING";
                break;
            case 25:
                str2 = "SIP_MSG_RECEIVED";
                break;
            case 26:
                str2 = "SIP_MSG_SENT";
                break;
            default:
                str2 = "SIP_RESPONSE_RECEIVED";
                break;
        }
        n(i3, new dhip("BSS_EVENT:".concat(str2)), null, str, objArr);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static byte[] x(byte[] bArr, int i2) {
        int length = bArr.length;
        if (length <= i2) {
            return bArr;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i3 = length - i2;
        byteArrayOutputStream.write(String.format(Locale.US, "*** Initial %d bytes truncated ***\n", Integer.valueOf(i3)).getBytes(StandardCharsets.UTF_8));
        byteArrayOutputStream.write(bArr, i3, i2);
        return byteArrayOutputStream.toByteArray();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:69:0x00e7 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b7 A[Catch: all -> 0x0165, TryCatch #2 {all -> 0x0165, blocks: (B:3:0x0003, B:6:0x0015, B:8:0x001f, B:9:0x0023, B:12:0x0042, B:14:0x0050, B:28:0x0091, B:30:0x00b7, B:34:0x00c7, B:38:0x00e1, B:40:0x00e9, B:43:0x00f3, B:44:0x00fb, B:46:0x0107, B:48:0x0131, B:47:0x012c, B:51:0x0141, B:37:0x00d8, B:18:0x0063, B:20:0x0071, B:24:0x0089, B:23:0x0081), top: B:73:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00d8 A[Catch: all -> 0x0165, TryCatch #2 {all -> 0x0165, blocks: (B:3:0x0003, B:6:0x0015, B:8:0x001f, B:9:0x0023, B:12:0x0042, B:14:0x0050, B:28:0x0091, B:30:0x00b7, B:34:0x00c7, B:38:0x00e1, B:40:0x00e9, B:43:0x00f3, B:44:0x00fb, B:46:0x0107, B:48:0x0131, B:47:0x012c, B:51:0x0141, B:37:0x00d8, B:18:0x0063, B:20:0x0071, B:24:0x0089, B:23:0x0081), top: B:73:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00e9 A[Catch: all -> 0x0165, TryCatch #2 {all -> 0x0165, blocks: (B:3:0x0003, B:6:0x0015, B:8:0x001f, B:9:0x0023, B:12:0x0042, B:14:0x0050, B:28:0x0091, B:30:0x00b7, B:34:0x00c7, B:38:0x00e1, B:40:0x00e9, B:43:0x00f3, B:44:0x00fb, B:46:0x0107, B:48:0x0131, B:47:0x012c, B:51:0x0141, B:37:0x00d8, B:18:0x0063, B:20:0x0071, B:24:0x0089, B:23:0x0081), top: B:73:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0141 A[Catch: all -> 0x0165, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x0165, blocks: (B:3:0x0003, B:6:0x0015, B:8:0x001f, B:9:0x0023, B:12:0x0042, B:14:0x0050, B:28:0x0091, B:30:0x00b7, B:34:0x00c7, B:38:0x00e1, B:40:0x00e9, B:43:0x00f3, B:44:0x00fb, B:46:0x0107, B:48:0x0131, B:47:0x012c, B:51:0x0141, B:37:0x00d8, B:18:0x0063, B:20:0x0071, B:24:0x0089, B:23:0x0081), top: B:73:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0155 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r11v11, types: [dhjh] */
    /* JADX WARN: Type inference failed for: r11v7, types: [dhjh] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [dhjh] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [dhjh] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void y(Context context) throws Throwable {
        boolean z;
        Closeable dhjgVar;
        ?? r1 = null;
        try {
            String packageName = context.getPackageName();
            boolean z2 = true;
            a = true != packageName.contains("ims") ? "BugleRcsEngine" : "CarrierServices";
            if (packageName.contains("tycho")) {
                a = "VoiceLibrary";
            }
            dbhd dbhdVar = dfbu.a;
            boolean zBooleanValue = ((Boolean) dbhdVar.a()).booleanValue();
            boolean z3 = h;
            dbhd dbhdVar2 = dfbu.b;
            String str = "VERBOSE";
            if (z3 == ((Boolean) dbhdVar2.a()).booleanValue() && g == ((Boolean) dbhdVar.a()).booleanValue() && i == ((Boolean) dfbu.e.a()).booleanValue()) {
                z = true;
                g = ((Boolean) dbhdVar.a()).booleanValue();
                h = ((Boolean) dbhdVar2.a()).booleanValue();
                if (!((Boolean) dfbu.e.a()).booleanValue()) {
                }
                i = z2;
                if (!((Boolean) dfbu.h.a()).booleanValue()) {
                }
                c = z(str);
                if (zBooleanValue) {
                }
                r1 = context;
                if (r1 == null) {
                }
            } else {
                dbhd dbhdVar3 = dfbu.h;
                try {
                    if (((Boolean) dbhdVar3.a()).booleanValue()) {
                        if (c == z(((Boolean) dbhdVar3.a()).booleanValue() ? "VERBOSE" : (String) dfbu.f.a())) {
                            z = true;
                            g = ((Boolean) dbhdVar.a()).booleanValue();
                            h = ((Boolean) dbhdVar2.a()).booleanValue();
                            if (!((Boolean) dfbu.e.a()).booleanValue() && !((Boolean) dfbu.h.a()).booleanValue()) {
                                z2 = false;
                            }
                            i = z2;
                            if (!((Boolean) dfbu.h.a()).booleanValue()) {
                                str = (String) dfbu.f.a();
                            }
                            c = z(str);
                            if (zBooleanValue) {
                                AtomicReference atomicReference = f;
                                if (atomicReference.get() != null && z) {
                                    Log.d(a, "log_saver already enabled");
                                    if (r1 == null) {
                                        try {
                                            r1.close();
                                            return;
                                        } catch (IOException e2) {
                                            Log.e(a, "priorLogSaver.close: ", e2);
                                            return;
                                        }
                                    }
                                    return;
                                }
                                if (((Boolean) dbhdVar2.a()).booleanValue()) {
                                    int iIntValue = ((Integer) dfbu.c.a()).intValue();
                                    int iIntValue2 = ((Integer) dfbu.d.a()).intValue();
                                    Log.i("LogSaver", "LogSaver new instance with filename: carrier_services");
                                    dhjgVar = new dhje(context, iIntValue, iIntValue2);
                                } else {
                                    dhjgVar = new dhjg();
                                }
                                ?? r11 = (dhjh) atomicReference.getAndSet(dhjgVar);
                                dbhe.b(a, "log_saver_enabled", new Object[0]);
                                context = r11;
                            } else {
                                ?? r112 = (dhjh) f.getAndSet(null);
                                dbhe.b(a, "log_saver_disabled", new Object[0]);
                                context = r112;
                            }
                            r1 = context;
                            if (r1 == null) {
                            }
                        }
                    }
                    if (zBooleanValue) {
                    }
                    r1 = context;
                    if (r1 == null) {
                    }
                } catch (Throwable th) {
                    r1 = context;
                    th = th;
                }
                z = false;
                g = ((Boolean) dbhdVar.a()).booleanValue();
                h = ((Boolean) dbhdVar2.a()).booleanValue();
                if (!((Boolean) dfbu.e.a()).booleanValue()) {
                    z2 = false;
                }
                i = z2;
                if (!((Boolean) dfbu.h.a()).booleanValue()) {
                }
                c = z(str);
            }
        } catch (Throwable th2) {
            th = th2;
        }
        if (r1 != null) {
            try {
                r1.close();
            } catch (IOException e3) {
                Log.e(a, "priorLogSaver.close: ", e3);
            }
        }
        throw th;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static int z(String str) {
        char c2;
        if (str == null) {
            return 4;
        }
        switch (str.hashCode()) {
            case 2251950:
                if (!str.equals("INFO")) {
                    c2 = 65535;
                    break;
                } else {
                    c2 = 1;
                    break;
                }
            case 2656902:
                if (str.equals("WARN")) {
                    c2 = 2;
                    break;
                }
                break;
            case 64921139:
                if (str.equals("DEBUG")) {
                    c2 = 0;
                    break;
                }
                break;
            case 66247144:
                if (str.equals("ERROR")) {
                    c2 = 3;
                    break;
                }
                break;
            case 1069090146:
                if (str.equals("VERBOSE")) {
                    c2 = 4;
                    break;
                }
                break;
        }
        if (c2 == 0) {
            return 3;
        }
        if (c2 == 2) {
            return 5;
        }
        if (c2 != 3) {
            return c2 != 4 ? 4 : 2;
        }
        return 6;
    }
}
