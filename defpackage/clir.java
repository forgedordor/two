package defpackage;

import android.app.PendingIntent;
import android.net.ConnectivityManager;
import android.net.NetworkRequest;
import androidx.work.WorkerParameters;
import com.google.common.util.concurrent.ListenableFuture;
import j$.time.Duration;
import j$.util.function.Consumer$CC;
import java.util.ArrayList;
import java.util.function.Consumer;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class clir implements egsc {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/satelliteapi/dunestar/NotifySatelliteConnectionChangeWorker");
    public final clii b;
    public final cqbm c;
    public final egsh d;
    public final Duration e;
    public final fcyh f;
    private final awlc g;
    private final awzf h;
    private final awyu i;
    private final fdjx j;
    private final asal k;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public clir(awlc awlcVar, clii cliiVar, awzf awzfVar, awyu awyuVar, cqbm cqbmVar, egsh egshVar, Duration duration, fdjx fdjxVar, fcyh fcyhVar, asal asalVar) {
        awlcVar.getClass();
        awzfVar.getClass();
        awyuVar.getClass();
        cqbmVar.getClass();
        egshVar.getClass();
        fdjxVar.getClass();
        fcyhVar.getClass();
        this.g = awlcVar;
        this.b = cliiVar;
        this.h = awzfVar;
        this.i = awyuVar;
        this.c = cqbmVar;
        this.d = egshVar;
        this.e = duration;
        this.j = fdjxVar;
        this.f = fcyhVar;
        this.k = asalVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.egsp
    public final /* synthetic */ ListenableFuture a(WorkerParameters workerParameters) {
        return egso.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.egsc, defpackage.egsp
    public final ListenableFuture b(WorkerParameters workerParameters) {
        return auvw.c(this.j, fcyi.a, fdjz.a, new cliq(workerParameters, this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(fcxy fcxyVar) throws Throwable {
        clio clioVar;
        if (fcxyVar instanceof clio) {
            clioVar = (clio) fcxyVar;
            int i = clioVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                clioVar.c = i - Integer.MIN_VALUE;
            } else {
                clioVar = new clio(this, fcxyVar);
            }
        }
        Object objE = clioVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = clioVar.c;
        if (i2 == 0) {
            fctl.b(objE);
            ekrw ekrwVarH = a.h();
            ekrwVarH.X(eksq.a, "BugleSatellite");
            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/satelliteapi/dunestar/NotifySatelliteConnectionChangeWorker", "checkSubscriptionForSatelliteChangeAndNotify", 124, "NotifySatelliteConnectionChangeWorker.kt")).q("checkSubscriptionForSatelliteChangeAndNotify...");
            awzf awzfVar = this.h;
            clioVar.c = 1;
            objE = awzfVar.e(clioVar);
            if (objE == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objE);
        }
        ArrayList<awxn> arrayList = new ArrayList();
        for (Object obj : (Iterable) objE) {
            awxn awxnVar = (awxn) obj;
            if (this.k.a()) {
                awyv awyvVarA = this.i.a(awxnVar);
                ekrw ekrwVarH2 = a.h();
                ekrwVarH2.X(eksq.a, "BugleSatellite");
                ekrd ekrdVar = (ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/satelliteapi/dunestar/NotifySatelliteConnectionChangeWorker", "isSatelliteConnected", 148, "NotifySatelliteConnectionChangeWorker.kt");
                String strH = awxnVar.h();
                ekhx ekhxVarA = awyvVarA.a();
                ekhxVarA.getClass();
                ekrdVar.D("Checking if %s MyIdentity with subIds %s is on satellite", strH, fcva.aF(ekhxVarA, null, null, null, null, 63));
                ekhx<Integer> ekhxVarA2 = awyvVarA.a();
                ekhxVarA2.getClass();
                if (!ekhxVarA2.isEmpty()) {
                    for (Integer num : ekhxVarA2) {
                        cqey cqeyVar = (cqey) this.c.a();
                        num.getClass();
                        if (cqeyVar.v(num.intValue())) {
                            arrayList.add(obj);
                            break;
                        }
                    }
                }
            } else {
                ekhx<Integer> ekhxVarA3 = this.i.a(awxnVar).a();
                ekhxVarA3.getClass();
                if (!ekhxVarA3.isEmpty()) {
                    for (Integer num2 : ekhxVarA3) {
                        cqey cqeyVar2 = (cqey) this.c.a();
                        num2.getClass();
                        if (cqeyVar2.v(num2.intValue())) {
                            arrayList.add(obj);
                            break;
                            break;
                        }
                    }
                }
            }
        }
        if (arrayList.isEmpty()) {
            ekrw ekrwVarJ = a.j();
            ekrwVarJ.X(eksq.a, "BugleSatellite");
            ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/satelliteapi/dunestar/NotifySatelliteConnectionChangeWorker", "checkSubscriptionForSatelliteChangeAndNotify", 129, "NotifySatelliteConnectionChangeWorker.kt")).q("Could not find subscription for satellite connection");
            this.b.b();
        }
        for (final awxn awxnVar2 : arrayList) {
            this.g.d(new Consumer() { // from class: clil
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Consumer
                /* renamed from: accept */
                public final void z(Object obj2) {
                    cliu cliuVar = (cliu) obj2;
                    cliuVar.getClass();
                    cliuVar.c(awxnVar2.b());
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    return Consumer$CC.$default$andThen(this, consumer);
                }
            });
            clii cliiVar = this.b;
            awxnVar2.getClass();
            NetworkRequest networkRequestC = clii.c(1, null);
            PendingIntent pendingIntentD = clii.d(cliiVar, awxnVar2.b(), "com.google.android.apps.messaging.shared.satelliteapi.dunestar.ACTION_LOST_SATELLITE_NEW_WIFI_CONNECTION", 2);
            ConnectivityManager connectivityManager = cliiVar.a;
            connectivityManager.registerNetworkCallback(networkRequestC, pendingIntentD);
            ekqg ekqgVarListIterator = cliiVar.b.a(awxnVar2).a().listIterator();
            ekqgVarListIterator.getClass();
            while (ekqgVarListIterator.hasNext()) {
                Integer num3 = (Integer) ekqgVarListIterator.next();
                connectivityManager.registerNetworkCallback(clii.c(0, num3), cliiVar.a(awxnVar2.b(), num3, "com.google.android.apps.messaging.shared.satelliteapi.dunestar.ACTION_LOST_SATELLITE_NEW_CELLULAR_CONNECTION"));
            }
            ekrw ekrwVarH3 = a.h();
            ekrwVarH3.X(eksq.a, "BugleSatellite");
            ((ekrd) ekrwVarH3.h("com/google/android/apps/messaging/shared/satelliteapi/dunestar/NotifySatelliteConnectionChangeWorker", "checkSubscriptionForSatelliteChangeAndNotify", 138, "NotifySatelliteConnectionChangeWorker.kt")).t("Found MyIdentity on satellite. Token: %s ", awxnVar2.b().b);
        }
        return new qao();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(String str, fcxy fcxyVar) {
        clip clipVar;
        final axcm axcmVarA;
        if (fcxyVar instanceof clip) {
            clipVar = (clip) fcxyVar;
            int i = clipVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                clipVar.c = i - Integer.MIN_VALUE;
            } else {
                clipVar = new clip(this, fcxyVar);
            }
        }
        Object objG = clipVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = clipVar.c;
        if (i2 == 0) {
            fctl.b(objG);
            if (str == null) {
                ekrw ekrwVarJ = a.j();
                ekrwVarJ.X(eksq.a, "BugleSatellite");
                ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/satelliteapi/dunestar/NotifySatelliteConnectionChangeWorker", "notifyOnNewInServiceTerrestrialConnection", 87, "NotifySatelliteConnectionChangeWorker.kt")).q("Serialized MyIdentityToken was null");
                return new qam();
            }
            awzf awzfVar = this.h;
            axcmVarA = axcm.a(str);
            clipVar.d = axcmVarA;
            clipVar.c = 1;
            objG = awzfVar.g(axcmVarA, clipVar);
            if (objG == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            axcmVarA = clipVar.d;
            fctl.b(objG);
        }
        awxn awxnVar = (awxn) objG;
        this.g.d(new Consumer() { // from class: clik
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Consumer
            /* renamed from: accept */
            public final void z(Object obj) {
                cliu cliuVar = (cliu) obj;
                cliuVar.getClass();
                axcm axcmVar = axcmVarA;
                axcmVar.getClass();
                cliuVar.d(axcmVar);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
        clii cliiVar = this.b;
        awxnVar.getClass();
        ekqg ekqgVarListIterator = cliiVar.b.a(awxnVar).a().listIterator();
        ekqgVarListIterator.getClass();
        while (ekqgVarListIterator.hasNext()) {
            Integer num = (Integer) ekqgVarListIterator.next();
            ConnectivityManager connectivityManager = cliiVar.a;
            connectivityManager.unregisterNetworkCallback(clii.d(cliiVar, awxnVar.b(), "com.google.android.apps.messaging.shared.satelliteapi.dunestar.ACTION_LOST_SATELLITE_NEW_WIFI_CONNECTION", 2));
            connectivityManager.unregisterNetworkCallback(cliiVar.a(awxnVar.b(), num, "com.google.android.apps.messaging.shared.satelliteapi.dunestar.ACTION_LOST_SATELLITE_NEW_CELLULAR_CONNECTION"));
        }
        cliiVar.b();
        return new qao();
    }

    @Override // defpackage.egsp
    public final /* synthetic */ void c(egsf egsfVar) {
    }
}
