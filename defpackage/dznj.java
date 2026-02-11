package defpackage;

import android.app.Activity;
import android.os.Bundle;
import android.os.SystemClock;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.WeakHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dznj extends dzne implements dzlo, dzjg, dzix {
    public volatile dzfh a;
    public final eygg b;
    public final fcsu d;
    public final fcsu e;
    public final dzmw f;
    public final dznd g;
    public final dzoh h;
    private final Executor j;
    private final dzlm k;
    private final ejwi l;
    private final dzjh m;
    private final dzjd n;
    private final dzvq o;
    private final fcsu t;
    private final ejwi u;
    private final fcsu v;
    private final fcsu w;
    private final AtomicBoolean i = new AtomicBoolean();
    private final AtomicInteger p = new AtomicInteger();
    private final AtomicInteger q = new AtomicInteger();
    private final AtomicInteger r = new AtomicInteger();
    private final AtomicBoolean s = new AtomicBoolean(false);
    public final AtomicBoolean c = new AtomicBoolean(false);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dznj(dzln dzlnVar, Executor executor, eygg eyggVar, ejwi ejwiVar, dzjh dzjhVar, dzjd dzjdVar, dzvq dzvqVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, dzmw dzmwVar, dznd dzndVar, ejwi ejwiVar2, fcsu fcsuVar4, fcsu fcsuVar5, dzoh dzohVar) {
        this.b = eyggVar;
        this.l = ejwiVar;
        this.m = dzjhVar;
        this.n = dzjdVar;
        this.o = dzvqVar;
        this.k = dzlnVar.a(eoqg.a, eyggVar, null);
        this.j = executor;
        this.t = fcsuVar;
        this.d = fcsuVar2;
        this.e = fcsuVar3;
        this.f = dzmwVar;
        this.g = dzndVar;
        this.u = ejwiVar2;
        this.v = fcsuVar4;
        this.w = fcsuVar5;
        this.h = dzohVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void q(final int i, final AtomicInteger atomicInteger) {
        atomicInteger.getAndIncrement();
        eork.n(new eooy() { // from class: dznf
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooy
            public final ListenableFuture a() {
                if (atomicInteger.getAndDecrement() <= 0) {
                    return eorv.a;
                }
                int i2 = i;
                dznj dznjVar = this.a;
                return dznjVar.o(i2, (dzmt) dznjVar.b.b());
            }
        }, this.j);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dzjg
    public final void a(Activity activity, Bundle bundle) {
        ((ekrd) ((ekrd) dzfq.a.e()).h("com/google/android/libraries/performance/primes/metrics/crash/CrashMetricServiceImpl", "onActivityCreated", 419, "CrashMetricServiceImpl.java")).q("onActivityCreated");
        if (this.s.getAndSet(true)) {
            return;
        }
        q(4, this.q);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dzjg
    public final void d(Activity activity) {
        eork.n(new eooy() { // from class: dznh
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooy
            public final ListenableFuture a() {
                dznj dznjVar = this.a;
                if (dznjVar.m()) {
                    final dzmw dzmwVar = dznjVar.f;
                    if (dzmwVar.g.getAndSet(false)) {
                        eork.n(new eooy() { // from class: dzmv
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.eooy
                            public final ListenableFuture a() {
                                dzmw dzmwVar2 = dzmwVar;
                                ejwi ejwiVar = (ejwi) dzmwVar2.b.get();
                                boolean zG = ejwiVar.g();
                                Object obj = dzmwVar2.c.get();
                                if (zG) {
                                    ejwi ejwiVar2 = (ejwi) obj;
                                    if (ejwiVar2.g()) {
                                        dzmu dzmuVar = new dzmu((File) ejwiVar.c(), (String) ejwiVar2.c());
                                        int iA = dzmuVar.a();
                                        dzmuVar.b().delete();
                                        dzmuVar.b = 0;
                                        dzmuVar.c = true;
                                        if (iA < ((dzmy) dzmwVar2.f.b()).c) {
                                            return eorv.a;
                                        }
                                        dzlm dzlmVar = dzmwVar2.e;
                                        dzle dzleVarN = dzlf.n();
                                        feiw feiwVar = (feiw) feix.a.createBuilder();
                                        feip feipVar = (feip) feit.a.createBuilder();
                                        feipVar.copyOnWrite();
                                        feit feitVar = (feit) feipVar.instance;
                                        feitVar.c = 6;
                                        feitVar.b = 1 | feitVar.b;
                                        feiwVar.copyOnWrite();
                                        feix feixVar = (feix) feiwVar.instance;
                                        feit feitVar2 = (feit) feipVar.build();
                                        feitVar2.getClass();
                                        feixVar.y = feitVar2;
                                        feixVar.b |= 16777216;
                                        dzleVarN.f((feix) feiwVar.build());
                                        return dzlmVar.b(dzleVarN.a());
                                    }
                                }
                                return eorv.a;
                            }
                        }, dzmwVar.d);
                    } else {
                        ListenableFuture listenableFuture = eorv.a;
                    }
                }
                return eorv.a;
            }
        }, this.j);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dzjg
    public final void f(Activity activity) {
        this.a = dzfh.b(activity.getClass());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dzix
    public final void i(dzfh dzfhVar) {
        this.a = null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dzne
    public final void k() {
        if (this.i.compareAndSet(false, true)) {
            Thread.setDefaultUncaughtExceptionHandler(new dzni(this, Thread.getDefaultUncaughtExceptionHandler()));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Throwable added to exception handler: 'TimeoutException', keep only Throwable */
    /* JADX WARN: Can't wrap try/catch for region: R(20:5|1d|15|(20:17|(1:19)(2:21|(1:23)(17:24|(4:26|(1:62)(2:29|(1:31)(2:32|(4:34|(8:102|35|100|36|105|37|118|56)|58|(1:60)(1:61))(3:57|58|(0)(0))))|63|(1:67))(0)|109|70|(1:72)(1:73)|74|114|(2:79|77)|113|80|(1:85)|116|(2:94|86)|115|(2:90|88)|117|(2:92|93)(1:121)))|20|63|(0)(1:67)|109|70|(0)(0)|74|114|(1:77)|113|80|(2:83|85)|116|(1:86)|115|(1:88)|117|(0)(0))(1:68)|69|109|70|(0)(0)|74|114|(1:77)|113|80|(0)|116|(1:86)|115|(1:88)|117|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0279, code lost:
    
        java.lang.Thread.currentThread().interrupt();
     */
    /* JADX WARN: Removed duplicated region for block: B:121:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01ea A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01f3 A[PHI: r4 r17
      0x01f3: PHI (r4v2 fehu) = (r4v1 fehu), (r4v24 fehu), (r4v24 fehu) binds: [B:68:0x01ef, B:64:0x01e7, B:66:0x01ea] A[DONT_GENERATE, DONT_INLINE]
      0x01f3: PHI (r17v1 boolean) = (r17v0 boolean), (r17v13 boolean), (r17v13 boolean) binds: [B:68:0x01ef, B:64:0x01e7, B:66:0x01ea] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01fb A[Catch: InterruptedException -> 0x0279, all -> 0x0280, TryCatch #10 {InterruptedException -> 0x0279, all -> 0x0280, blocks: (B:70:0x01f5, B:72:0x01fb, B:74:0x0210, B:73:0x0206), top: B:109:0x01f5 }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0206 A[Catch: InterruptedException -> 0x0279, all -> 0x0280, TryCatch #10 {InterruptedException -> 0x0279, all -> 0x0280, blocks: (B:70:0x01f5, B:72:0x01fb, B:74:0x0210, B:73:0x0206), top: B:109:0x01f5 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0288 A[LOOP:0: B:77:0x0280->B:79:0x0288, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x02ba A[LOOP:2: B:88:0x02b2->B:90:0x02ba, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x02c4 A[LOOP:1: B:86:0x02aa->B:94:0x02c4, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l(fehu fehuVar, dzok dzokVar) throws IOException {
        dzii dziiVar;
        boolean z;
        fehu fehuVar2;
        boolean z2;
        fehs fehsVar;
        IOException iOException;
        FileOutputStream fileOutputStream;
        dzmt dzmtVar = (dzmt) this.b.b();
        if (!dzmtVar.c()) {
            return;
        }
        WeakHashMap weakHashMap = ((dzik) ((ejwt) this.u).a).b;
        synchronized (weakHashMap) {
            if (weakHashMap.isEmpty()) {
                dziiVar = dzii.a;
            } else {
                dziiVar = new dzii((dzil[]) weakHashMap.values().toArray(new dzil[0]));
            }
        }
        boolean z3 = true;
        if (m()) {
            dzmw dzmwVar = this.f;
            if (dzmwVar.g.getAndSet(false)) {
                dzno dznoVar = dzmwVar.a;
                fehp fehpVar = (fehp) fehs.a.createBuilder();
                dzmy dzmyVar = (dzmy) dznoVar.c.b();
                if (SystemClock.uptimeMillis() - dznoVar.d <= dzmyVar.e) {
                    ejxr ejxrVar = dznoVar.a;
                    ejxr ejxrVar2 = dznoVar.b;
                    ejwi ejwiVar = (ejwi) ejxrVar.get();
                    boolean zG = ejwiVar.g();
                    Object obj = ejxrVar2.get();
                    if (zG) {
                        ejwi ejwiVar2 = (ejwi) obj;
                        if (ejwiVar2.g()) {
                            dzmu dzmuVar = new dzmu((File) ejwiVar.c(), (String) ejwiVar2.c());
                            int iA = dzmuVar.a();
                            fehpVar.copyOnWrite();
                            fehs fehsVar2 = (fehs) fehpVar.instance;
                            fehsVar2.b = 2 | fehsVar2.b;
                            fehsVar2.d = iA;
                            int i = iA + 1;
                            if (i >= dzmyVar.d) {
                                fehpVar.copyOnWrite();
                                fehs fehsVar3 = (fehs) fehpVar.instance;
                                fehsVar3.c = 5;
                                fehsVar3.b |= 1;
                                fehsVar = (fehs) fehpVar.build();
                            } else if (dzmuVar.c()) {
                                dzmuVar.b++;
                                dznb dznbVar = (dznb) dznc.a.createBuilder();
                                int i2 = dzmuVar.b;
                                dznbVar.copyOnWrite();
                                dznc dzncVar = (dznc) dznbVar.instance;
                                dzncVar.b |= 1;
                                dzncVar.c = i2;
                                dznc dzncVar2 = (dznc) dznbVar.build();
                                boolean z4 = false;
                                while (true) {
                                    try {
                                        try {
                                            fileOutputStream = new FileOutputStream(dzmuVar.b());
                                            try {
                                                dzncVar2.writeTo(fileOutputStream);
                                            } finally {
                                                z = z3;
                                                try {
                                                    fileOutputStream.close();
                                                } catch (Throwable th) {
                                                    try {
                                                        th.addSuppressed(th);
                                                    } catch (FileNotFoundException unused) {
                                                        if (z4) {
                                                            if (i >= dzmyVar.c) {
                                                            }
                                                            feho fehoVar = (feho) fehuVar.toBuilder();
                                                            fehoVar.copyOnWrite();
                                                            fehu fehuVar3 = (fehu) fehoVar.instance;
                                                            fehsVar.getClass();
                                                            fehuVar3.l = fehsVar;
                                                            fehuVar3.b |= 2048;
                                                            fehuVar2 = (fehu) fehoVar.build();
                                                            int iA2 = fehr.a(fehsVar.c);
                                                            if (iA2 != 0) {
                                                            }
                                                            long j = !ecem.g() ? ((dznl) this.t.b()).b : ((dznl) this.t.b()).c;
                                                            dzlm dzlmVar = this.k;
                                                            dzle dzleVarN = dzlf.n();
                                                            feiw feiwVar = (feiw) feix.a.createBuilder();
                                                            feiwVar.copyOnWrite();
                                                            feix feixVar = (feix) feiwVar.instance;
                                                            fehuVar2.getClass();
                                                            feixVar.i = fehuVar2;
                                                            feixVar.b |= 64;
                                                            dzleVarN.f((feix) feiwVar.build());
                                                            ((dzkw) dzleVarN).g = dziiVar;
                                                            dzleVarN.b(dzmtVar.e());
                                                            dzleVarN.g(((Boolean) this.v.b()).booleanValue());
                                                            dzleVarN.e(((Long) this.w.b()).intValue());
                                                            ((dzkw) dzleVarN).e = dzokVar;
                                                            dzlmVar.b(dzleVarN.a()).get(j, TimeUnit.MILLISECONDS);
                                                            while (this.p.getAndDecrement() > 0) {
                                                            }
                                                            if (m()) {
                                                            }
                                                            while (this.q.getAndDecrement() > 0) {
                                                            }
                                                            while (this.r.getAndDecrement() > 0) {
                                                            }
                                                            if (z2) {
                                                            }
                                                        } else {
                                                            dzmuVar.a.mkdirs();
                                                            z3 = z;
                                                        }
                                                    } catch (IOException e) {
                                                        e = e;
                                                        iOException = e;
                                                        ((ekrd) ((ekrd) ((ekrd) dzfq.a.j()).g(iOException)).h("com/google/android/libraries/performance/primes/metrics/crash/CrashCounter", "increment", 'D', "CrashCounter.java")).q("failed to write counter to disk.");
                                                        if (i >= dzmyVar.c) {
                                                        }
                                                        feho fehoVar2 = (feho) fehuVar.toBuilder();
                                                        fehoVar2.copyOnWrite();
                                                        fehu fehuVar32 = (fehu) fehoVar2.instance;
                                                        fehsVar.getClass();
                                                        fehuVar32.l = fehsVar;
                                                        fehuVar32.b |= 2048;
                                                        fehuVar2 = (fehu) fehoVar2.build();
                                                        int iA22 = fehr.a(fehsVar.c);
                                                        if (iA22 != 0) {
                                                        }
                                                        long j2 = !ecem.g() ? ((dznl) this.t.b()).b : ((dznl) this.t.b()).c;
                                                        dzlm dzlmVar2 = this.k;
                                                        dzle dzleVarN2 = dzlf.n();
                                                        feiw feiwVar2 = (feiw) feix.a.createBuilder();
                                                        feiwVar2.copyOnWrite();
                                                        feix feixVar2 = (feix) feiwVar2.instance;
                                                        fehuVar2.getClass();
                                                        feixVar2.i = fehuVar2;
                                                        feixVar2.b |= 64;
                                                        dzleVarN2.f((feix) feiwVar2.build());
                                                        ((dzkw) dzleVarN2).g = dziiVar;
                                                        dzleVarN2.b(dzmtVar.e());
                                                        dzleVarN2.g(((Boolean) this.v.b()).booleanValue());
                                                        dzleVarN2.e(((Long) this.w.b()).intValue());
                                                        ((dzkw) dzleVarN2).e = dzokVar;
                                                        dzlmVar2.b(dzleVarN2.a()).get(j2, TimeUnit.MILLISECONDS);
                                                        while (this.p.getAndDecrement() > 0) {
                                                        }
                                                        if (m()) {
                                                        }
                                                        while (this.q.getAndDecrement() > 0) {
                                                        }
                                                        while (this.r.getAndDecrement() > 0) {
                                                        }
                                                        if (z2) {
                                                        }
                                                    }
                                                }
                                            }
                                        } catch (IOException e2) {
                                            e = e2;
                                            z = z3;
                                        }
                                        try {
                                            fileOutputStream.close();
                                            break;
                                        } catch (IOException e3) {
                                            iOException = e3;
                                            z = z3;
                                            ((ekrd) ((ekrd) ((ekrd) dzfq.a.j()).g(iOException)).h("com/google/android/libraries/performance/primes/metrics/crash/CrashCounter", "increment", 'D', "CrashCounter.java")).q("failed to write counter to disk.");
                                            if (i >= dzmyVar.c) {
                                            }
                                            feho fehoVar22 = (feho) fehuVar.toBuilder();
                                            fehoVar22.copyOnWrite();
                                            fehu fehuVar322 = (fehu) fehoVar22.instance;
                                            fehsVar.getClass();
                                            fehuVar322.l = fehsVar;
                                            fehuVar322.b |= 2048;
                                            fehuVar2 = (fehu) fehoVar22.build();
                                            int iA222 = fehr.a(fehsVar.c);
                                            if (iA222 != 0) {
                                            }
                                            long j22 = !ecem.g() ? ((dznl) this.t.b()).b : ((dznl) this.t.b()).c;
                                            dzlm dzlmVar22 = this.k;
                                            dzle dzleVarN22 = dzlf.n();
                                            feiw feiwVar22 = (feiw) feix.a.createBuilder();
                                            feiwVar22.copyOnWrite();
                                            feix feixVar22 = (feix) feiwVar22.instance;
                                            fehuVar2.getClass();
                                            feixVar22.i = fehuVar2;
                                            feixVar22.b |= 64;
                                            dzleVarN22.f((feix) feiwVar22.build());
                                            ((dzkw) dzleVarN22).g = dziiVar;
                                            dzleVarN22.b(dzmtVar.e());
                                            dzleVarN22.g(((Boolean) this.v.b()).booleanValue());
                                            dzleVarN22.e(((Long) this.w.b()).intValue());
                                            ((dzkw) dzleVarN22).e = dzokVar;
                                            dzlmVar22.b(dzleVarN22.a()).get(j22, TimeUnit.MILLISECONDS);
                                            while (this.p.getAndDecrement() > 0) {
                                            }
                                            if (m()) {
                                            }
                                            while (this.q.getAndDecrement() > 0) {
                                            }
                                            while (this.r.getAndDecrement() > 0) {
                                            }
                                            if (z2) {
                                            }
                                        }
                                    } catch (FileNotFoundException unused2) {
                                        z = z3;
                                    }
                                    dzmuVar.a.mkdirs();
                                    z3 = z;
                                }
                                if (i >= dzmyVar.c) {
                                    fehpVar.copyOnWrite();
                                    fehs fehsVar4 = (fehs) fehpVar.instance;
                                    fehsVar4.c = 4;
                                    fehsVar4.b |= 1;
                                    fehsVar = (fehs) fehpVar.build();
                                } else {
                                    fehpVar.copyOnWrite();
                                    fehs fehsVar5 = (fehs) fehpVar.instance;
                                    fehsVar5.c = 3;
                                    fehsVar5.b |= 1;
                                    fehsVar = (fehs) fehpVar.build();
                                }
                            } else {
                                z = z3;
                                if (i >= dzmyVar.c) {
                                }
                            }
                        } else {
                            z = true;
                            fehpVar.copyOnWrite();
                            fehs fehsVar6 = (fehs) fehpVar.instance;
                            fehsVar6.c = 6;
                            fehsVar6.b |= 1;
                            fehsVar = (fehs) fehpVar.build();
                        }
                        feho fehoVar222 = (feho) fehuVar.toBuilder();
                        fehoVar222.copyOnWrite();
                        fehu fehuVar3222 = (fehu) fehoVar222.instance;
                        fehsVar.getClass();
                        fehuVar3222.l = fehsVar;
                        fehuVar3222.b |= 2048;
                        fehuVar2 = (fehu) fehoVar222.build();
                        int iA2222 = fehr.a(fehsVar.c);
                        z2 = (iA2222 != 0 && iA2222 == 5) ? z : false;
                    }
                    long j222 = !ecem.g() ? ((dznl) this.t.b()).b : ((dznl) this.t.b()).c;
                    dzlm dzlmVar222 = this.k;
                    dzle dzleVarN222 = dzlf.n();
                    feiw feiwVar222 = (feiw) feix.a.createBuilder();
                    feiwVar222.copyOnWrite();
                    feix feixVar222 = (feix) feiwVar222.instance;
                    fehuVar2.getClass();
                    feixVar222.i = fehuVar2;
                    feixVar222.b |= 64;
                    dzleVarN222.f((feix) feiwVar222.build());
                    ((dzkw) dzleVarN222).g = dziiVar;
                    dzleVarN222.b(dzmtVar.e());
                    dzleVarN222.g(((Boolean) this.v.b()).booleanValue());
                    dzleVarN222.e(((Long) this.w.b()).intValue());
                    ((dzkw) dzleVarN222).e = dzokVar;
                    dzlmVar222.b(dzleVarN222.a()).get(j222, TimeUnit.MILLISECONDS);
                    while (this.p.getAndDecrement() > 0) {
                        o(3, dzmtVar);
                    }
                    if (m() && !this.c.getAndSet(z)) {
                        p(6, dzmtVar, ((dzmy) this.e.b()).f);
                    }
                    while (this.q.getAndDecrement() > 0) {
                        o(4, dzmtVar);
                    }
                    while (this.r.getAndDecrement() > 0) {
                        o(5, dzmtVar);
                    }
                    if (z2) {
                        return;
                    }
                    dzmtVar.f();
                    return;
                }
                fehpVar.copyOnWrite();
                fehs fehsVar7 = (fehs) fehpVar.instance;
                fehsVar7.c = 2;
                fehsVar7.b |= 1;
                fehsVar = (fehs) fehpVar.build();
            } else {
                fehp fehpVar2 = (fehp) fehs.a.createBuilder();
                fehpVar2.copyOnWrite();
                fehs fehsVar8 = (fehs) fehpVar2.instance;
                fehsVar8.c = 1;
                fehsVar8.b |= 1;
                fehsVar = (fehs) fehpVar2.build();
            }
            z = true;
            feho fehoVar2222 = (feho) fehuVar.toBuilder();
            fehoVar2222.copyOnWrite();
            fehu fehuVar32222 = (fehu) fehoVar2222.instance;
            fehsVar.getClass();
            fehuVar32222.l = fehsVar;
            fehuVar32222.b |= 2048;
            fehuVar2 = (fehu) fehoVar2222.build();
            int iA22222 = fehr.a(fehsVar.c);
            if (iA22222 != 0) {
            }
            long j2222 = !ecem.g() ? ((dznl) this.t.b()).b : ((dznl) this.t.b()).c;
            dzlm dzlmVar2222 = this.k;
            dzle dzleVarN2222 = dzlf.n();
            feiw feiwVar2222 = (feiw) feix.a.createBuilder();
            feiwVar2222.copyOnWrite();
            feix feixVar2222 = (feix) feiwVar2222.instance;
            fehuVar2.getClass();
            feixVar2222.i = fehuVar2;
            feixVar2222.b |= 64;
            dzleVarN2222.f((feix) feiwVar2222.build());
            ((dzkw) dzleVarN2222).g = dziiVar;
            dzleVarN2222.b(dzmtVar.e());
            dzleVarN2222.g(((Boolean) this.v.b()).booleanValue());
            dzleVarN2222.e(((Long) this.w.b()).intValue());
            ((dzkw) dzleVarN2222).e = dzokVar;
            dzlmVar2222.b(dzleVarN2222.a()).get(j2222, TimeUnit.MILLISECONDS);
            while (this.p.getAndDecrement() > 0) {
            }
            if (m()) {
                p(6, dzmtVar, ((dzmy) this.e.b()).f);
            }
            while (this.q.getAndDecrement() > 0) {
            }
            while (this.r.getAndDecrement() > 0) {
            }
            if (z2) {
            }
        } else {
            z = true;
            fehuVar2 = fehuVar;
        }
        long j22222 = !ecem.g() ? ((dznl) this.t.b()).b : ((dznl) this.t.b()).c;
        dzlm dzlmVar22222 = this.k;
        dzle dzleVarN22222 = dzlf.n();
        feiw feiwVar22222 = (feiw) feix.a.createBuilder();
        feiwVar22222.copyOnWrite();
        feix feixVar22222 = (feix) feiwVar22222.instance;
        fehuVar2.getClass();
        feixVar22222.i = fehuVar2;
        feixVar22222.b |= 64;
        dzleVarN22222.f((feix) feiwVar22222.build());
        ((dzkw) dzleVarN22222).g = dziiVar;
        dzleVarN22222.b(dzmtVar.e());
        dzleVarN22222.g(((Boolean) this.v.b()).booleanValue());
        dzleVarN22222.e(((Long) this.w.b()).intValue());
        ((dzkw) dzleVarN22222).e = dzokVar;
        dzlmVar22222.b(dzleVarN22222.a()).get(j22222, TimeUnit.MILLISECONDS);
        while (this.p.getAndDecrement() > 0) {
        }
        if (m()) {
        }
        while (this.q.getAndDecrement() > 0) {
        }
        while (this.r.getAndDecrement() > 0) {
        }
        if (z2) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean m() {
        return ((dzmy) this.e.b()).b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [fcsu, java.lang.Object] */
    @Override // defpackage.dzlo
    public final void n() {
        ((dznq) ((ejwt) this.l).a.b()).a(this);
        this.m.a(this);
        this.n.a(this);
        q(3, this.p);
        eork.n(new eooy() { // from class: dzng
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooy
            public final ListenableFuture a() {
                dznj dznjVar = this.a;
                return (!dznjVar.m() || dznjVar.c.getAndSet(true)) ? eorv.a : dznjVar.p(6, (dzmt) dznjVar.b.b(), ((dzmy) dznjVar.e.b()).f);
            }
        }, this.j);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ListenableFuture o(int i, dzmt dzmtVar) {
        return p(i, dzmtVar, dzmtVar.d() / 100.0f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ListenableFuture p(int i, dzmt dzmtVar, float f) {
        if (!dzmtVar.c()) {
            return eorv.a;
        }
        if (!this.o.a(f).a()) {
            return eorv.a;
        }
        dzlm dzlmVar = this.k;
        dzle dzleVarN = dzlf.n();
        feiw feiwVar = (feiw) feix.a.createBuilder();
        feip feipVar = (feip) feit.a.createBuilder();
        float f2 = 1.0f / f;
        feipVar.copyOnWrite();
        feit feitVar = (feit) feipVar.instance;
        feitVar.b |= 2;
        feitVar.d = (int) f2;
        feipVar.copyOnWrite();
        feit feitVar2 = (feit) feipVar.instance;
        feitVar2.c = i - 1;
        feitVar2.b |= 1;
        feiwVar.copyOnWrite();
        feix feixVar = (feix) feiwVar.instance;
        feit feitVar3 = (feit) feipVar.build();
        feitVar3.getClass();
        feixVar.y = feitVar3;
        feixVar.b |= 16777216;
        dzleVarN.f((feix) feiwVar.build());
        return dzlmVar.b(dzleVarN.a());
    }

    @Override // defpackage.dzjg
    public final /* synthetic */ void b(Activity activity) {
    }

    @Override // defpackage.dzjg
    public final /* synthetic */ void c(Activity activity) {
    }

    @Override // defpackage.dzjg
    public final /* synthetic */ void g(Activity activity) {
    }

    @Override // defpackage.dzjg
    public final /* synthetic */ void h(int i) {
    }

    @Override // defpackage.dzix
    public final /* synthetic */ void j(dzfh dzfhVar) {
    }

    @Override // defpackage.dzjg
    public final /* synthetic */ void e(Activity activity, Bundle bundle) {
    }
}
