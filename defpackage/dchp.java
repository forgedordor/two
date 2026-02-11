package defpackage;

import android.app.ActivityManager;
import android.app.Application;
import android.app.PendingIntent;
import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import com.android.vcard.VCardConfig;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.BaseGmsClient;
import com.google.android.gms.common.internal.ConnectionTelemetryConfiguration;
import com.google.android.gms.common.internal.MethodInvocation;
import com.google.android.gms.common.internal.RootTelemetryConfiguration;
import com.google.android.gms.common.internal.TelemetryData;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class dchp implements Handler.Callback {
    public static dchp d;
    public final Context g;
    public final dcdt h;
    public final dckx i;
    public final Handler o;
    public volatile boolean p;
    private TelemetryData r;
    private dclr s;
    public static final Status a = new Status(4, "Sign-out occurred while this API call was in progress.");
    public static final Status b = new Status(4, "The user must be signed in to make this API call.");
    public static final Object c = new Object();
    private static volatile boolean q = false;
    public long e = 10000;
    public boolean f = false;
    public final AtomicInteger j = new AtomicInteger(1);
    public final AtomicInteger k = new AtomicInteger(0);
    public final Map l = new ConcurrentHashMap(5, 0.75f, 1);
    public dchc m = null;
    public final Set n = new css();
    private final Set t = new css();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private dchp(Context context, Looper looper, dcdt dcdtVar) {
        this.p = true;
        this.g = context;
        ddmy ddmyVar = new ddmy(looper, this);
        this.o = ddmyVar;
        this.h = dcdtVar;
        this.i = new dckx(dcdtVar);
        if (dcmz.a(context)) {
            this.p = false;
        }
        ddmyVar.sendMessage(ddmyVar.obtainMessage(6));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static Status a(dcgl dcglVar, ConnectionResult connectionResult) {
        return new Status(connectionResult, "API: " + dcglVar.a.c + " is not available on this device. Connection failed with: " + String.valueOf(connectionResult));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static dchp c(Context context) {
        dchp dchpVar;
        HandlerThread handlerThread;
        synchronized (c) {
            if (d == null) {
                synchronized (dckq.b) {
                    handlerThread = dckq.c;
                    if (handlerThread == null) {
                        dckq.c = new HandlerThread("GoogleApiHandler", 9);
                        dckq.c.start();
                        handlerThread = dckq.c;
                    }
                }
                d = new dchp(context.getApplicationContext(), handlerThread.getLooper(), dcdt.a);
            }
            dchpVar = d;
        }
        return dchpVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final dchl j(dcfm dcfmVar) {
        Map map = this.l;
        dcgl dcglVar = dcfmVar.h;
        dchl dchlVar = (dchl) map.get(dcglVar);
        if (dchlVar == null) {
            dchlVar = new dchl(this, dcfmVar);
            map.put(dcglVar, dchlVar);
        }
        if (dchlVar.l()) {
            this.t.add(dcglVar);
        }
        dchlVar.b();
        return dchlVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final dclr k() {
        if (this.s == null) {
            this.s = new dcma(this.g, dcls.a);
        }
        return this.s;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void l() {
        TelemetryData telemetryData = this.r;
        if (telemetryData != null) {
            if (telemetryData.a > 0 || h()) {
                k().a(telemetryData);
            }
            this.r = null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final dchl b(dcgl dcglVar) {
        return (dchl) this.l.get(dcglVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(defr defrVar, int i, dcfm dcfmVar) {
        dchp dchpVar;
        if (i != 0) {
            dcgl dcglVar = dcfmVar.h;
            dcid dcidVar = null;
            if (h()) {
                RootTelemetryConfiguration rootTelemetryConfiguration = dcll.a().a;
                boolean z = true;
                if (rootTelemetryConfiguration != null) {
                    if (rootTelemetryConfiguration.b) {
                        boolean z2 = rootTelemetryConfiguration.c;
                        dchl dchlVarB = b(dcglVar);
                        if (dchlVarB != null) {
                            Object obj = dchlVarB.b;
                            if (obj instanceof BaseGmsClient) {
                                BaseGmsClient baseGmsClient = (BaseGmsClient) obj;
                                if (!baseGmsClient.G() || baseGmsClient.q()) {
                                    z = z2;
                                } else {
                                    ConnectionTelemetryConfiguration connectionTelemetryConfigurationB = dcid.b(dchlVarB, baseGmsClient, i);
                                    if (connectionTelemetryConfigurationB != null) {
                                        dchlVarB.h++;
                                        z = connectionTelemetryConfigurationB.c;
                                    }
                                }
                            }
                        }
                    }
                    dchpVar = this;
                }
                long jCurrentTimeMillis = z ? System.currentTimeMillis() : 0L;
                long jElapsedRealtime = z ? SystemClock.elapsedRealtime() : 0L;
                dchpVar = this;
                dcidVar = new dcid(dchpVar, i, dcglVar, jCurrentTimeMillis, jElapsedRealtime);
            } else {
                dchpVar = this;
            }
            if (dcidVar != null) {
                defv defvVar = defrVar.a;
                final Handler handler = dchpVar.o;
                handler.getClass();
                defvVar.o(new Executor() { // from class: dchf
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.concurrent.Executor
                    public final void execute(Runnable runnable) {
                        handler.post(runnable);
                    }
                }, dcidVar);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e(ConnectionResult connectionResult, int i) {
        if (i(connectionResult, i)) {
            return;
        }
        Handler handler = this.o;
        handler.sendMessage(handler.obtainMessage(5, i, 0, connectionResult));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f() {
        Handler handler = this.o;
        handler.sendMessage(handler.obtainMessage(3));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void g(dchc dchcVar) {
        synchronized (c) {
            if (this.m != dchcVar) {
                this.m = dchcVar;
                this.n.clear();
            }
            this.n.addAll(dchcVar.e);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final boolean h() {
        if (this.f) {
            return false;
        }
        RootTelemetryConfiguration rootTelemetryConfiguration = dcll.a().a;
        if (rootTelemetryConfiguration != null && !rootTelemetryConfiguration.b) {
            return false;
        }
        int iB = this.i.b(203400000);
        return iB == -1 || iB == 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0289  */
    @Override // android.os.Handler.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean handleMessage(Message message) {
        Feature[] featureArrB;
        dchl dchlVar = null;
        switch (message.what) {
            case 1:
                this.e = true == ((Boolean) message.obj).booleanValue() ? 10000L : 300000L;
                Handler handler = this.o;
                handler.removeMessages(12);
                Iterator it = this.l.keySet().iterator();
                while (it.hasNext()) {
                    handler.sendMessageDelayed(handler.obtainMessage(12, (dcgl) it.next()), this.e);
                }
                return true;
            case 2:
                throw null;
            case 3:
                for (dchl dchlVar2 : this.l.values()) {
                    dchlVar2.a();
                    dchlVar2.b();
                }
                return true;
            case 4:
            case 8:
            case 13:
                dcij dcijVar = (dcij) message.obj;
                Map map = this.l;
                dcfm dcfmVar = dcijVar.c;
                dchl dchlVarJ = (dchl) map.get(dcfmVar.h);
                if (dchlVarJ == null) {
                    dchlVarJ = j(dcfmVar);
                }
                if (!dchlVarJ.l() || this.k.get() == dcijVar.b) {
                    dchlVarJ.c(dcijVar.a);
                } else {
                    dcijVar.a.d(a);
                    dchlVarJ.j();
                }
                return true;
            case 5:
                int i = message.arg1;
                ConnectionResult connectionResult = (ConnectionResult) message.obj;
                Iterator it2 = this.l.values().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        dchl dchlVar3 = (dchl) it2.next();
                        if (dchlVar3.e == i) {
                            dchlVar = dchlVar3;
                        }
                    }
                }
                if (dchlVar == null) {
                    Log.wtf("GoogleApiManager", a.e(i, "Could not find API instance ", " while trying to fail enqueued calls."), new Exception());
                } else if (connectionResult.c == 13) {
                    int i2 = dceq.d;
                    dchlVar.d(new Status(17, "Error resolution was canceled by the user, original error message: " + ConnectionResult.a(13) + ": " + connectionResult.e));
                } else {
                    dchlVar.d(a(dchlVar.c, connectionResult));
                }
                return true;
            case 6:
                Context context = this.g;
                if (context.getApplicationContext() instanceof Application) {
                    dcgo.b((Application) context.getApplicationContext());
                    dcgo dcgoVar = dcgo.a;
                    dcgoVar.a(new dchg(this));
                    AtomicBoolean atomicBoolean = dcgoVar.c;
                    if (atomicBoolean.get()) {
                        if (!dcgoVar.c()) {
                            this.e = 300000L;
                        }
                    } else if (!dcnj.b()) {
                        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
                        ActivityManager.getMyMemoryState(runningAppProcessInfo);
                        if (!atomicBoolean.getAndSet(true) && runningAppProcessInfo.importance > 100) {
                            dcgoVar.b.set(true);
                        }
                        if (!dcgoVar.c()) {
                        }
                    }
                }
                return true;
            case 7:
                j((dcfm) message.obj);
                return true;
            case 9:
                Map map2 = this.l;
                if (map2.containsKey(message.obj)) {
                    dchl dchlVar4 = (dchl) map2.get(message.obj);
                    dclh.d(dchlVar4.i.o);
                    if (dchlVar4.f) {
                        dchlVar4.b();
                    }
                }
                return true;
            case 10:
                Set set = this.t;
                csr csrVar = new csr((css) set);
                while (csrVar.hasNext()) {
                    dchl dchlVar5 = (dchl) this.l.remove((dcgl) csrVar.next());
                    if (dchlVar5 != null) {
                        dchlVar5.j();
                    }
                }
                set.clear();
                return true;
            case 11:
                Map map3 = this.l;
                if (map3.containsKey(message.obj)) {
                    dchl dchlVar6 = (dchl) map3.get(message.obj);
                    dchp dchpVar = dchlVar6.i;
                    dclh.d(dchpVar.o);
                    if (dchlVar6.f) {
                        dchlVar6.k();
                        dchlVar6.d(dchpVar.h.g(dchpVar.g) == 18 ? new Status(21, "Connection timed out waiting for Google Play services update to complete.") : new Status(22, "API failed to connect while resuming due to an unknown error."));
                        dchlVar6.b.n("Timing out connection while resuming.");
                    }
                }
                return true;
            case 12:
                Map map4 = this.l;
                if (map4.containsKey(message.obj)) {
                    ((dchl) map4.get(message.obj)).m(true);
                }
                return true;
            case 14:
                dchd dchdVar = (dchd) message.obj;
                dcgl dcglVar = dchdVar.a;
                Map map5 = this.l;
                if (map5.containsKey(dcglVar)) {
                    dchdVar.b.b(Boolean.valueOf(((dchl) map5.get(dcglVar)).m(false)));
                } else {
                    dchdVar.b.b(false);
                }
                return true;
            case 15:
                dchm dchmVar = (dchm) message.obj;
                Map map6 = this.l;
                dcgl dcglVar2 = dchmVar.a;
                if (map6.containsKey(dcglVar2)) {
                    dchl dchlVar7 = (dchl) map6.get(dcglVar2);
                    if (dchlVar7.g.contains(dchmVar) && !dchlVar7.f) {
                        if (dchlVar7.b.p()) {
                            dchlVar7.e();
                        } else {
                            dchlVar7.b();
                        }
                    }
                }
                return true;
            case 16:
                dchm dchmVar2 = (dchm) message.obj;
                Map map7 = this.l;
                dcgl dcglVar3 = dchmVar2.a;
                if (map7.containsKey(dcglVar3)) {
                    dchl dchlVar8 = (dchl) map7.get(dcglVar3);
                    if (dchlVar8.g.remove(dchmVar2)) {
                        Handler handler2 = dchlVar8.i.o;
                        handler2.removeMessages(15, dchmVar2);
                        handler2.removeMessages(16, dchmVar2);
                        Feature feature = dchmVar2.b;
                        Queue<dcgj> queue = dchlVar8.a;
                        ArrayList arrayList = new ArrayList(queue.size());
                        for (dcgj dcgjVar : queue) {
                            if ((dcgjVar instanceof dcgd) && (featureArrB = ((dcgd) dcgjVar).b(dchlVar8)) != null) {
                                int i3 = 0;
                                while (true) {
                                    if (i3 >= featureArrB.length) {
                                        break;
                                    }
                                    if (dclc.a(featureArrB[i3], feature)) {
                                        arrayList.add(dcgjVar);
                                    } else {
                                        i3++;
                                    }
                                }
                            }
                        }
                        int size = arrayList.size();
                        for (int i4 = 0; i4 < size; i4++) {
                            dcgj dcgjVar2 = (dcgj) arrayList.get(i4);
                            queue.remove(dcgjVar2);
                            dcgjVar2.e(new dcgc(feature));
                        }
                    }
                }
                return true;
            case 17:
                l();
                return true;
            case 18:
                dcie dcieVar = (dcie) message.obj;
                long j = dcieVar.c;
                if (j == 0) {
                    k().a(new TelemetryData(dcieVar.b, Arrays.asList(dcieVar.a)));
                } else {
                    TelemetryData telemetryData = this.r;
                    if (telemetryData != null) {
                        List list = telemetryData.b;
                        if (telemetryData.a != dcieVar.b || (list != null && list.size() >= dcieVar.d)) {
                            this.o.removeMessages(17);
                            l();
                        } else {
                            TelemetryData telemetryData2 = this.r;
                            MethodInvocation methodInvocation = dcieVar.a;
                            if (telemetryData2.b == null) {
                                telemetryData2.b = new ArrayList();
                            }
                            telemetryData2.b.add(methodInvocation);
                        }
                    }
                    if (this.r == null) {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(dcieVar.a);
                        this.r = new TelemetryData(dcieVar.b, arrayList2);
                        Handler handler3 = this.o;
                        handler3.sendMessageDelayed(handler3.obtainMessage(17), j);
                    }
                }
                return true;
            case 19:
                this.f = false;
                return true;
            default:
                Log.w("GoogleApiManager", "Unknown message id: " + message.what);
                return false;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final boolean i(ConnectionResult connectionResult, int i) {
        Context context = this.g;
        if (dcnt.a(context)) {
            return false;
        }
        dcdt dcdtVar = this.h;
        PendingIntent pendingIntentJ = connectionResult.b() ? connectionResult.d : dcdtVar.j(context, connectionResult.c, null);
        if (pendingIntentJ == null) {
            return false;
        }
        dcdtVar.f(context, connectionResult.c, PendingIntent.getActivity(context, 0, GoogleApiActivity.a(context, pendingIntentJ, i, true), ddmt.a | VCardConfig.FLAG_CONVERT_PHONETIC_NAME_STRINGS));
        return true;
    }
}
