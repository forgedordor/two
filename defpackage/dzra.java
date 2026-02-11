package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import com.google.common.util.concurrent.ListenableFuture;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dzra extends dzqp implements dzlo, dzqg {
    public final Context a;
    public final eosd b;
    public final diep c;
    public final eygg d;
    public final dzlm e;
    public final dzrg f;
    final AtomicReference g = new AtomicReference(dzqh.a);
    final ConcurrentHashMap h = new ConcurrentHashMap();
    private final dzfu i;
    private final boolean j;
    private volatile ListenableFuture k;
    private final dzqo l;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dzra(dzln dzlnVar, diep diepVar, Context context, dzqo dzqoVar, eosd eosdVar, eygg eyggVar, dzrg dzrgVar, dzfu dzfuVar, fcsu fcsuVar, Executor executor) {
        this.l = dzqoVar;
        this.i = dzfuVar;
        this.e = dzlnVar.a(executor, eyggVar, fcsuVar);
        this.a = context;
        this.b = eosdVar;
        this.c = diepVar;
        this.d = eyggVar;
        this.f = dzrgVar;
        Boolean bool = Boolean.FALSE;
        bool.getClass();
        this.j = bool.booleanValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean h(int i) {
        return i != 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dzqg
    public final void a(dzfh dzfhVar) {
        ConcurrentHashMap concurrentHashMap = this.h;
        String str = dzfhVar.a;
        ListenableFuture listenableFuture = (ListenableFuture) concurrentHashMap.remove(str);
        if (listenableFuture != null) {
            listenableFuture.cancel(true);
            ((ekrd) ((ekrd) dzfq.a.e()).h("com/google/android/libraries/performance/primes/metrics/memory/MemoryMetricServiceImpl", "cancelDiffMeasurement", 332, "MemoryMetricServiceImpl.java")).t("Canceled memory diff measurement for custom event %s", str);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dzqg
    public final void b(dzfh dzfhVar) {
        final String str = dzfhVar.a;
        eork.n(new eooy() { // from class: dzqt
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooy
            public final ListenableFuture a() {
                dzra dzraVar = this.a;
                if (!dzraVar.e.d()) {
                    return eorv.a;
                }
                String str2 = str;
                ConcurrentHashMap concurrentHashMap = dzraVar.h;
                if (concurrentHashMap.size() >= 10) {
                    ((ekrd) ((ekrd) dzfq.a.e()).h("com/google/android/libraries/performance/primes/metrics/memory/MemoryMetricServiceImpl", "startDiffMeasurement", 290, "MemoryMetricServiceImpl.java")).t("Max snapshots reached, memory diff measurement for custom event %s not started", str2);
                    return eork.g();
                }
                ListenableFuture listenableFutureF = dzraVar.f();
                ListenableFuture listenableFuture = (ListenableFuture) concurrentHashMap.put(str2, listenableFutureF);
                if (listenableFuture == null || listenableFutureF == listenableFuture) {
                    ((ekrd) ((ekrd) dzfq.a.e()).h("com/google/android/libraries/performance/primes/metrics/memory/MemoryMetricServiceImpl", "startDiffMeasurement", 303, "MemoryMetricServiceImpl.java")).t("Starting memory diff measurement for custom event %s", str2);
                } else {
                    ((ekrd) ((ekrd) dzfq.a.e()).h("com/google/android/libraries/performance/primes/metrics/memory/MemoryMetricServiceImpl", "startDiffMeasurement", 299, "MemoryMetricServiceImpl.java")).t("Replaced memory diff measurement for custom event %s", str2);
                    listenableFuture.cancel(true);
                }
                return eooq.f(listenableFutureF, new ejvt(null), eoqg.a);
            }
        }, this.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dzqg
    public final void c(final dzfh dzfhVar) {
        ConcurrentHashMap concurrentHashMap = this.h;
        String str = dzfhVar.a;
        final ListenableFuture listenableFuture = (ListenableFuture) concurrentHashMap.remove(str);
        if (listenableFuture == null) {
            eork.h(new IllegalStateException("Could not find the start memory diff measurement for custom event: ".concat(String.valueOf(str))));
        } else {
            final ListenableFuture listenableFutureF = f();
            eork.d(listenableFuture, listenableFutureF).b(new eooy() { // from class: dzqu
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                /* JADX WARN: Removed duplicated region for block: B:144:0x0380  */
                @Override // defpackage.eooy
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final ListenableFuture a() {
                    feen feenVar;
                    ekrg ekrgVar = dzfq.a;
                    ekrd ekrdVar = (ekrd) ((ekrd) ekrgVar.e()).h("com/google/android/libraries/performance/primes/metrics/memory/MemoryMetricServiceImpl", "recordDiff", 241, "MemoryMetricServiceImpl.java");
                    dzfh dzfhVar2 = dzfhVar;
                    ekrdVar.t("Stopping memory diff measurement for custom event %s", dzfhVar2);
                    feep feepVarA = ((dzqh) eork.q(listenableFuture)).a();
                    feep feepVarA2 = ((dzqh) eork.q(listenableFutureF)).a();
                    if (feepVarA == null || feepVarA2 == null || (feepVarA.b & 1) == 0 || (feepVarA2.b & 1) == 0) {
                        feenVar = null;
                    } else {
                        feem feemVar = feepVarA.c;
                        if (feemVar == null) {
                            feemVar = feem.a;
                        }
                        if ((feemVar.b & 1) != 0) {
                            feem feemVar2 = feepVarA2.c;
                            if (feemVar2 == null) {
                                feemVar2 = feem.a;
                            }
                            if ((feemVar2.b & 1) != 0) {
                                feenVar = (feen) feep.a.createBuilder();
                                feem feemVar3 = feem.a;
                                feel feelVar = (feel) feemVar3.createBuilder();
                                feem feemVar4 = feepVarA.c;
                                if (feemVar4 == null) {
                                    feemVar4 = feemVar3;
                                }
                                feei feeiVar = feemVar4.c;
                                if (feeiVar == null) {
                                    feeiVar = feei.a;
                                }
                                feem feemVar5 = feepVarA2.c;
                                if (feemVar5 != null) {
                                    feemVar3 = feemVar5;
                                }
                                feei feeiVar2 = feemVar3.c;
                                if (feeiVar2 == null) {
                                    feeiVar2 = feei.a;
                                }
                                feeh feehVar = (feeh) feei.a.createBuilder();
                                if ((feeiVar.b & 1) != 0 && (feeiVar2.b & 1) != 0) {
                                    int i = feeiVar2.c - feeiVar.c;
                                    feehVar.copyOnWrite();
                                    feei feeiVar3 = (feei) feehVar.instance;
                                    feeiVar3.b |= 1;
                                    feeiVar3.c = i;
                                }
                                if ((feeiVar.b & 2) != 0 && (feeiVar2.b & 2) != 0) {
                                    int i2 = feeiVar2.d - feeiVar.d;
                                    feehVar.copyOnWrite();
                                    feei feeiVar4 = (feei) feehVar.instance;
                                    feeiVar4.b |= 2;
                                    feeiVar4.d = i2;
                                }
                                if ((feeiVar.b & 4) != 0 && (feeiVar2.b & 4) != 0) {
                                    int i3 = feeiVar2.e - feeiVar.e;
                                    feehVar.copyOnWrite();
                                    feei feeiVar5 = (feei) feehVar.instance;
                                    feeiVar5.b |= 4;
                                    feeiVar5.e = i3;
                                }
                                if ((feeiVar.b & 8) != 0 && (feeiVar2.b & 8) != 0) {
                                    int i4 = feeiVar2.f - feeiVar.f;
                                    feehVar.copyOnWrite();
                                    feei feeiVar6 = (feei) feehVar.instance;
                                    feeiVar6.b |= 8;
                                    feeiVar6.f = i4;
                                }
                                if ((feeiVar.b & 16) != 0 && (feeiVar2.b & 16) != 0) {
                                    int i5 = feeiVar2.g - feeiVar.g;
                                    feehVar.copyOnWrite();
                                    feei feeiVar7 = (feei) feehVar.instance;
                                    feeiVar7.b |= 16;
                                    feeiVar7.g = i5;
                                }
                                if ((feeiVar.b & 32) != 0 && (feeiVar2.b & 32) != 0) {
                                    int i6 = feeiVar2.h - feeiVar.h;
                                    feehVar.copyOnWrite();
                                    feei feeiVar8 = (feei) feehVar.instance;
                                    feeiVar8.b |= 32;
                                    feeiVar8.h = i6;
                                }
                                if ((feeiVar.b & 128) != 0 && (feeiVar2.b & 128) != 0) {
                                    int i7 = feeiVar2.i - feeiVar.i;
                                    feehVar.copyOnWrite();
                                    feei feeiVar9 = (feei) feehVar.instance;
                                    feeiVar9.b |= 128;
                                    feeiVar9.i = i7;
                                }
                                if ((feeiVar.b & 256) != 0 && (feeiVar2.b & 256) != 0) {
                                    int i8 = feeiVar2.j - feeiVar.j;
                                    feehVar.copyOnWrite();
                                    feei feeiVar10 = (feei) feehVar.instance;
                                    feeiVar10.b |= 256;
                                    feeiVar10.j = i8;
                                }
                                if ((feeiVar.b & 512) != 0 && (feeiVar2.b & 512) != 0) {
                                    int i9 = feeiVar2.k - feeiVar.k;
                                    feehVar.copyOnWrite();
                                    feei feeiVar11 = (feei) feehVar.instance;
                                    feeiVar11.b |= 512;
                                    feeiVar11.k = i9;
                                }
                                if ((feeiVar.b & 1024) != 0 && (feeiVar2.b & 1024) != 0) {
                                    int i10 = feeiVar2.l - feeiVar.l;
                                    feehVar.copyOnWrite();
                                    feei feeiVar12 = (feei) feehVar.instance;
                                    feeiVar12.b |= 1024;
                                    feeiVar12.l = i10;
                                }
                                if ((feeiVar.b & 2048) != 0 && (feeiVar2.b & 2048) != 0) {
                                    int i11 = feeiVar2.m - feeiVar.m;
                                    feehVar.copyOnWrite();
                                    feei feeiVar13 = (feei) feehVar.instance;
                                    feeiVar13.b |= 2048;
                                    feeiVar13.m = i11;
                                }
                                if ((feeiVar.b & 4096) != 0 && (feeiVar2.b & 4096) != 0) {
                                    int i12 = feeiVar2.n - feeiVar.n;
                                    feehVar.copyOnWrite();
                                    feei feeiVar14 = (feei) feehVar.instance;
                                    feeiVar14.b |= 4096;
                                    feeiVar14.n = i12;
                                }
                                if ((feeiVar.b & 8192) != 0 && (feeiVar2.b & 8192) != 0) {
                                    int i13 = feeiVar2.o - feeiVar.o;
                                    feehVar.copyOnWrite();
                                    feei feeiVar15 = (feei) feehVar.instance;
                                    feeiVar15.b |= 8192;
                                    feeiVar15.o = i13;
                                }
                                if ((feeiVar.b & 16384) != 0 && (feeiVar2.b & 16384) != 0) {
                                    int i14 = feeiVar2.p - feeiVar.p;
                                    feehVar.copyOnWrite();
                                    feei feeiVar16 = (feei) feehVar.instance;
                                    feeiVar16.b |= 16384;
                                    feeiVar16.p = i14;
                                }
                                if ((feeiVar.b & 32768) != 0 && (feeiVar2.b & 32768) != 0) {
                                    int i15 = feeiVar2.q - feeiVar.q;
                                    feehVar.copyOnWrite();
                                    feei feeiVar17 = (feei) feehVar.instance;
                                    feeiVar17.b = 32768 | feeiVar17.b;
                                    feeiVar17.q = i15;
                                }
                                if ((feeiVar.b & 65536) != 0 && (feeiVar2.b & 65536) != 0) {
                                    int i16 = feeiVar2.r - feeiVar.r;
                                    feehVar.copyOnWrite();
                                    feei feeiVar18 = (feei) feehVar.instance;
                                    feeiVar18.b = 65536 | feeiVar18.b;
                                    feeiVar18.r = i16;
                                }
                                if ((feeiVar.b & 131072) != 0 && (feeiVar2.b & 131072) != 0) {
                                    int i17 = feeiVar2.s - feeiVar.s;
                                    feehVar.copyOnWrite();
                                    feei feeiVar19 = (feei) feehVar.instance;
                                    feeiVar19.b = 131072 | feeiVar19.b;
                                    feeiVar19.s = i17;
                                }
                                if ((feeiVar.b & 262144) != 0 && (feeiVar2.b & 262144) != 0) {
                                    int i18 = feeiVar2.t - feeiVar.t;
                                    feehVar.copyOnWrite();
                                    feei feeiVar20 = (feei) feehVar.instance;
                                    feeiVar20.b = 262144 | feeiVar20.b;
                                    feeiVar20.t = i18;
                                }
                                if ((feeiVar.b & 524288) != 0 && (feeiVar2.b & 524288) != 0) {
                                    long j = feeiVar2.u - feeiVar.u;
                                    feehVar.copyOnWrite();
                                    feei feeiVar21 = (feei) feehVar.instance;
                                    feeiVar21.b = 524288 | feeiVar21.b;
                                    feeiVar21.u = j;
                                }
                                if ((feeiVar.b & 1048576) != 0 && (feeiVar2.b & 1048576) != 0) {
                                    long j2 = feeiVar2.v - feeiVar.v;
                                    feehVar.copyOnWrite();
                                    feei feeiVar22 = (feei) feehVar.instance;
                                    feeiVar22.b = 1048576 | feeiVar22.b;
                                    feeiVar22.v = j2;
                                }
                                if ((feeiVar.b & 2097152) != 0 && (feeiVar2.b & 2097152) != 0) {
                                    long j3 = feeiVar2.w - feeiVar.w;
                                    feehVar.copyOnWrite();
                                    feei feeiVar23 = (feei) feehVar.instance;
                                    feeiVar23.b = 2097152 | feeiVar23.b;
                                    feeiVar23.w = j3;
                                }
                                if ((feeiVar.b & 4194304) != 0 && (feeiVar2.b & 4194304) != 0) {
                                    long j4 = feeiVar2.x - feeiVar.x;
                                    feehVar.copyOnWrite();
                                    feei feeiVar24 = (feei) feehVar.instance;
                                    feeiVar24.b |= 4194304;
                                    feeiVar24.x = j4;
                                }
                                feei feeiVar25 = (feei) feehVar.build();
                                feelVar.copyOnWrite();
                                feem feemVar6 = (feem) feelVar.instance;
                                feeiVar25.getClass();
                                feemVar6.c = feeiVar25;
                                feemVar6.b |= 1;
                                feenVar.copyOnWrite();
                                feep feepVar = (feep) feenVar.instance;
                                feem feemVar7 = (feem) feelVar.build();
                                feemVar7.getClass();
                                feepVar.c = feemVar7;
                                feepVar.b |= 1;
                            }
                        }
                    }
                    dzra dzraVar = this.a;
                    String str2 = dzfhVar2.a;
                    dzlm dzlmVar = dzraVar.e;
                    long jA = dzlmVar.a(str2);
                    if (jA == -1) {
                        return eorv.a;
                    }
                    if (feenVar == null) {
                        ((ekrd) ((ekrd) ekrgVar.j()).h("com/google/android/libraries/performance/primes/metrics/memory/MemoryMetricServiceImpl", "recordDiff", 268, "MemoryMetricServiceImpl.java")).q("at least one memory snapshot failed");
                        return eork.i(null);
                    }
                    feenVar.copyOnWrite();
                    feep feepVar2 = (feep) feenVar.instance;
                    feep feepVar3 = feep.a;
                    feepVar2.e = 6;
                    feepVar2.b |= 4;
                    feiw feiwVar = (feiw) feix.a.createBuilder();
                    feiwVar.copyOnWrite();
                    feix feixVar = (feix) feiwVar.instance;
                    feep feepVar4 = (feep) feenVar.build();
                    feepVar4.getClass();
                    feixVar.f = feepVar4;
                    feixVar.b |= 8;
                    feix feixVar2 = (feix) feiwVar.build();
                    dzle dzleVarN = dzlf.n();
                    dzkw dzkwVar = (dzkw) dzleVarN;
                    dzkwVar.a = str2;
                    dzleVarN.c(true);
                    dzkwVar.d = Long.valueOf(jA);
                    dzleVarN.f(feixVar2);
                    dzkwVar.b = null;
                    return dzlmVar.b(dzleVarN.a());
                }
            }, this.b).b(new Runnable() { // from class: dzqv
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.h.remove(dzfhVar.a);
                }
            }, eoqg.a);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dzqp
    public final void d() {
        dzqn dzqnVar = new dzqn() { // from class: dzqw
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.dzqn
            public final void a(int i, String str) {
                this.a.i(null, i, str, null);
            }
        };
        final dzqo dzqoVar = this.l;
        dzqoVar.d = dzqnVar;
        if (dzqoVar.c.getAndSet(true)) {
            return;
        }
        eork.n(new eooy() { // from class: dzqj
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooy
            public final ListenableFuture a() {
                ((dzqf) dzqoVar.a.b()).k();
                return eorv.a;
            }
        }, dzqoVar.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dzqp
    public final void e(dzfh dzfhVar, feeg feegVar) {
        i(dzfhVar.a, 1, null, feegVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final ListenableFuture f() {
        AtomicReference atomicReference = this.g;
        synchronized (atomicReference) {
            if (this.k != null) {
                return this.k;
            }
            dzqh dzqhVar = (dzqh) atomicReference.get();
            if (dzqhVar != dzqh.a && this.c.a() - dzqhVar.b <= 1000) {
                return eork.i(dzqhVar);
            }
            if (atomicReference.get() != dzqhVar) {
                return eork.i((dzqh) atomicReference.get());
            }
            ListenableFuture listenableFutureG = this.i.a ? eork.g() : eork.n(new eooy() { // from class: dzqr
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.eooy
                public final ListenableFuture a() {
                    dzra dzraVar = this.a;
                    if (!dzraVar.e.d()) {
                        ((ekrd) ((ekrd) dzfq.a.e()).h("com/google/android/libraries/performance/primes/metrics/memory/MemoryMetricServiceImpl", "scheduleSnapshot", 160, "MemoryMetricServiceImpl.java")).q("Memory service not enabled, snapshot cancelled");
                        return eork.g();
                    }
                    dzrg dzrgVar = dzraVar.f;
                    diep diepVar = dzraVar.c;
                    feep feepVarC = dzrgVar.c(1, null);
                    long jA = diepVar.a();
                    ejwl.a(jA > 0);
                    feepVarC.getClass();
                    return eork.i(new dzqh(jA, feepVarC));
                }
            }, this.b);
            this.k = listenableFutureG;
            eork.r(this.k, new dzqz(this), eoqg.a);
            return listenableFutureG;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void i(final String str, final int i, final String str2, final feeg feegVar) {
        if (this.i.a) {
            eork.g();
        } else {
            eork.n(new eooy() { // from class: dzqq
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.eooy
                public final ListenableFuture a() {
                    final dzra dzraVar = this.a;
                    final dzqf dzqfVar = (dzqf) dzraVar.d.b();
                    final int i2 = i;
                    boolean zH = dzra.h(i2);
                    final String str3 = str;
                    long jA = zH ? true != dzqfVar.c() ? -1L : 1000L : dzraVar.e.a(str3);
                    if (jA == -1) {
                        return eorv.a;
                    }
                    if (dzqfVar.f()) {
                        System.gc();
                        System.runFinalization();
                        System.gc();
                    }
                    feeg feegVar2 = feegVar;
                    ListenableFuture listenableFutureI = eork.i(feegVar2);
                    if (feegVar2 == null) {
                        dzqfVar.d();
                    }
                    final long j = jA;
                    final String str4 = str2;
                    eoqt eoqtVarT = eoqt.t(listenableFutureI);
                    ejvr ejvrVar = new ejvr() { // from class: dzqx
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.ejvr
                        public final Object apply(Object obj) {
                            ((ekrd) ((ekrd) ((ekrd) dzfq.a.j()).g((RuntimeException) obj)).h("com/google/android/libraries/performance/primes/metrics/memory/MemoryMetricServiceImpl", "record", 419, "MemoryMetricServiceImpl.java")).q("Metric extension provider failed.");
                            return null;
                        }
                    };
                    eosd eosdVar = dzraVar.b;
                    return eooq.g(eooh.f(eoqtVarT, RuntimeException.class, ejvrVar, eosdVar), new eooz() { // from class: dzqy
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        /* JADX DEBUG: Multi-variable search result rejected for r4v4, resolved type: E */
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // defpackage.eooz
                        public final ListenableFuture a(Object obj) {
                            int i3 = i2;
                            String str5 = str4;
                            long j2 = j;
                            String str6 = str3;
                            dzra dzraVar2 = dzraVar;
                            feeg feegVar3 = (feeg) obj;
                            if (!dzqfVar.g()) {
                                feiw feiwVar = (feiw) feix.a.createBuilder();
                                feep feepVarC = dzraVar2.f.c(i3, str5);
                                feiwVar.copyOnWrite();
                                feix feixVar = (feix) feiwVar.instance;
                                feepVarC.getClass();
                                feixVar.f = feepVarC;
                                feixVar.b |= 8;
                                feix feixVar2 = (feix) feiwVar.build();
                                dzle dzleVarN = dzlf.n();
                                dzkw dzkwVar = (dzkw) dzleVarN;
                                dzkwVar.a = str6;
                                dzleVarN.c(true);
                                dzkwVar.d = Long.valueOf(j2);
                                dzleVarN.f(feixVar2);
                                dzkwVar.b = feegVar3;
                                if (dzra.h(i3)) {
                                    dzleVarN.d(true);
                                }
                                return dzraVar2.e.b(dzleVarN.a());
                            }
                            Context context = dzraVar2.a;
                            final dzju dzjuVarA = dzjr.a(context, "recordMemoryPerProcess");
                            if (!((dzjo) dzjuVarA).a) {
                                return eorv.a;
                            }
                            ArrayList arrayList = new ArrayList(dzjuVarA.c().size());
                            context.getPackageName();
                            ekgb ekgbVarC = dzjuVarA.c();
                            int size = ekgbVarC.size();
                            int i4 = 0;
                            while (i4 < size) {
                                ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) ekgbVarC.get(i4);
                                feiw feiwVar2 = (feiw) feix.a.createBuilder();
                                int i5 = size;
                                int i6 = i4;
                                feep feepVarB = dzraVar2.f.b(i3, runningAppProcessInfo.pid, runningAppProcessInfo.processName, str5, new ejxr() { // from class: dzqs
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.ejxr
                                    public final Object get() {
                                        return dzjuVarA;
                                    }
                                });
                                feiwVar2.copyOnWrite();
                                feix feixVar3 = (feix) feiwVar2.instance;
                                feepVarB.getClass();
                                feixVar3.f = feepVarB;
                                feixVar3.b |= 8;
                                feix feixVar4 = (feix) feiwVar2.build();
                                dzle dzleVarN2 = dzlf.n();
                                dzkw dzkwVar2 = (dzkw) dzleVarN2;
                                dzkwVar2.a = str6;
                                dzleVarN2.c(true);
                                dzkwVar2.d = Long.valueOf(j2);
                                dzleVarN2.f(feixVar4);
                                dzkwVar2.b = feegVar3;
                                if (dzra.h(i3)) {
                                    dzleVarN2.d(true);
                                }
                                arrayList.add(dzraVar2.e.b(dzleVarN2.a()));
                                i4 = i6 + 1;
                                size = i5;
                            }
                            return eork.c(arrayList).a(new eopa(null), eoqg.a);
                        }
                    }, eosdVar);
                }
            }, this.b);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dzlo
    public final void n() {
        if (this.j) {
            d();
        }
    }
}
