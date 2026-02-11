package defpackage;

import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Log;
import android.util.StatsEvent;
import android.util.StatsLog;
import com.google.android.ims.rcsservice.businessinfo.BasePaymentResult;
import j$.util.concurrent.ThreadLocalRandom;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fggu extends fgdb {
    private static final String a = "fggu";
    private final AtomicInteger b;
    private final fggy c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fggu() {
        fggy fggyVar = new fggy();
        this.b = new AtomicInteger();
        this.c = fggyVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static int f(fgcy fgcyVar) {
        int iOrdinal = fgcyVar.ordinal();
        int i = 1;
        if (iOrdinal != 1) {
            i = 2;
            if (iOrdinal != 2) {
                i = 3;
                if (iOrdinal != 3) {
                    return 0;
                }
            }
        }
        return i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static long[] g(List list) {
        long[] jArr = new long[list.size()];
        for (int i = 0; i < list.size(); i++) {
            jArr[i] = ((Long) list.get(i)).longValue();
        }
        return jArr;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgdb
    public final long a() {
        long jNextLong = ThreadLocalRandom.current().nextLong(-9223372036854775807L, 9223372036854775805L);
        return jNextLong >= -1 ? jNextLong + 2 : jNextLong;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0030 A[PHI: r5
      0x0030: PHI (r5v4 int) = (r5v0 int), (r5v5 int), (r5v6 int) binds: [B:13:0x0027, B:15:0x002a, B:17:0x002d] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.fgdb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(fgcw fgcwVar) {
        new ffyu("CronetLoggerImpl#logCronetEngineBuilderInitializedInfo");
        try {
            long j = fgcwVar.a;
            int i = fgcwVar.h;
            int i2 = i - 1;
            if (i == 0) {
                throw null;
            }
            int i3 = 0;
            int i4 = 2;
            int i5 = i2 != 0 ? i2 != 1 ? 0 : 2 : 1;
            int i6 = fgcwVar.b;
            int iOrdinal = fgcwVar.c.ordinal();
            if (iOrdinal == 1) {
                i3 = 1;
            } else if (iOrdinal != 2) {
                i4 = 3;
                if (iOrdinal != 3) {
                    i4 = 4;
                    if (iOrdinal == 4) {
                        i3 = i4;
                    }
                }
            }
            int i7 = -1;
            int iA = fggx.a(fgcwVar.d) - 1;
            fgda fgdaVar = fgcwVar.e;
            int i8 = fgdaVar.a;
            int i9 = fgdaVar.b;
            int i10 = fgdaVar.c;
            int i11 = fgdaVar.d;
            fgda fgdaVar2 = fgcwVar.f;
            int i12 = fgdaVar2 == null ? -1 : fgdaVar2.a;
            int i13 = fgdaVar2 == null ? -1 : fgdaVar2.b;
            if (fgdaVar2 != null) {
                i7 = fgdaVar2.c;
            }
            int i14 = fgdaVar2 == null ? -1 : fgdaVar2.d;
            int i15 = fgcwVar.g;
            StatsEvent.Builder builderNewBuilder = StatsEvent.newBuilder();
            builderNewBuilder.setAtomId(762);
            builderNewBuilder.writeLong(j);
            builderNewBuilder.writeInt(i5);
            builderNewBuilder.writeInt(i6);
            builderNewBuilder.writeInt(i3);
            builderNewBuilder.writeInt(iA);
            builderNewBuilder.writeInt(i8);
            builderNewBuilder.writeInt(i9);
            builderNewBuilder.writeInt(i10);
            builderNewBuilder.writeInt(i11);
            builderNewBuilder.writeInt(i12);
            builderNewBuilder.writeInt(i13);
            builderNewBuilder.writeInt(i7);
            builderNewBuilder.writeInt(i14);
            builderNewBuilder.writeInt(i15);
            builderNewBuilder.addBooleanAnnotation((byte) 1, true);
            builderNewBuilder.usePooledBuffer();
            StatsLog.write(builderNewBuilder.build());
            Trace.endSection();
        } catch (Throwable th) {
            try {
                Trace.endSection();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:48:0x02bd */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:60:0x02d2 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:70:0x000e */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:66:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [long] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v31, types: [long] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    @Override // defpackage.fgdb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(long j, fgcv fgcvVar, fgda fgdaVar, fgcy fgcyVar) throws Throwable {
        char c;
        String str;
        boolean z;
        int i;
        Object objCast;
        if (fgcyVar == null) {
            return;
        }
        ?? r6 = 2;
        try {
            try {
                new ffyu("CronetLoggerImpl#writeCronetEngineCreation");
                try {
                    fggv fggvVar = new fggv(fgcvVar.f);
                    int i2 = fgdaVar.a;
                    int i3 = fgdaVar.b;
                    int i4 = fgdaVar.c;
                    int i5 = fgdaVar.d;
                    int iF = f(fgcyVar);
                    boolean z2 = fgcvVar.d;
                    boolean z3 = fgcvVar.c;
                    int i6 = fgcvVar.e;
                    int i7 = i6 != 0 ? i6 != 1 ? i6 != 2 ? 4 : 3 : 2 : 1;
                    c = 0;
                    try {
                        boolean z4 = fgcvVar.a;
                        boolean z5 = fgcvVar.b;
                        boolean z6 = fgcvVar.g;
                        int i8 = fgcvVar.h;
                        String string = (String) fggvVar.f("QUIC", "connection_options", null, String.class);
                        if (fggv.h(string)) {
                            z = z4;
                            i = -1;
                        } else {
                            ArrayList arrayList = new ArrayList();
                            String[] strArrSplit = string.split(",", -1);
                            i = -1;
                            int length = strArrSplit.length;
                            int i9 = 0;
                            while (i9 < length) {
                                int i10 = i9;
                                String str2 = strArrSplit[i10];
                                int i11 = length;
                                boolean z7 = z4;
                                if (fggv.b.contains(str2.toUpperCase(Locale.ROOT).trim())) {
                                    arrayList.add(str2);
                                }
                                i9 = i10 + 1;
                                length = i11;
                                z4 = z7;
                            }
                            z = z4;
                            StringBuilder sb = new StringBuilder();
                            Iterator it = arrayList.iterator();
                            if (it.hasNext()) {
                                CharSequence charSequence = (CharSequence) it.next();
                                while (true) {
                                    sb.append(charSequence);
                                    if (!it.hasNext()) {
                                        break;
                                    }
                                    sb.append((CharSequence) ",");
                                    charSequence = (CharSequence) it.next();
                                }
                            }
                            string = sb.toString();
                        }
                        String str3 = string;
                        int iA = fggx.a((Boolean) fggvVar.f("QUIC", "store_server_configs_in_properties", null, Boolean.class)) - 1;
                        int iB = fggvVar.b();
                        int iA2 = fggvVar.a();
                        int iA3 = fggx.a((Boolean) fggvVar.f("QUIC", "goaway_sessions_on_ip_change", null, Boolean.class)) - 1;
                        int iA4 = fggx.a((Boolean) fggvVar.f("QUIC", "close_sessions_on_ip_change", null, Boolean.class)) - 1;
                        int iK = fggvVar.k() - 1;
                        int iJ = fggvVar.j() - 1;
                        int iA5 = fggx.a((Boolean) fggvVar.f("QUIC", "disable_bidirectional_streams", null, Boolean.class)) - 1;
                        Integer numValueOf = Integer.valueOf(i);
                        int iIntValue = ((Integer) fggvVar.f("QUIC", "max_time_before_crypto_handshake_seconds", numValueOf, Integer.class)).intValue();
                        int iIntValue2 = ((Integer) fggvVar.f("QUIC", "max_idle_time_before_crypto_handshake_seconds", numValueOf, Integer.class)).intValue();
                        int iA6 = fggx.a((Boolean) fggvVar.f("QUIC", "enable_socket_recv_optimization", null, Boolean.class)) - 1;
                        int i12 = fggvVar.i() - 1;
                        int iM = fggvVar.m() - 1;
                        int iC = fggvVar.c();
                        int iD = fggvVar.d();
                        int iIntValue3 = ((Integer) fggvVar.f("StaleDNS", "max_stale_uses", numValueOf, Integer.class)).intValue();
                        int iL = fggvVar.l() - 1;
                        int iN = fggvVar.n() - 1;
                        int iE = fggvVar.e();
                        int iO = fggvVar.o() - 1;
                        if (fggvVar.c.length() != 0) {
                            try {
                                objCast = Boolean.class.cast(fggvVar.c.get("disable_ipv6_on_wifi"));
                            } catch (ClassCastException | JSONException e) {
                                String str4 = fggv.a;
                                if (Log.isLoggable(str4, 2)) {
                                    Log.v(str4, String.format("Failed to get %s options: %s", "disable_ipv6_on_wifi", e.getMessage()));
                                }
                            }
                            int iA7 = fggx.a((Boolean) objCast) - 1;
                            long j2 = fgcvVar.i;
                            int iMyUid = Process.myUid();
                            StatsEvent.Builder builderNewBuilder = StatsEvent.newBuilder();
                            builderNewBuilder.setAtomId(703);
                            r6 = j;
                            builderNewBuilder.writeLong((long) r6);
                            builderNewBuilder.writeInt(i2);
                            builderNewBuilder.writeInt(i3);
                            builderNewBuilder.writeInt(i4);
                            builderNewBuilder.writeInt(i5);
                            builderNewBuilder.writeInt(iF);
                            builderNewBuilder.writeBoolean(z2);
                            builderNewBuilder.writeBoolean(z3);
                            builderNewBuilder.writeInt(i7);
                            builderNewBuilder.writeBoolean(z);
                            builderNewBuilder.writeBoolean(z5);
                            builderNewBuilder.writeBoolean(z6);
                            builderNewBuilder.writeInt(i8);
                            builderNewBuilder.writeString(str3);
                            builderNewBuilder.writeInt(iA);
                            builderNewBuilder.writeInt(iB);
                            builderNewBuilder.writeInt(iA2);
                            builderNewBuilder.writeInt(iA3);
                            builderNewBuilder.writeInt(iA4);
                            builderNewBuilder.writeInt(iK);
                            builderNewBuilder.writeInt(iJ);
                            builderNewBuilder.writeInt(iA5);
                            builderNewBuilder.writeInt(iIntValue);
                            builderNewBuilder.writeInt(iIntValue2);
                            builderNewBuilder.writeInt(iA6);
                            builderNewBuilder.writeInt(i12);
                            builderNewBuilder.writeInt(iM);
                            builderNewBuilder.writeInt(iC);
                            builderNewBuilder.writeInt(iD);
                            builderNewBuilder.writeInt(iIntValue3);
                            builderNewBuilder.writeInt(iL);
                            builderNewBuilder.writeInt(iN);
                            builderNewBuilder.writeInt(iE);
                            builderNewBuilder.writeInt(iO);
                            builderNewBuilder.writeInt(iA7);
                            builderNewBuilder.writeLong(j2);
                            builderNewBuilder.writeInt(iMyUid);
                            builderNewBuilder.addBooleanAnnotation((byte) 1, true);
                            builderNewBuilder.usePooledBuffer();
                            StatsLog.write(builderNewBuilder.build());
                            Trace.endSection();
                            return;
                        }
                        objCast = null;
                        int iA72 = fggx.a((Boolean) objCast) - 1;
                        long j22 = fgcvVar.i;
                        int iMyUid2 = Process.myUid();
                        StatsEvent.Builder builderNewBuilder2 = StatsEvent.newBuilder();
                        builderNewBuilder2.setAtomId(703);
                        r6 = j;
                        try {
                            builderNewBuilder2.writeLong((long) r6);
                            builderNewBuilder2.writeInt(i2);
                            builderNewBuilder2.writeInt(i3);
                            builderNewBuilder2.writeInt(i4);
                            builderNewBuilder2.writeInt(i5);
                            builderNewBuilder2.writeInt(iF);
                            builderNewBuilder2.writeBoolean(z2);
                            builderNewBuilder2.writeBoolean(z3);
                            builderNewBuilder2.writeInt(i7);
                            builderNewBuilder2.writeBoolean(z);
                            builderNewBuilder2.writeBoolean(z5);
                            builderNewBuilder2.writeBoolean(z6);
                            builderNewBuilder2.writeInt(i8);
                            builderNewBuilder2.writeString(str3);
                            builderNewBuilder2.writeInt(iA);
                            builderNewBuilder2.writeInt(iB);
                            builderNewBuilder2.writeInt(iA2);
                            builderNewBuilder2.writeInt(iA3);
                            builderNewBuilder2.writeInt(iA4);
                            builderNewBuilder2.writeInt(iK);
                            builderNewBuilder2.writeInt(iJ);
                            builderNewBuilder2.writeInt(iA5);
                            builderNewBuilder2.writeInt(iIntValue);
                            builderNewBuilder2.writeInt(iIntValue2);
                            builderNewBuilder2.writeInt(iA6);
                            builderNewBuilder2.writeInt(i12);
                            builderNewBuilder2.writeInt(iM);
                            builderNewBuilder2.writeInt(iC);
                            builderNewBuilder2.writeInt(iD);
                            builderNewBuilder2.writeInt(iIntValue3);
                            builderNewBuilder2.writeInt(iL);
                            builderNewBuilder2.writeInt(iN);
                            builderNewBuilder2.writeInt(iE);
                            builderNewBuilder2.writeInt(iO);
                            builderNewBuilder2.writeInt(iA72);
                            builderNewBuilder2.writeLong(j22);
                            builderNewBuilder2.writeInt(iMyUid2);
                            builderNewBuilder2.addBooleanAnnotation((byte) 1, true);
                            builderNewBuilder2.usePooledBuffer();
                            StatsLog.write(builderNewBuilder2.build());
                            Trace.endSection();
                            return;
                        } catch (Throwable th) {
                            th = th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        r6 = j;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    r6 = j;
                    c = 0;
                }
                Throwable th4 = th;
                try {
                    Trace.endSection();
                    throw th4;
                } catch (Throwable th5) {
                    th4.addSuppressed(th5);
                    throw th4;
                }
            } catch (Exception e2) {
                e = e2;
                r6 = j;
                c = 0;
                str = a;
                if (Log.isLoggable(str, 3)) {
                    return;
                }
                Long lValueOf = Long.valueOf((long) r6);
                String message = e.getMessage();
                Object[] objArr = new Object[2];
                objArr[c] = lValueOf;
                objArr[1] = message;
                Log.d(str, String.format("Failed to log CronetEngine:%s creation: %s", objArr));
            }
        } catch (Exception e3) {
            e = e3;
            str = a;
            if (Log.isLoggable(str, 3)) {
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgdb
    public final void d(fgcx fgcxVar) {
        if (Build.VERSION.SDK_INT < 33) {
            return;
        }
        new ffyu("CronetLoggerImpl#logCronetInitializedInfo");
        try {
            long j = fgcxVar.a;
            int i = fgcxVar.b;
            int i2 = fgcxVar.c;
            int i3 = fgcxVar.d;
            int iA = fggx.a(fgcxVar.e) - 1;
            long[] jArrG = g(fgcxVar.f);
            long[] jArrG2 = g(fgcxVar.g);
            String str = fgcxVar.h;
            int iF = f(fgcxVar.i);
            int iMyUid = Process.myUid();
            StatsEvent.Builder builderNewBuilder = StatsEvent.newBuilder();
            builderNewBuilder.setAtomId(764);
            builderNewBuilder.writeLong(j);
            builderNewBuilder.writeInt(i);
            builderNewBuilder.writeInt(i2);
            builderNewBuilder.writeInt(i3);
            builderNewBuilder.writeInt(iA);
            builderNewBuilder.writeLongArray(jArrG);
            builderNewBuilder.writeLongArray(jArrG2);
            builderNewBuilder.writeString(str);
            builderNewBuilder.writeInt(iF);
            builderNewBuilder.writeInt(iMyUid);
            builderNewBuilder.addBooleanAnnotation((byte) 1, true);
            builderNewBuilder.usePooledBuffer();
            StatsLog.write(builderNewBuilder.build());
            Trace.endSection();
        } catch (Throwable th) {
            try {
                Trace.endSection();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:120:0x0268 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:133:0x027d */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:151:0x002b */
    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: fggu */
    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: long */
    /* JADX DEBUG: Multi-variable search result rejected for r1v2, resolved type: long */
    /* JADX DEBUG: Multi-variable search result rejected for r1v4, resolved type: long */
    /* JADX DEBUG: Multi-variable search result rejected for r1v5, resolved type: long */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:164:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v26, types: [long] */
    /* JADX WARN: Type inference failed for: r1v6 */
    @Override // defpackage.fgdb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(long j, fgcz fgczVar) throws Throwable {
        char c;
        String str;
        Throwable th;
        long j2 = this;
        fggy fggyVar = j2.c;
        synchronized (fggyVar.a) {
            try {
                try {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    int i = 1;
                    if (fggyVar.c + 1000 <= jElapsedRealtime) {
                        fggyVar.b = 1;
                        fggyVar.c = jElapsedRealtime;
                    } else {
                        if (fggyVar.b > 0) {
                            j2.b.incrementAndGet();
                            return;
                        }
                        fggyVar.b = 1;
                    }
                    int andSet = j2.b.getAndSet(0);
                    try {
                        try {
                            new ffyu("CronetLoggerImpl#writeCronetTrafficReported");
                            try {
                                long j3 = fgczVar.a;
                                fggz.a(j3, "Request header size is negative");
                                double d = j3 / 1024.0d;
                                int i2 = fggz.b(d, 0, 1) ? 1 : fggz.b(d, 1, 10) ? 2 : fggz.b(d, 10, 25) ? 3 : fggz.b(d, 25, 50) ? 4 : fggz.b(d, 50, 100) ? 5 : 6;
                                long j4 = fgczVar.b;
                                fggz.a(j4, "Request body size is negative");
                                double d2 = j4 / 1024.0d;
                                int i3 = d2 == 0.0d ? 1 : (d2 <= 0.0d || d2 >= 10.0d) ? fggz.b(d2, 10, 50) ? 3 : fggz.b(d2, 50, BasePaymentResult.ERROR_REQUEST_FAILED) ? 4 : fggz.b(d2, BasePaymentResult.ERROR_REQUEST_FAILED, 500) ? 5 : fggz.b(d2, 500, 1000) ? 6 : fggz.b(d2, 1000, 5000) ? 7 : 8 : 2;
                                long j5 = fgczVar.c;
                                fggz.a(j5, "Response header size is negative");
                                double d3 = j5 / 1024.0d;
                                int i4 = fggz.b(d3, 0, 1) ? 1 : fggz.b(d3, 1, 10) ? 2 : fggz.b(d3, 10, 25) ? 3 : fggz.b(d3, 25, 50) ? 4 : fggz.b(d3, 50, 100) ? 5 : 6;
                                long j6 = fgczVar.d;
                                fggz.a(j6, "Response body size is negative");
                                double d4 = j6 / 1024.0d;
                                int i5 = d4 == 0.0d ? 1 : (d4 <= 0.0d || d4 >= 10.0d) ? fggz.b(d4, 10, 50) ? 3 : fggz.b(d4, 50, BasePaymentResult.ERROR_REQUEST_FAILED) ? 4 : fggz.b(d4, BasePaymentResult.ERROR_REQUEST_FAILED, 500) ? 5 : fggz.b(d4, 500, 1000) ? 6 : fggz.b(d4, 1000, 5000) ? 7 : 8 : 2;
                                int i6 = fgczVar.e;
                                long jA = fggw.a(fgczVar.h);
                                int millis = (int) fgczVar.f.toMillis();
                                int millis2 = (int) fgczVar.g.toMillis();
                                boolean z = fgczVar.i;
                                boolean z2 = fgczVar.j;
                                c = 0;
                                try {
                                    int i7 = fgczVar.v - 1;
                                    int i8 = i7 != 0 ? i7 != 1 ? 3 : 2 : 1;
                                    int i9 = fgczVar.k;
                                    int i10 = fgczVar.l;
                                    int i11 = fgczVar.m;
                                    int iA = fggx.a(Boolean.valueOf(fgczVar.n)) - 1;
                                    int iA2 = fggx.a(Boolean.valueOf(fgczVar.o)) - 1;
                                    int i12 = fgczVar.p;
                                    int i13 = fgczVar.q;
                                    int i14 = fgczVar.r;
                                    int i15 = fgczVar.s;
                                    int i16 = i15 != 1 ? i15 != 2 ? 0 : 1 : 2;
                                    int i17 = fgczVar.w - 1;
                                    int i18 = i16;
                                    int i19 = i17 != 1 ? i17 != 2 ? 0 : 100 : 1;
                                    int iA3 = fggx.a(Boolean.valueOf(fgczVar.t)) - 1;
                                    int iF = f(fgczVar.u);
                                    StatsEvent.Builder builderNewBuilder = StatsEvent.newBuilder();
                                    builderNewBuilder.setAtomId(704);
                                    int i20 = i19;
                                    i = andSet;
                                    j2 = j;
                                    try {
                                        builderNewBuilder.writeLong((long) j2);
                                        builderNewBuilder.writeInt(i2);
                                        builderNewBuilder.writeInt(i3);
                                        builderNewBuilder.writeInt(i4);
                                        builderNewBuilder.writeInt(i5);
                                        builderNewBuilder.writeInt(i6);
                                        builderNewBuilder.writeLong(jA);
                                        builderNewBuilder.writeInt(millis);
                                        builderNewBuilder.writeInt(millis2);
                                        builderNewBuilder.writeBoolean(z);
                                        builderNewBuilder.writeBoolean(z2);
                                        builderNewBuilder.writeInt(i);
                                        builderNewBuilder.writeInt(i8);
                                        builderNewBuilder.writeInt(i9);
                                        builderNewBuilder.writeLong(-1L);
                                        builderNewBuilder.writeLong(-1L);
                                        builderNewBuilder.writeInt(i10);
                                        builderNewBuilder.writeInt(i11);
                                        builderNewBuilder.writeInt(iA);
                                        builderNewBuilder.writeInt(iA2);
                                        builderNewBuilder.writeInt(i12);
                                        builderNewBuilder.addBooleanAnnotation((byte) 1, true);
                                        builderNewBuilder.writeInt(i13);
                                        builderNewBuilder.writeInt(i14);
                                        builderNewBuilder.writeInt(i18);
                                        builderNewBuilder.writeInt(i20);
                                        builderNewBuilder.writeInt(iA3);
                                        builderNewBuilder.writeString("136.0.7091.2");
                                        builderNewBuilder.writeInt(iF);
                                        builderNewBuilder.usePooledBuffer();
                                        StatsLog.write(builderNewBuilder.build());
                                        Trace.endSection();
                                    } catch (Throwable th2) {
                                        th = th2;
                                        th = th;
                                        try {
                                            Trace.endSection();
                                            throw th;
                                        } catch (Throwable th3) {
                                            th.addSuppressed(th3);
                                            throw th;
                                        }
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    i = andSet;
                                    j2 = j;
                                    th = th;
                                    Trace.endSection();
                                    throw th;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                i = andSet;
                                c = 0;
                            }
                        } catch (Exception e) {
                            e = e;
                            i = andSet;
                            c = 0;
                            j2 = j;
                            this.b.addAndGet(i);
                            str = a;
                            if (Log.isLoggable(str, 3)) {
                                return;
                            }
                            Long lValueOf = Long.valueOf(j2);
                            String message = e.getMessage();
                            Object[] objArr = new Object[2];
                            objArr[c] = lValueOf;
                            objArr[1] = message;
                            Log.d(str, String.format("Failed to log cronet traffic sample for CronetEngine %s: %s", objArr));
                        }
                    } catch (Exception e2) {
                        e = e2;
                        this.b.addAndGet(i);
                        str = a;
                        if (Log.isLoggable(str, 3)) {
                        }
                    }
                } catch (Throwable th6) {
                    th = th6;
                    throw th;
                }
            } catch (Throwable th7) {
                th = th7;
            }
        }
    }
}
