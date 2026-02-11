package defpackage;

import android.app.NotificationChannel;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Bundle;
import j$.util.Collection;
import j$.util.Objects;
import j$.util.function.Function$CC;
import j$.util.function.Predicate$CC;
import j$.util.stream.Collector;
import j$.util.stream.Stream;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.function.Function;
import java.util.function.Predicate;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cdgl implements cdfg {
    public final Context a;
    public final fcsu b;
    public final fcsu c;
    public final dhes d;
    public final crny e;
    public final fcsu f;
    private final eosc g;
    private final eosc h;
    private final cqhy i;
    private final aqvy j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cdgl(Context context, eosc eoscVar, eosc eoscVar2, fcsu fcsuVar, fcsu fcsuVar2, dhes dhesVar, crny crnyVar, cqhy cqhyVar, aqvy aqvyVar, fcsu fcsuVar3) {
        this.a = context;
        this.g = eoscVar;
        this.h = eoscVar2;
        this.b = fcsuVar;
        this.c = fcsuVar2;
        this.d = dhesVar;
        this.e = crnyVar;
        this.i = cqhyVar;
        this.j = aqvyVar;
        this.f = fcsuVar3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cdfg
    public final eiju b() {
        return eijx.e("");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cdfg
    public final /* synthetic */ eiju c() {
        return cdfd.c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cdfg
    public final eiju d() {
        final cqhy cqhyVar = this.i;
        Callable callable = new Callable() { // from class: cdgi
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                HashMap map = new HashMap();
                map.put("isDeviceConnectedToWifi", String.valueOf(dhhi.b(cqhyVar.a)));
                return map;
            }
        };
        eosc eoscVar = this.h;
        return eijx.i(ekgb.w(eijx.g(callable, eoscVar), eijx.g(new Callable() { // from class: cdge
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX WARN: Removed duplicated region for block: B:13:0x0038  */
            @Override // java.util.concurrent.Callable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object call() throws PackageManager.NameNotFoundException {
                Bundle bundle;
                String string;
                HashMap map = new HashMap();
                Context context = this.a.a;
                try {
                    PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
                    bundle = packageInfo.applicationInfo.metaData;
                    try {
                        string = Arrays.toString(packageInfo.splitNames);
                    } catch (PackageManager.NameNotFoundException unused) {
                        string = "Unable to get package";
                        if (bundle == null) {
                        }
                        map.put("installedSplits", string);
                        map.put("derivedApkId", strValueOf);
                        return map;
                    }
                } catch (PackageManager.NameNotFoundException unused2) {
                    bundle = null;
                }
                String strValueOf = (bundle == null && bundle.containsKey("com.android.vending.derived.apk.id")) ? String.valueOf(bundle.getInt("com.android.vending.derived.apk.id")) : "APK not generated or signed by Play";
                map.put("installedSplits", string);
                map.put("derivedApkId", strValueOf);
                return map;
            }
        }, eoscVar), eijx.g(new Callable() { // from class: cdgh
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.concurrent.Callable
            public final Object call() throws Resources.NotFoundException {
                HashMap map = new HashMap();
                cdgl cdglVar = this.a;
                boolean zJ = ((cgbn) cdglVar.b.b()).J();
                map.put("NotificationsEnabled", String.valueOf(zJ));
                if (zJ) {
                    NotificationChannel notificationChannelF = ((cqzr) cdglVar.c.b()).f();
                    boolean z = false;
                    if (notificationChannelF != null && notificationChannelF.getImportance() > 2) {
                        z = true;
                    }
                    map.put("DefaultNotificationChannelEnabled", String.valueOf(z));
                }
                return map;
            }
        }, eoscVar), eijx.g(new Callable() { // from class: cdgj
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                HashMap map = new HashMap();
                map.put("AndroidId", String.valueOf(devd.b(this.a.a.getContentResolver(), "android_id", 0L)));
                return map;
            }
        }, this.g), ((eoth) ((aqvu) this.j).a.b()).a("bugle.sim_subscription_info_retriever_to_fill_feedback_psd_map") ? eijx.g(new Callable() { // from class: cdgf
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                ekgi ekgiVar = new ekgi();
                cdgl cdglVar = this.a;
                fcsu fcsuVar = cdglVar.f;
                cmmb cmmbVarA = ((cmlb) fcsuVar.b()).a();
                ekgiVar.i("Number of Sim Slots", Integer.toString(cdglVar.e.e()));
                ekgiVar.i("Voice Sim Equal to Data Sim", true != cmmbVarA.c.equals(cmmbVarA.e) ? "False" : "True");
                for (cmmh cmmhVar : ((cmlb) fcsuVar.b()).p()) {
                    ekgiVar.i(String.format("GID%s", Integer.valueOf(cmmhVar.e)), cmmhVar.t);
                }
                return ekgiVar.c();
            }
        }, eoscVar) : eijx.g(new Callable() { // from class: cdgg
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                cdgl cdglVar = this.a;
                crny crnyVar = cdglVar.e;
                return ekgp.n("Number of Sim Slots", Integer.toString(crnyVar.e()), "Voice Sim Equal to Data Sim", crnyVar.b() == crnyVar.d() ? "True" : "False", "GID1", cdglVar.d.i());
            }
        }, eoscVar), eijx.e(ekoj.a))).h(new ejvr() { // from class: cdgb
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                Stream streamFilter = Collection.EL.stream((List) obj).filter(new Predicate() { // from class: cdgk
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Predicate and(Predicate predicate) {
                        return Predicate$CC.$default$and(this, predicate);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Predicate
                    /* renamed from: negate */
                    public final /* synthetic */ Predicate mo538negate() {
                        return Predicate$CC.$default$negate(this);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Predicate or(Predicate predicate) {
                        return Predicate$CC.$default$or(this, predicate);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj2) {
                        return Objects.nonNull((Map) obj2);
                    }
                });
                int i = ekgb.d;
                Collector collector = ekcv.a;
                return (List) Collection.EL.stream((ekgb) streamFilter.collect(collector)).map(new Function() { // from class: cdgc
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj2) {
                        return cdfd.a((Map) obj2);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                }).flatMap(new Function() { // from class: cdgd
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj2) {
                        return Collection.EL.stream((ekgb) obj2);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                }).collect(collector);
            }
        }, eoscVar);
    }
}
