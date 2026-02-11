package defpackage;

import java.io.Serializable;
import java.lang.ref.Reference;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;

/* compiled from: PG */
/* loaded from: classes6.dex */
public abstract class fgmz implements Serializable {
    public static final fgmz a = new fgqo("UTC", "UTC", 0, 0);
    public static Set b = null;
    public static fgqn d = null;
    private static fgqp e = null;
    private static volatile fgmz f = null;
    private static fgph g = null;
    private static Map h = null;
    private static Map i = null;
    private static final long serialVersionUID = 5546345482340108586L;
    public final String c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        fgqp fgqsVar;
        String property;
        fgqn fgqnVar = null;
        try {
            property = System.getProperty("org.joda.time.DateTimeZone.Provider");
        } catch (SecurityException unused) {
        }
        if (property != null) {
            try {
                fgqsVar = (fgqp) Class.forName(property).newInstance();
            } catch (Exception e2) {
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getThreadGroup().uncaughtException(threadCurrentThread, e2);
            }
        } else {
            fgqsVar = null;
        }
        if (fgqsVar == null) {
            try {
                fgqsVar = new fgqs(null);
            } catch (Exception e3) {
                Thread threadCurrentThread2 = Thread.currentThread();
                threadCurrentThread2.getThreadGroup().uncaughtException(threadCurrentThread2, e3);
            }
        }
        if (fgqsVar == null) {
            fgqsVar = new fgqq();
        }
        Set setA = fgqsVar.a();
        if (setA == null || setA.size() == 0) {
            throw new IllegalArgumentException("The provider doesn't have any available ids");
        }
        if (!setA.contains("UTC")) {
            throw new IllegalArgumentException("The provider doesn't support UTC");
        }
        if (!a.equals(fgqsVar.b("UTC"))) {
            throw new IllegalArgumentException("Invalid UTC zone provided");
        }
        e = fgqsVar;
        b = setA;
        try {
            String property2 = System.getProperty("org.joda.time.DateTimeZone.NameProvider");
            if (property2 != null) {
                try {
                    fgqnVar = (fgqn) Class.forName(property2).newInstance();
                } catch (Exception e4) {
                    Thread threadCurrentThread3 = Thread.currentThread();
                    threadCurrentThread3.getThreadGroup().uncaughtException(threadCurrentThread3, e4);
                }
            }
        } catch (SecurityException unused2) {
        }
        if (fgqnVar == null) {
            fgqnVar = new fgqn();
        }
        d = fgqnVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected fgmz(String str) {
        this.c = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String h(int i2) {
        StringBuffer stringBuffer = new StringBuffer();
        if (i2 >= 0) {
            stringBuffer.append('+');
        } else {
            stringBuffer.append('-');
            i2 = -i2;
        }
        int i3 = i2 / 3600000;
        fgqb.c(stringBuffer, i3, 2);
        stringBuffer.append(':');
        int i4 = i2 - (i3 * 3600000);
        int i5 = i4 / 60000;
        fgqb.c(stringBuffer, i5, 2);
        int i6 = i4 - (i5 * 60000);
        if (i6 != 0) {
            int i7 = i6 / 1000;
            stringBuffer.append(':');
            fgqb.c(stringBuffer, i7, 2);
            int i8 = i6 - (i7 * 1000);
            if (i8 != 0) {
                stringBuffer.append('.');
                fgqb.c(stringBuffer, i8, 3);
                return stringBuffer.toString();
            }
        }
        return stringBuffer.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static fgmz i(String str) {
        if (str == null) {
            return j();
        }
        if (!str.equals("UTC")) {
            fgmz fgmzVarB = e.b(str);
            if (fgmzVarB != null) {
                return fgmzVarB;
            }
            if (!str.startsWith("+") && !str.startsWith("-")) {
                throw new IllegalArgumentException(a.a(str, "The datetime zone id '", "' is not recognised"));
            }
            int iN = n(str);
            if (iN != 0) {
                return p(h(iN), iN);
            }
        }
        return a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0090 A[Catch: all -> 0x0096, TRY_ENTER, TryCatch #1 {, blocks: (B:6:0x0007, B:9:0x000c, B:11:0x0014, B:15:0x001c, B:17:0x0022, B:18:0x0027, B:20:0x0033, B:21:0x0036, B:23:0x003c, B:25:0x0044, B:29:0x004f, B:31:0x005b, B:33:0x0063, B:35:0x0073, B:36:0x0076, B:37:0x007f, B:38:0x008c, B:41:0x0090, B:42:0x0092, B:43:0x0094), top: B:52:0x0007 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static fgmz j() {
        fgmz fgmzVarB;
        String property;
        fgmz fgmzVar = f;
        if (fgmzVar != null) {
            return fgmzVar;
        }
        synchronized (fgmz.class) {
            fgmzVarB = f;
            if (fgmzVarB == null) {
                try {
                    property = System.getProperty("user.timezone");
                } catch (IllegalArgumentException unused) {
                } catch (RuntimeException unused2) {
                }
                fgmz fgmzVarI = property != null ? i(property) : null;
                if (fgmzVarI == null) {
                    try {
                        TimeZone timeZone = TimeZone.getDefault();
                        if (timeZone == null) {
                            fgmzVarB = j();
                        } else {
                            String id = timeZone.getID();
                            if (id.equals("UTC")) {
                                fgmzVarB = a;
                            } else {
                                String strO = o(id);
                                fgmzVarB = strO != null ? e.b(strO) : null;
                                if (fgmzVarB == null) {
                                    fgmzVarB = e.b(id);
                                }
                                if (fgmzVarB == null) {
                                    if (strO == null) {
                                        String id2 = timeZone.getID();
                                        if (id2.startsWith("GMT+") || id2.startsWith("GMT-")) {
                                            int iN = n(id2.substring(3));
                                            fgmzVarB = ((long) iN) == 0 ? a : p(h(iN), iN);
                                        }
                                    }
                                    throw new IllegalArgumentException(a.a(id, "The datetime zone id '", "' is not recognised"));
                                }
                            }
                        }
                    } catch (IllegalArgumentException unused3) {
                    }
                    if (fgmzVarB == null) {
                        fgmzVarB = a;
                    }
                    f = fgmzVarB;
                } else {
                    fgmzVarB = fgmzVarI;
                    if (fgmzVarB == null) {
                    }
                    f = fgmzVarB;
                }
            }
        }
        return fgmzVarB;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static int n(String str) {
        String str2;
        fgmx fgmxVar = new fgmx();
        fgph fgphVarQ = q();
        if (fgphVarQ.c != fgmxVar) {
            fgphVarQ = new fgph(fgphVarQ.a, fgphVarQ.b, fgmxVar, fgphVarQ.d);
        }
        fgqd fgqdVar = fgphVarQ.b;
        if (fgqdVar == null) {
            throw new UnsupportedOperationException("Parsing not supported");
        }
        fgpz fgpzVar = new fgpz(fgphVarQ.b(fgphVarQ.c));
        int iC = fgqdVar.c(fgpzVar, str, 0);
        if (iC < 0) {
            iC = ~iC;
        } else if (iC >= str.length()) {
            return -((int) fgpzVar.g(str));
        }
        String string = str.toString();
        int i2 = fgqb.a;
        String strConcat = string.length() <= iC + 35 ? string : string.substring(0, iC + 32).concat("...");
        if (iC <= 0) {
            str2 = "Invalid format: \"" + strConcat + "\"";
        } else if (iC >= string.length()) {
            str2 = "Invalid format: \"" + strConcat + "\" is too short";
        } else {
            str2 = "Invalid format: \"" + strConcat + "\" is malformed at \"" + strConcat.substring(iC) + "\"";
        }
        throw new IllegalArgumentException(str2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static synchronized String o(String str) {
        Map map;
        map = i;
        if (map == null) {
            map = new HashMap();
            map.put("GMT", "UTC");
            map.put("WET", "WET");
            map.put("CET", "CET");
            map.put("MET", "CET");
            map.put("ECT", "CET");
            map.put("EET", "EET");
            map.put("MIT", "Pacific/Apia");
            map.put("HST", "Pacific/Honolulu");
            map.put("AST", "America/Anchorage");
            map.put("PST", "America/Los_Angeles");
            map.put("MST", "America/Denver");
            map.put("PNT", "America/Phoenix");
            map.put("CST", "America/Chicago");
            map.put("EST", "America/New_York");
            map.put("IET", "America/Indiana/Indianapolis");
            map.put("PRT", "America/Puerto_Rico");
            map.put("CNT", "America/St_Johns");
            map.put("AGT", "America/Argentina/Buenos_Aires");
            map.put("BET", "America/Sao_Paulo");
            map.put("ART", "Africa/Cairo");
            map.put("CAT", "Africa/Harare");
            map.put("EAT", "Africa/Addis_Ababa");
            map.put("NET", "Asia/Yerevan");
            map.put("PLT", "Asia/Karachi");
            map.put("IST", "Asia/Kolkata");
            map.put("BST", "Asia/Dhaka");
            map.put("VST", "Asia/Ho_Chi_Minh");
            map.put("CTT", "Asia/Shanghai");
            map.put("JST", "Asia/Tokyo");
            map.put("ACT", "Australia/Darwin");
            map.put("AET", "Australia/Sydney");
            map.put("SST", "Pacific/Guadalcanal");
            map.put("NST", "Pacific/Auckland");
            i = map;
        }
        return (String) map.get(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static synchronized fgmz p(String str, int i2) {
        fgmz fgmzVar;
        if (i2 == 0) {
            return a;
        }
        if (h == null) {
            h = new HashMap();
        }
        Reference reference = (Reference) h.get(str);
        if (reference != null && (fgmzVar = (fgmz) reference.get()) != null) {
            return fgmzVar;
        }
        fgqo fgqoVar = new fgqo(str, null, i2, i2);
        h.put(str, new SoftReference(fgqoVar));
        return fgqoVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static synchronized fgph q() {
        if (g == null) {
            fgpw fgpwVar = new fgpw();
            fgpwVar.u(null, true, 4);
            g = fgpwVar.a();
        }
        return g;
    }

    public abstract int a(long j);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int b(long j) {
        int iA = a(j);
        long j2 = j - iA;
        int iA2 = a(j2);
        if (iA != iA2) {
            if (iA - iA2 < 0 && e(j2) != e(j - iA2)) {
                return iA;
            }
        } else if (iA >= 0) {
            long jF = f(j2);
            if (jF < j2) {
                int iA3 = a(jF);
                if (j2 - jF <= iA3 - iA) {
                    return iA3;
                }
            }
        }
        return iA2;
    }

    public abstract int c(long j);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final long d(long j) {
        long jA = a(j);
        long j2 = j + jA;
        if ((j ^ j2) >= 0 || (j ^ jA) < 0) {
            return j2;
        }
        throw new ArithmeticException("Adding time zone offset caused overflow");
    }

    public abstract long e(long j);

    public abstract boolean equals(Object obj);

    public abstract long f(long j);

    public abstract String g(long j);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int hashCode() {
        return this.c.hashCode() + 57;
    }

    public abstract boolean k();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean l(long j) {
        return a(j) == c(j);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long m(long j, long j2) {
        int iA = a(j2);
        long j3 = j - iA;
        if (a(j3) != iA) {
            int iA2 = a(j);
            long j4 = j - iA2;
            int iA3 = a(j4);
            if (iA2 == iA3 || iA2 >= 0) {
                iA2 = iA3;
                long j5 = iA2;
                j3 = j - j5;
                if ((j ^ j3) < 0 && (j ^ j5) < 0) {
                    throw new ArithmeticException("Subtracting time zone offset caused overflow");
                }
            } else {
                long jE = e(j4);
                if (jE == j4) {
                    jE = Long.MAX_VALUE;
                }
                long j6 = j - iA3;
                long jE2 = e(j6);
                if (jE == (jE2 != j6 ? jE2 : Long.MAX_VALUE)) {
                }
                long j52 = iA2;
                j3 = j - j52;
                if ((j ^ j3) < 0) {
                    throw new ArithmeticException("Subtracting time zone offset caused overflow");
                }
            }
        }
        return j3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected Object writeReplace() {
        return new fgmy(this.c);
    }
}
