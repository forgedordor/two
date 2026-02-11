package defpackage;

import android.os.Build;
import android.os.SystemClock;
import android.os.Trace;
import android.text.TextUtils;
import android.util.Log;
import java.io.Closeable;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.Locale;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eidc {
    public static boolean a;
    static final ecar b;
    public static final WeakHashMap c;
    public static final Deque d;
    public static final Deque e;
    public static final Object f;
    public static final Runnable g;
    public static int h;
    public static int i;
    public static eifn j;
    private static final ekhx k;
    private static ekhx l;
    private static final AtomicReference m;
    private static final eidf n;

    /* compiled from: PG */
    final class a {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static boolean a() {
            return Trace.isEnabled();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        ekhx ekhxVarU = ekhx.u("android.support.v4.app.FragmentViewLifecycleOwner.handleLifecycleEvent", "com.google.android.libraries.logging.logger.transmitters.clearcut", "com.google.android.libraries.performance.primes.transmitter.clearcut", "com.google.android.libraries.performance.primes.metrics.crash.CrashMetricServiceImpl", "com.google.android.libraries.performance.primes.metrics.crash.applicationexit.ApplicationExitMetricServiceImpl");
        k = ekhxVarU;
        l = ekhxVarU;
        a = true;
        m = new AtomicReference(ekon.a);
        b = new ecar("tiktok_systrace");
        c = new WeakHashMap();
        n = new eidf();
        d = new ArrayDeque();
        e = new ArrayDeque();
        f = new Object();
        g = new Runnable() { // from class: eicu
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                Object objRemove = eidc.d.remove();
                if (objRemove == eidc.f) {
                    eidc.e.pop();
                } else {
                    eidc.e.push((eifn) objRemove);
                }
            }
        };
        i = 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static void A() {
        eifn eifnVarD;
        h++;
        if (i == 0) {
            eifi eifiVarB = b();
            if (eifiVarB.c != null || (eifnVarD = d()) == null) {
                return;
            }
            h(eifiVarB, eifnVarD);
            i = h;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static eieh a(eieh eiehVar) {
        if (eiehVar == null || (eiehVar instanceof eifn)) {
            return g((eifn) eiehVar);
        }
        throw new IllegalStateException("RootTrace object can't be casted to Trace, this might be caused by duplicate trace error");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static eifi b() {
        return (eifi) n.get();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static eifn c() {
        return b().c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static eifn d() {
        return (eifn) e.peek();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static eifn e() {
        eifi eifiVarB = b();
        eifn eifnVar = eifiVarB.c;
        return eifnVar != null ? eifnVar : eidu.m(eifiVarB);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static eifn f() {
        eifn eifnVar = j;
        if (eifnVar == null) {
            return null;
        }
        j = null;
        return eifnVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static eifn g(eifn eifnVar) {
        return h(b(), eifnVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static eifn h(eifi eifiVar, eifn eifnVar) {
        return eifiVar.e != null ? x(eifiVar, eifnVar, 2) : x(eifiVar, eifnVar, 4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static eifn i(eifi eifiVar, eifn eifnVar) {
        eifn eifnVar2 = eifiVar.d;
        eifiVar.d = eifnVar;
        return eifnVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static eifp j() {
        A();
        return new eifp() { // from class: eicz
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eifp, java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
                eidc.q();
            }
        };
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static eifp k() {
        eifi eifiVarB = b();
        if (!eifiVarB.a) {
            return new eifp() { // from class: eida
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.eifp, java.io.Closeable, java.lang.AutoCloseable
                public final void close() {
                    boolean z = eidc.a;
                }
            };
        }
        eifp eifpVarM = eifiVarB.c;
        if (eifpVarM == null) {
            eifpVarM = eidu.m(eifiVarB);
        }
        d.add(eifpVarM);
        ecem.e(g);
        return new eifp() { // from class: eidb
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eifp, java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
                eidc.d.add(eidc.f);
                ecem.e(eidc.g);
            }
        };
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static ekhx l() {
        return (ekhx) m.get();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static Closeable m(eifn eifnVar) {
        eifn eifnVar2;
        final eiit eiitVar = b().e;
        if (eiitVar == null) {
            if (eifnVar == eieo.a) {
                return new Closeable() { // from class: eicx
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.io.Closeable, java.lang.AutoCloseable
                    public final void close() {
                        boolean z = eidc.a;
                    }
                };
            }
            final eifn eifnVarG = g(eifnVar);
            return new Closeable() { // from class: eicy
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.io.Closeable, java.lang.AutoCloseable
                public final void close() {
                    eidc.g(eifnVarG);
                }
            };
        }
        ejwl.r(!eiitVar.b || eifnVar == eieo.a || (eifnVar2 = eiitVar.a) == null || (eifnVar2 instanceof eicp) || (eifnVar2 instanceof eidy) || (eifnVar2 instanceof eieo) || (eifnVar2 instanceof eied) || eifnVar2 == eifnVar, "The trace manually propagated should be the same as the one was propagated with automatic trace propagation. Existing trace: %s, new trace: %s", eiitVar.a, eifnVar);
        final int i2 = eiitVar.c;
        if (eifnVar == eieo.a) {
            eiitVar.c = 3;
            g(null);
            return new Closeable() { // from class: eiiq
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.io.Closeable, java.lang.AutoCloseable
                public final void close() {
                    eiitVar.c = i2;
                }
            };
        }
        eiitVar.c = 1;
        final eifn eifnVarG2 = g(eifnVar);
        return new Closeable() { // from class: eiir
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
                eiit eiitVar2 = eiitVar;
                eifi eifiVarB = eidc.b();
                if (eiitVar2.c == 2) {
                    eifiVarB.d = eiitVar2.a;
                }
                int i3 = i2;
                eidc.h(eifiVarB, eifnVarG2);
                eiitVar2.c = i3;
            }
        };
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static String n(String str) {
        return str.length() > 127 ? str.substring(0, 127) : str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a0, code lost:
    
        r9 = r1.c.d;
        r16 = r10;
        r10 = java.lang.Integer.valueOf(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00ae, code lost:
    
        if (r9.containsKey(r10) != false) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00b0, code lost:
    
        r1.c.d.put(r10, new defpackage.eifd(r7, 1073741824));
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00bc, code lost:
    
        if (r15 == null) goto L128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00be, code lost:
    
        r15.c = r1.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00cd, code lost:
    
        if (r15 == null) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00cf, code lost:
    
        r15.c = r1.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00d3, code lost:
    
        r1.d = r7;
        r1.e++;
        r1.b();
     */
    /* JADX WARN: Removed duplicated region for block: B:103:0x02b7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01f3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x025b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static String o(eifn eifnVar) {
        int i2;
        int i3;
        eife eifeVar;
        eifd eifdVar;
        eifc eifcVar;
        int i4;
        String str;
        int i5 = 0;
        int length = 0;
        eifn eifnVarA = eifnVar;
        while (eifnVarA != null) {
            i5++;
            length += eifnVarA.d().length();
            eifnVarA = eifnVarA.a();
            if (eifnVarA != null) {
                length += 4;
            }
        }
        if (i5 > 250) {
            String[] strArr = new String[i5];
            eifn eifnVarA2 = eifnVar;
            for (int i6 = i5 - 1; i6 >= 0; i6--) {
                strArr[i6] = eifnVarA2.d();
                eifnVarA2 = eifnVarA2.a();
            }
            ekgi ekgiVar = new ekgi();
            ekqg ekqgVarListIterator = ekhx.p(strArr).listIterator();
            int i7 = 0;
            while (ekqgVarListIterator.hasNext()) {
                ekgiVar.i(ekqgVarListIterator.next(), Integer.valueOf(i7));
                i7++;
            }
            ekgp ekgpVarC = ekgiVar.c();
            int i8 = ((ekoj) ekgpVarC).d;
            int i9 = i5 >> 2;
            int i10 = 1;
            if (i8 > i9) {
                eifeVar = null;
                str = "";
                if (eifeVar != null) {
                    int i11 = eifeVar.a;
                    String strConcat = i11 > 0 ? String.valueOf(TextUtils.join(" -> ", Arrays.copyOf(strArr, i11))).concat(" -> ") : "";
                    int i12 = eifeVar.b;
                    int i13 = eifeVar.c;
                    int i14 = ((i12 - i11) * i13) + i11;
                    str = String.format(Locale.US, "%s{%s}x%d%s", strConcat, TextUtils.join(" -> ", Arrays.copyOfRange(strArr, i11, i12)), Integer.valueOf(i13), i14 < i5 ? " -> ".concat(String.valueOf(TextUtils.join(" -> ", Arrays.copyOfRange(strArr, i14, i5)))) : "");
                }
                if (!str.isEmpty()) {
                    return str;
                }
            } else {
                int i15 = i5 + 1;
                int[] iArr = new int[i15];
                for (int i16 = 0; i16 < i5; i16++) {
                    iArr[i16] = ((Integer) ekgpVarC.get(strArr[i16])).intValue();
                }
                iArr[i5] = i8;
                eiff eiffVar = new eiff(iArr);
                int i17 = 0;
                while (true) {
                    int i18 = -1;
                    if (i17 >= i15) {
                        break;
                    }
                    eiffVar.f += i10;
                    int[] iArr2 = eiffVar.a;
                    int i19 = iArr2[i17];
                    while (true) {
                        eifd eifdVar2 = null;
                        while (true) {
                            if (eiffVar.f <= 0) {
                                i4 = i10;
                                break;
                            }
                            if (eiffVar.e == 0) {
                                break;
                            }
                            i4 = i10;
                            int i20 = ((eifd) eiffVar.c.d.get(Integer.valueOf(iArr2[eiffVar.d]))).a;
                            int i21 = eiffVar.e;
                            if (iArr2[i20 + i21] == i19) {
                                if (eifdVar2 != null) {
                                    eifdVar2.c = eiffVar.c;
                                }
                                eiffVar.e = i21 + 1;
                                eiffVar.b();
                            } else {
                                eifd eifdVar3 = (eifd) eiffVar.c.d.get(Integer.valueOf(iArr2[eiffVar.d]));
                                int i22 = i18;
                                eifd eifdVar4 = new eifd(eifdVar3.a, (eiffVar.e + r0) - 1);
                                eiffVar.c.d.put(Integer.valueOf(iArr2[eiffVar.d]), eifdVar4);
                                Map map = eifdVar4.d;
                                int i23 = eifdVar4.b + 1;
                                map.put(Integer.valueOf(iArr2[i23]), eifdVar3);
                                eifdVar3.a = i23;
                                if (eifdVar2 != null) {
                                    eifdVar2.c = eifdVar4;
                                }
                                map.put(Integer.valueOf(i19), new eifd(i17, 1073741824));
                                eiffVar.f--;
                                eiffVar.a();
                                eifdVar2 = eifdVar4;
                                i10 = i4;
                                i18 = i22;
                            }
                        }
                        eiffVar.f += i18;
                        eiffVar.a();
                        i10 = i4;
                    }
                    i17++;
                    i10 = i4;
                }
                int i24 = i10;
                ArrayDeque arrayDeque = new ArrayDeque();
                eifd eifdVar5 = eiffVar.b;
                eifc eifcVar2 = new eifc(eifdVar5, 0, -1, -1);
                arrayDeque.push(eifcVar2);
                while (!arrayDeque.isEmpty()) {
                    eifc eifcVar3 = (eifc) arrayDeque.pop();
                    for (eifd eifdVar6 : eifcVar3.d.d.values()) {
                        int i25 = eifcVar3.b;
                        int i26 = eifcVar3.c;
                        int i27 = eifdVar6.a;
                        int i28 = eifdVar6.b;
                        if (eiffVar.c(i25, i26, i27, i28)) {
                            eifdVar = eifdVar5;
                        } else {
                            if (eifdVar6.d.isEmpty()) {
                                int i29 = eifdVar6.a;
                                eifdVar = eifdVar5;
                                if (eiffVar.c(i25, i26, i29, (i29 + i26) - i25)) {
                                }
                                if (eifcVar2.a < eifcVar.a) {
                                    eifcVar2 = eifcVar;
                                }
                                arrayDeque.push(eifcVar);
                                eifdVar5 = eifdVar;
                                i24 = 1;
                            } else {
                                eifdVar = eifdVar5;
                            }
                            eifcVar = new eifc(eifdVar6, i24, eifdVar6.a, i28);
                            if (eifcVar2.a < eifcVar.a) {
                            }
                            arrayDeque.push(eifcVar);
                            eifdVar5 = eifdVar;
                            i24 = 1;
                        }
                        eifcVar = new eifc(eifdVar6, eifcVar3.a + i24, i25, i26);
                        if (eifcVar2.a < eifcVar.a) {
                        }
                        arrayDeque.push(eifcVar);
                        eifdVar5 = eifdVar;
                        i24 = 1;
                    }
                    i24 = 1;
                }
                int[] iArr3 = eiffVar.a;
                int iMin = Math.min(iArr3.length, eifcVar2.c + 1);
                eifd eifdVar7 = eifdVar5;
                int i30 = 0;
                loop9: while (true) {
                    i2 = eifcVar2.b;
                    i3 = iMin - i2;
                    eifdVar7 = (eifd) eifdVar7.d.get(Integer.valueOf(iArr3[(i30 % i3) + i2]));
                    if (eifdVar7 == null) {
                        break;
                    }
                    for (int i31 = eifdVar7.a; i31 < eifdVar7.b + 1 && i31 < iArr3.length; i31++) {
                        if (iArr3[(i30 % i3) + i2] != iArr3[i31]) {
                            break loop9;
                        }
                        i30++;
                    }
                }
                eife eifeVar2 = new eife(i2, iMin, i30 / i3);
                if (eifeVar2.c * (eifeVar2.b - eifeVar2.a) >= i9) {
                    eifeVar = eifeVar2;
                }
                str = "";
                if (eifeVar != null) {
                }
                if (!str.isEmpty()) {
                }
            }
        }
        char[] cArr = new char[length];
        eifn eifnVarA3 = eifnVar;
        while (eifnVarA3 != null) {
            String strD = eifnVarA3.d();
            length -= strD.length();
            strD.getChars(0, strD.length(), cArr, length);
            eifnVarA3 = eifnVarA3.a();
            if (eifnVarA3 != null) {
                length -= 4;
                " -> ".getChars(0, 4, cArr, length);
            }
        }
        return new String(cArr);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static void p(eifn eifnVar) {
        eifi eifiVarB = b();
        eifn eifnVar2 = eifiVarB.c;
        if (eifnVar2 == null) {
            throw new eidd("Tried to end [" + eifnVar.d() + "], but no trace was active. This is caused by mismatched or missing calls to beginSpan.");
        }
        if (eifnVar == eifnVar2) {
            h(eifiVarB, eifnVar2.a());
            return;
        }
        throw new eide("Tried to end span " + eifnVar.d() + ", but that span is not the current span. The current span is " + eifnVar2.d() + ".");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void q() {
        int i2 = h;
        int i3 = i2 - 1;
        h = i3;
        if (i3 < 0) {
            throw new IllegalStateException("More calls to pause than to resume");
        }
        if (i == i2) {
            ejwl.m(!e.isEmpty(), "current async trace should not be null");
            g(null);
            i = 0;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void r() {
        j = c();
        ecem.e(new Runnable() { // from class: eicv
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                eidc.j = null;
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static void s() {
        eifn eifnVarD;
        h++;
        if (i == 0) {
            eifi eifiVarB = b();
            if (eifiVarB.c != null || (eifnVarD = d()) == null) {
                return;
            }
            h(eifiVarB, eifnVarD);
            i = h;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static void t(ekhx ekhxVar) {
        ekhv ekhvVar = new ekhv();
        ekhvVar.j(ekhxVar);
        ekhvVar.j(k);
        l = ekhvVar.g();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static boolean u(Throwable th) {
        if (l.isEmpty()) {
            return false;
        }
        for (StackTraceElement stackTraceElement : th.getStackTrace()) {
            ekqg ekqgVarListIterator = l.listIterator();
            while (ekqgVarListIterator.hasNext()) {
                if (stackTraceElement.toString().startsWith((String) ekqgVarListIterator.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean v() {
        eifn eifnVarC = c();
        return (eifnVarC == null || eifnVarC == eieo.a) ? false : true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean w() {
        eifn eifnVarD = d();
        if (eifnVarD == null) {
            return false;
        }
        if ((eifnVarD instanceof eicp) && !((eicp) eifnVarD).h()) {
            return false;
        }
        s();
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ab A[PHI: r8
      0x00ab: PHI (r8v2 eifn) = (r8v4 eifn), (r8v0 eifn) binds: [B:65:0x00a9, B:60:0x009f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static eifn x(eifi eifiVar, eifn eifnVar, int i2) {
        eifn eifnVar2;
        eifn eifnVar3;
        eifn eifnVar4;
        eifn eifnVar5 = eifiVar.c;
        if (eifnVar5 != eifnVar || (i2 != 2 && i2 != 4 && eifnVar5 != null)) {
            if (eifnVar5 == null) {
                eifiVar.b = Build.VERSION.SDK_INT >= 29 ? a.a() : ecat.b(b);
            }
            eiit eiitVar = eifiVar.e;
            if (eifiVar.b) {
                if (eiitVar != null) {
                    int i3 = i2 - 1;
                    if (i3 == 0) {
                        eifnVar3 = eifnVar;
                        eifnVar4 = null;
                    } else if (i3 != 2) {
                        eifnVar3 = eifnVar;
                        eifnVar4 = eifnVar5;
                    } else {
                        eifnVar4 = eifnVar5;
                        eifnVar3 = null;
                    }
                    if (eifnVar4 != null) {
                        if (eifnVar3 != null) {
                            if (eifnVar4.a() == eifnVar3 && !eiitVar.d(eifnVar4)) {
                                Trace.endSection();
                            } else if (eifnVar4 == eifnVar3.a() && !eiitVar.d(eifnVar3)) {
                                eiit.a(eifnVar3);
                            }
                        }
                        eiitVar.c(eifnVar4);
                        if (eifnVar3 != null) {
                        }
                    } else if (eifnVar3 != null) {
                        eiitVar.b(eifnVar3);
                    }
                } else {
                    if (eifnVar5 != null) {
                        if (eifnVar == null) {
                            eifnVar2 = null;
                        } else if (eifnVar5.a() == eifnVar && !eifj.d(eifnVar5)) {
                            Trace.endSection();
                        } else if (eifnVar5 != eifnVar.a() || eifj.d(eifnVar)) {
                            eifnVar2 = eifnVar;
                        } else {
                            eifj.a(eifnVar);
                        }
                        eifj.c(eifnVar5);
                    } else {
                        eifnVar2 = eifnVar;
                    }
                    if (eifnVar2 != null) {
                        eifj.b(eifnVar2);
                    }
                }
            }
            if (eifnVar5 != eifnVar) {
                if (eifnVar != null) {
                    if (eifnVar.r()) {
                        int iCurrentThreadTimeMillis = (int) SystemClock.currentThreadTimeMillis();
                        int i4 = iCurrentThreadTimeMillis - eifiVar.f;
                        if (i4 > 0 && eifnVar5 != null && eifnVar5.r()) {
                            eifnVar5.o(i4);
                        }
                        eifiVar.f = iCurrentThreadTimeMillis;
                    }
                    eifiVar.c = eifnVar;
                    if (i2 == 2) {
                        eiitVar.getClass();
                        eiitVar.a = eifnVar;
                    }
                    return eifnVar5;
                }
                eifnVar = null;
                if (eifnVar5 != null && eifnVar5.r()) {
                }
                eifiVar.c = eifnVar;
                if (i2 == 2) {
                }
                return eifnVar5;
            }
        }
        return eifnVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static void y() {
        z(true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static void z(boolean z) {
        if (eifo.a()) {
            eifn eifnVarC = c();
            IllegalStateException illegalStateException = (eifnVarC == null || (eifnVarC instanceof eieo)) ? new IllegalStateException("Was supposed to have a trace - did you forget to propagate or create one? See http://go/tiktok-tracing for more details.") : eifnVarC instanceof eicp ? new IllegalStateException("Was supposed to have a trace - did you forget to propagate or create one? See this exception's cause for the last place a trace was missing. See http://go/tiktok-tracing for more details.", ((eicp) eifnVarC).c()) : null;
            if (illegalStateException != null) {
                if (eifnVarC instanceof eicp ? ((eicp) eifnVarC).h() : u(illegalStateException)) {
                    return;
                }
                if (!z) {
                    throw illegalStateException;
                }
                Log.e("Tracer", "Missing trace", illegalStateException);
            }
        }
    }
}
