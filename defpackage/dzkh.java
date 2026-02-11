package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.os.health.SystemHealthManager;
import android.util.Base64;
import com.google.common.util.concurrent.ListenableFuture;
import j$.util.DesugarCollections;
import j$.util.Objects;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.IOException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dzkh extends dzkf implements dzjg, dzix, dzlo {
    final AtomicBoolean a = new AtomicBoolean();
    private final Context b;
    private final dzjh c;
    private final Executor d;
    private final dzkt e;
    private final fcsu f;
    private final dzlm g;
    private final AtomicBoolean h;
    private final dzjd i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r12v0, resolved type: java.util.concurrent.Executor */
    /* JADX WARN: Multi-variable type inference failed */
    public dzkh(dzln dzlnVar, Context context, dzjh dzjhVar, dzjd dzjdVar, eosd eosdVar, eygg<dzkd> eyggVar, dzkt dzktVar, fcsu<dzka> fcsuVar, fcsu<fehf> fcsuVar2, Executor executor) {
        new ConcurrentHashMap();
        this.h = new AtomicBoolean(false);
        this.i = dzjdVar;
        this.g = dzlnVar.a(executor, eyggVar, fcsuVar2);
        this.b = context;
        this.c = dzjhVar;
        this.d = Build.VERSION.SDK_INT < 31 ? executor : eosdVar;
        this.e = dzktVar;
        this.f = fcsuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0588  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008b A[Catch: all -> 0x05ca, TryCatch #3 {, blocks: (B:8:0x0014, B:14:0x0043, B:17:0x0047, B:20:0x004d, B:27:0x0084, B:72:0x011d, B:30:0x008b, B:32:0x0091, B:34:0x0099, B:37:0x00a0, B:39:0x00a6, B:40:0x00a8, B:42:0x00af, B:44:0x00ba, B:46:0x00c0, B:48:0x00cb, B:50:0x00d1, B:52:0x00dc, B:54:0x00e2, B:56:0x00ed, B:58:0x00f3, B:60:0x00fa, B:62:0x00fe, B:64:0x0102, B:67:0x0109, B:69:0x010f, B:71:0x011a, B:24:0x0058, B:25:0x006a, B:11:0x002e), top: B:221:0x0014, inners: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ ListenableFuture k(dzkh dzkhVar, fecr fecrVar, dzfh dzfhVar) throws IOException {
        int i;
        Object objM;
        dzxn dzxnVar;
        fecr fecrVar2;
        dzks dzksVar;
        feeg feegVar;
        boolean zCommit;
        ekrg ekrgVar;
        feix feixVar;
        Long l;
        Long l2;
        Long l3;
        Long l4;
        fedk fedkVar;
        Integer num;
        int length;
        if (!dzkhVar.g.c(null)) {
            return eorv.a;
        }
        ecem.b();
        dzkt dzktVar = dzkhVar.e;
        synchronized (dzktVar) {
            dzvl dzvlVar = dzktVar.a;
            evuo parserForType = dzxn.a.getParserForType();
            ecem.b();
            byte[] bArrDecode = !dqyw.h(dzvlVar.a) ? null : Base64.decode(((SharedPreferences) dzvlVar.b.b()).getString("primes.battery.snapshot", ""), 0);
            if (bArrDecode == null || (length = bArrDecode.length) == 0) {
                objM = null;
                dzxnVar = (dzxn) objM;
                if (dzxnVar == null) {
                    dzksVar = null;
                } else {
                    if ((dzxnVar.b & 32) != 0) {
                        fecr fecrVarB = fecr.b(dzxnVar.h);
                        if (fecrVarB == null) {
                            fecrVarB = fecr.UNKNOWN;
                        }
                        fecrVar2 = fecrVarB;
                    } else {
                        fecrVar2 = null;
                    }
                    fedk fedkVar2 = dzxnVar.c;
                    if (fedkVar2 == null) {
                        fedkVar2 = fedk.a;
                    }
                    fedk fedkVar3 = fedkVar2;
                    Long lValueOf = (dzxnVar.b & 2) != 0 ? Long.valueOf(dzxnVar.d) : null;
                    Long lValueOf2 = (dzxnVar.b & 4) != 0 ? Long.valueOf(dzxnVar.e) : null;
                    Long lValueOf3 = (dzxnVar.b & 8) != 0 ? Long.valueOf(dzxnVar.f) : null;
                    Long lValueOf4 = (dzxnVar.b & 16) != 0 ? Long.valueOf(dzxnVar.g) : null;
                    int i2 = dzxnVar.b;
                    String str = (i2 & 64) != 0 ? dzxnVar.i : null;
                    if ((i2 & 256) != 0) {
                        feeg feegVar2 = dzxnVar.j;
                        if (feegVar2 == null) {
                            feegVar2 = feeg.a;
                        }
                        feegVar = feegVar2;
                    } else {
                        feegVar = null;
                    }
                    dzksVar = new dzks(fedkVar3, lValueOf, lValueOf2, lValueOf3, lValueOf4, fecrVar2, str, feegVar, (dzxnVar.b & 512) != 0 ? Integer.valueOf(dzxnVar.k) : null);
                }
            } else {
                if (bArrDecode[0] == 1) {
                    try {
                        objM = parserForType.m(bArrDecode, 1, length - 1, evrr.a());
                    } catch (evtj e) {
                        ((ekrd) ((ekrd) ((ekrd) dzfq.a.j()).g(e)).h("com/google/android/libraries/performance/primes/persistent/PersistentStorage", "readProto", 'Q', "PersistentStorage.java")).q("failure reading proto");
                    }
                    dzxnVar = (dzxn) objM;
                    if (dzxnVar == null) {
                    }
                } else {
                    ((ekrd) ((ekrd) dzfq.a.j()).h("com/google/android/libraries/performance/primes/persistent/PersistentStorage", "readProto", 84, "PersistentStorage.java")).q("wrong header");
                }
                objM = null;
                dzxnVar = (dzxn) objM;
                if (dzxnVar == null) {
                }
            }
        }
        dzka dzkaVar = (dzka) dzkhVar.f.b();
        fcsu fcsuVar = dzkaVar.d;
        ((dzkd) fcsuVar.b()).f();
        diep diepVar = dzkaVar.b;
        Long lValueOf5 = Long.valueOf(diepVar.a());
        Long lValueOf6 = Long.valueOf(diepVar.f().toEpochMilli());
        SystemHealthManager systemHealthManagerM167m = aky$$ExternalSyntheticApiModelOutline0.m167m(dzkaVar.a.a.getSystemService("systemhealth"));
        dzks dzksVarA = dzjz.a(lValueOf5, lValueOf6, systemHealthManagerM167m != null ? systemHealthManagerM167m.takeMyUidSnapshot() : null, fecrVar, ((dzkd) fcsuVar.b()).d().d(), dzkaVar);
        dzkt dzktVar2 = dzkhVar.e;
        synchronized (dzktVar2) {
            dzxm dzxmVar = (dzxm) dzxn.a.createBuilder();
            fedk fedkVar4 = dzksVarA.a;
            if (fedkVar4 != null) {
                dzxmVar.copyOnWrite();
                dzxn dzxnVar2 = (dzxn) dzxmVar.instance;
                dzxnVar2.c = fedkVar4;
                dzxnVar2.b |= 1;
            }
            Long l5 = dzksVarA.b;
            if (l5 != null) {
                long jLongValue = l5.longValue();
                dzxmVar.copyOnWrite();
                dzxn dzxnVar3 = (dzxn) dzxmVar.instance;
                dzxnVar3.b |= 2;
                dzxnVar3.d = jLongValue;
            }
            Long l6 = dzksVarA.c;
            if (l6 != null) {
                long jLongValue2 = l6.longValue();
                dzxmVar.copyOnWrite();
                dzxn dzxnVar4 = (dzxn) dzxmVar.instance;
                dzxnVar4.b |= 4;
                dzxnVar4.e = jLongValue2;
            }
            Long l7 = dzksVarA.d;
            if (l7 != null) {
                long jLongValue3 = l7.longValue();
                dzxmVar.copyOnWrite();
                dzxn dzxnVar5 = (dzxn) dzxmVar.instance;
                dzxnVar5.b |= 8;
                dzxnVar5.f = jLongValue3;
            }
            Long l8 = dzksVarA.e;
            if (l8 != null) {
                long jLongValue4 = l8.longValue();
                dzxmVar.copyOnWrite();
                dzxn dzxnVar6 = (dzxn) dzxmVar.instance;
                dzxnVar6.b |= 16;
                dzxnVar6.g = jLongValue4;
            }
            fecr fecrVar3 = dzksVarA.f;
            if (fecrVar3 != null) {
                int i3 = fecrVar3.h;
                dzxmVar.copyOnWrite();
                dzxn dzxnVar7 = (dzxn) dzxmVar.instance;
                dzxnVar7.b |= 32;
                dzxnVar7.h = i3;
            }
            String str2 = dzksVarA.g;
            if (str2 != null) {
                dzxmVar.copyOnWrite();
                dzxn dzxnVar8 = (dzxn) dzxmVar.instance;
                dzxnVar8.b |= 64;
                dzxnVar8.i = str2;
            }
            feeg feegVar3 = dzksVarA.h;
            if (feegVar3 != null) {
                dzxmVar.copyOnWrite();
                dzxn dzxnVar9 = (dzxn) dzxmVar.instance;
                dzxnVar9.j = feegVar3;
                dzxnVar9.b |= 256;
            }
            Integer num2 = dzksVarA.i;
            if (num2 != null) {
                int iIntValue = num2.intValue();
                dzxmVar.copyOnWrite();
                dzxn dzxnVar10 = (dzxn) dzxmVar.instance;
                dzxnVar10.b |= 512;
                dzxnVar10.k = iIntValue;
            }
            dzvl dzvlVar2 = dzktVar2.a;
            dzxn dzxnVar11 = (dzxn) dzxmVar.build();
            dzxnVar11.getClass();
            byte[] byteArray = dzxnVar11.toByteArray();
            ecem.b();
            if (dqyw.h(dzvlVar2.a)) {
                int length2 = byteArray.length;
                byte[] bArr = new byte[length2 + 1];
                bArr[0] = 1;
                System.arraycopy(byteArray, 0, bArr, 1, length2);
                zCommit = ((SharedPreferences) dzvlVar2.b.b()).edit().putString("primes.battery.snapshot", Base64.encodeToString(bArr, 0)).commit();
            } else {
                zCommit = false;
            }
        }
        if (!zCommit) {
            dzkhVar.c.b(dzkhVar);
            dzkt dzktVar3 = dzkhVar.e;
            synchronized (dzktVar3) {
                dzvl dzvlVar3 = dzktVar3.a;
                ecem.b();
                if (dqyw.h(dzvlVar3.a)) {
                    ((SharedPreferences) dzvlVar3.b.b()).edit().remove("primes.battery.snapshot").commit();
                }
            }
            throw new IOException("Failure storing persistent snapshot and helper data");
        }
        ekrg ekrgVar2 = dzfq.a;
        ((ekrd) ((ekrd) ekrgVar2.g()).h("com/google/android/libraries/performance/primes/metrics/battery/BatteryMetricServiceImpl", "captureAndLog", 320, "BatteryMetricServiceImpl.java")).D("log start: %s\nend: %s", dzksVar, dzksVarA);
        dzka dzkaVar2 = (dzka) dzkhVar.f.b();
        if (dzksVar != null) {
            if (!Objects.equals(dzksVar.d, dzksVarA.d) || !Objects.equals(dzksVar.e, dzksVarA.e) || (l = dzksVar.b) == null || (l2 = dzksVar.c) == null || (l3 = dzksVarA.b) == null || (l4 = dzksVarA.c) == null) {
                ekrgVar = ekrgVar2;
            } else {
                long jLongValue5 = l3.longValue() - l.longValue();
                ekrgVar = ekrgVar2;
                long jLongValue6 = l4.longValue() - l2.longValue();
                if (jLongValue6 > 0) {
                    long jAbs = Math.abs(jLongValue5 - jLongValue6);
                    if (jAbs >= 25) {
                        if (jAbs / jLongValue6 <= 3.472222222222222E-5d) {
                        }
                        feixVar = null;
                    }
                    dzku dzkuVar = dzkaVar2.a;
                    fedk fedkVarH = dzkq.h(dzksVarA.a, dzksVar.a);
                    if (fedkVarH == null) {
                        fedkVar = null;
                    } else {
                        fedj fedjVar = (fedj) fedkVarH.toBuilder();
                        dzkj dzkjVar = dzkuVar.b;
                        DesugarCollections.unmodifiableList(((fedk) fedjVar.instance).h);
                        for (int i4 = 0; i4 < ((fedk) fedjVar.instance).h.size(); i4++) {
                            fedjVar.u(i4, dzkjVar.c(fedjVar.e(i4)));
                        }
                        DesugarCollections.unmodifiableList(((fedk) fedjVar.instance).i);
                        for (int i5 = 0; i5 < ((fedk) fedjVar.instance).i.size(); i5++) {
                            fedjVar.v(i5, dzkjVar.c(fedjVar.f(i5)));
                        }
                        DesugarCollections.unmodifiableList(((fedk) fedjVar.instance).j);
                        for (int i6 = 0; i6 < ((fedk) fedjVar.instance).j.size(); i6++) {
                            fedjVar.w(i6, dzkjVar.c(fedjVar.g(i6)));
                        }
                        DesugarCollections.unmodifiableList(((fedk) fedjVar.instance).k);
                        for (int i7 = 0; i7 < ((fedk) fedjVar.instance).k.size(); i7++) {
                            fedjVar.t(i7, dzkjVar.c(fedjVar.d(i7)));
                        }
                        DesugarCollections.unmodifiableList(((fedk) fedjVar.instance).l);
                        for (int i8 = 0; i8 < ((fedk) fedjVar.instance).l.size(); i8++) {
                            fedjVar.s(i8, dzkjVar.c(fedjVar.c(i8)));
                        }
                        DesugarCollections.unmodifiableList(((fedk) fedjVar.instance).m);
                        for (int i9 = 0; i9 < ((fedk) fedjVar.instance).m.size(); i9++) {
                            fedjVar.q(i9, dzkjVar.c(fedjVar.a(i9)));
                        }
                        DesugarCollections.unmodifiableList(((fedk) fedjVar.instance).o);
                        for (i = 0; i < ((fedk) fedjVar.instance).o.size(); i++) {
                            fedjVar.r(i, dzkjVar.c(fedjVar.b(i)));
                        }
                        fedkVar = (fedk) fedjVar.build();
                    }
                    if (fedkVar == null) {
                        ((ekrd) ((ekrd) ekrgVar.e()).h("com/google/android/libraries/performance/primes/metrics/battery/BatteryCapture", "createBatteryMetric", 151, "BatteryCapture.java")).q("null diff");
                    } else if ((fedkVar.b & 1) == 0 || fedkVar.d <= 0) {
                        ((ekrd) ((ekrd) ekrgVar.e()).h("com/google/android/libraries/performance/primes/metrics/battery/BatteryCapture", "createBatteryMetric", 155, "BatteryCapture.java")).q("invalid realtime");
                    } else {
                        fecp fecpVar = (fecp) fecs.a.createBuilder();
                        long jLongValue7 = l3.longValue() - l.longValue();
                        fecpVar.copyOnWrite();
                        fecs fecsVar = (fecs) fecpVar.instance;
                        fecsVar.b |= 64;
                        fecsVar.i = jLongValue7;
                        fecr fecrVar4 = dzksVar.f;
                        if (fecrVar4 != null) {
                            fecpVar.copyOnWrite();
                            fecs fecsVar2 = (fecs) fecpVar.instance;
                            fecsVar2.c = fecrVar4.h;
                            fecsVar2.b |= 1;
                        }
                        String str3 = dzksVar.g;
                        if (str3 != null) {
                            fecpVar.copyOnWrite();
                            fecs fecsVar3 = (fecs) fecpVar.instance;
                            fecsVar3.b |= 8;
                            fecsVar3.f = str3;
                        }
                        feeg feegVar4 = dzksVar.h;
                        if (feegVar4 != null) {
                            fecpVar.copyOnWrite();
                            fecs fecsVar4 = (fecs) fecpVar.instance;
                            fecsVar4.g = feegVar4;
                            fecsVar4.b |= 16;
                        }
                        fecr fecrVar5 = dzksVarA.f;
                        if (fecrVar5 != null) {
                            fecpVar.copyOnWrite();
                            fecs fecsVar5 = (fecs) fecpVar.instance;
                            fecsVar5.h = fecrVar5.h;
                            fecsVar5.b |= 32;
                        }
                        long jLongValue8 = l3.longValue();
                        fecpVar.copyOnWrite();
                        fecs fecsVar6 = (fecs) fecpVar.instance;
                        fecsVar6.b |= 256;
                        fecsVar6.k = jLongValue8;
                        Integer num3 = dzksVar.i;
                        if (num3 != null && (num = dzksVarA.i) != null) {
                            int iIntValue2 = num.intValue() - num3.intValue();
                            fecpVar.copyOnWrite();
                            fecs fecsVar7 = (fecs) fecpVar.instance;
                            fecsVar7.b |= 512;
                            fecsVar7.l = iIntValue2;
                        }
                        fecpVar.copyOnWrite();
                        fecs fecsVar8 = (fecs) fecpVar.instance;
                        fecsVar8.j = fedkVar;
                        fecsVar8.b |= 128;
                        feiw feiwVar = (feiw) feix.a.createBuilder();
                        fect fectVar = (fect) fecu.a.createBuilder();
                        fectVar.copyOnWrite();
                        fecu fecuVar = (fecu) fectVar.instance;
                        fecs fecsVar9 = (fecs) fecpVar.build();
                        fecsVar9.getClass();
                        fecuVar.c = fecsVar9;
                        fecuVar.b |= 1;
                        feiwVar.copyOnWrite();
                        feix feixVar2 = (feix) feiwVar.instance;
                        fecu fecuVar2 = (fecu) fectVar.build();
                        fecuVar2.getClass();
                        feixVar2.k = fecuVar2;
                        feixVar2.b |= 256;
                        feixVar = (feix) feiwVar.build();
                    }
                    feixVar = null;
                }
            }
            ((ekrd) ((ekrd) ekrgVar.e()).h("com/google/android/libraries/performance/primes/metrics/battery/BatteryCapture", "createBatteryMetric", 146, "BatteryCapture.java")).q("inconsistent stats");
            feixVar = null;
        }
        if (feixVar == null) {
            return eorv.a;
        }
        dzlm dzlmVar = dzkhVar.g;
        String str4 = dzksVarA.g;
        dzle dzleVarN = dzlf.n();
        dzkw dzkwVar = (dzkw) dzleVarN;
        dzkwVar.a = str4;
        dzleVarN.c(true);
        dzleVarN.f(feixVar);
        dzkwVar.b = dzksVarA.h;
        return dzlmVar.b(dzleVarN.a());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final ListenableFuture o(final fecr fecrVar) {
        return eork.n(new eooy() { // from class: dzkg
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooy
            public final ListenableFuture a() {
                return dzkh.k(this.a, fecrVar, null);
            }
        }, this.d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dzjg
    public void a(Activity activity, Bundle bundle) {
        if (this.h.getAndSet(true)) {
            return;
        }
        j(null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dzix
    public void i(dzfh dzfhVar) {
        l();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dzix
    public void j(dzfh dzfhVar) {
        if (this.a.get()) {
            return;
        }
        m();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ListenableFuture<Void> l() {
        if (!dqyw.h(this.b)) {
            return eorv.a;
        }
        try {
            ejwl.l(this.a.getAndSet(false));
            return o(fecr.FOREGROUND_TO_BACKGROUND);
        } catch (Exception e) {
            return eork.h(e);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ListenableFuture<Void> m() {
        if (!dqyw.h(this.b)) {
            return eorv.a;
        }
        if (!this.a.getAndSet(true)) {
            return o(fecr.BACKGROUND_TO_FOREGROUND);
        }
        ((ekrd) ((ekrd) dzfq.a.j()).h("com/google/android/libraries/performance/primes/metrics/battery/BatteryMetricServiceImpl", "onAppToForeground", 141, "BatteryMetricServiceImpl.java")).q("App is already in the foreground.");
        return eork.g();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dzlo
    public void n() {
        this.i.a(this);
        this.c.a(this);
    }

    @Override // defpackage.dzjg
    public /* synthetic */ void b(Activity activity) {
    }

    @Override // defpackage.dzjg
    public /* synthetic */ void c(Activity activity) {
    }

    @Override // defpackage.dzjg
    public /* synthetic */ void d(Activity activity) {
    }

    @Override // defpackage.dzjg
    public /* synthetic */ void f(Activity activity) {
    }

    @Override // defpackage.dzjg
    public /* synthetic */ void g(Activity activity) {
    }

    @Override // defpackage.dzjg
    public /* synthetic */ void h(int i) {
    }

    @Override // defpackage.dzjg
    public /* synthetic */ void e(Activity activity, Bundle bundle) {
    }
}
