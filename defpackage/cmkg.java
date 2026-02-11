package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import android.telephony.SubscriptionManager;
import com.google.android.apps.messaging.shared.simstatetracker.AsyncTelephonySimStateReceiver;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cmkg implements cmjz {
    public static final eksp a = eksp.c("BugleSimStateTracker");
    public final Context b;
    public final Executor c;
    public final fdjx d;
    public final fcsu e;
    public final auwp f;
    public final AtomicBoolean g;
    public SubscriptionManager.OnSubscriptionsChangedListener h;
    private final eosc i;
    private final fcsu j;
    private final egpm k;
    private final fcsu l;
    private final fcsu m;
    private final fcsu n;
    private final fcsu o;
    private final fcsu p;
    private boolean q;
    private final AtomicBoolean r;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cmkg(Context context, Executor executor, eosc eoscVar, fdjx fdjxVar, fdjx fdjxVar2, fcsu fcsuVar, egpm egpmVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, fcsu fcsuVar7) {
        context.getClass();
        executor.getClass();
        eoscVar.getClass();
        fdjxVar.getClass();
        fdjxVar2.getClass();
        fcsuVar.getClass();
        egpmVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        this.b = context;
        this.c = executor;
        this.i = eoscVar;
        this.d = fdjxVar2;
        this.j = fcsuVar;
        this.k = egpmVar;
        this.e = fcsuVar2;
        this.l = fcsuVar3;
        this.m = fcsuVar4;
        this.n = fcsuVar5;
        this.o = fcsuVar6;
        this.p = fcsuVar7;
        this.f = new auwp(new eooy() { // from class: cmkb
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooy
            public final ListenableFuture a() {
                cmkg cmkgVar = this.a;
                return auvw.b(new cmkf(cmkgVar), cmkgVar.d);
            }
        }, eoscVar);
        this.q = true;
        this.g = new AtomicBoolean(false);
        this.r = new AtomicBoolean(false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cmjz
    public final void a() {
        a.n().q("Starting SimStateMonitor.");
        this.k.post(new Runnable() { // from class: cmka
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() throws dhkf {
                cmkg cmkgVar = this.a;
                if (cmkgVar.g.getAndSet(true)) {
                    return;
                }
                cmkgVar.h = new cmke(cmkgVar);
                if (Build.VERSION.SDK_INT >= 30) {
                    dhks dhksVarB = dhks.b(cmkgVar.b);
                    SubscriptionManager.OnSubscriptionsChangedListener onSubscriptionsChangedListener = cmkgVar.h;
                    try {
                        dhksVarB.a.addOnSubscriptionsChangedListener(cmkgVar.c, onSubscriptionsChangedListener);
                    } catch (SecurityException e) {
                        throw new dhkf("READ_PHONE_STATE permission is missing.", e);
                    }
                } else {
                    dhks.b(cmkgVar.b).f(cmkgVar.h);
                }
                cmkg.a.n().q("Registered onSubscriptionsChangedListener.");
            }
        });
        if (!((aqsm) this.o.b()).a()) {
            if (((aqsp) this.p.b()).a()) {
                ((cmlo) this.n.b()).a(1);
            }
        } else {
            if (this.r.getAndSet(true)) {
                return;
            }
            fcsu fcsuVar = this.n;
            ((cmlo) fcsuVar.b()).a(2);
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.SIM_STATE_CHANGED");
            intentFilter.addAction("android.telephony.action.CARRIER_CONFIG_CHANGED");
            intentFilter.addAction("android.telephony.action.DEFAULT_SUBSCRIPTION_CHANGED");
            intentFilter.addAction("android.telephony.action.DEFAULT_SMS_SUBSCRIPTION_CHANGED");
            Context context = this.b;
            kxj.g(context, new AsyncTelephonySimStateReceiver(), intentFilter);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fcxy fcxyVar) throws Throwable {
        cmkc cmkcVar;
        if (fcxyVar instanceof cmkc) {
            cmkcVar = (cmkc) fcxyVar;
            int i = cmkcVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cmkcVar.c = i - Integer.MIN_VALUE;
            } else {
                cmkcVar = new cmkc(this, fcxyVar);
            }
        }
        Object objA = cmkcVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cmkcVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            if (!this.q) {
                a.n().q("Subscriptions changed. Scheduling PhoneSimsStateUpdate.");
                ((cmkh) this.m.b()).b(eoaz.UPDATE_TRIGGER_SUBSCRIPTIONS_CHANGED);
                return fctx.a;
            }
            this.q = false;
            a.n().q("Update PhoneSimsState on first SIM event.");
            cmjl cmjlVar = (cmjl) this.j.b();
            eoaz eoazVar = eoaz.UPDATE_TRIGGER_APP_START;
            cmkcVar.c = 1;
            objA = cmjlVar.a(eoazVar, cmkcVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        return fctx.a;
    }
}
