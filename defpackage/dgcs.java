package defpackage;

import android.content.Context;
import android.os.Handler;
import android.telephony.SubscriptionManager;
import android.text.TextUtils;
import com.google.android.ims.provisioning.config.InstantMessageConfiguration;
import com.google.common.util.concurrent.SettableFuture;
import j$.util.Objects;
import j$.util.Optional;
import j$.util.function.Function$CC;
import java.io.PrintWriter;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dgcs implements dfyx {
    private static final dfny d = dfod.a(169805025);
    private static final dfny e = dfod.a(176892952);
    private static final dfny f = dfod.a(187751924);
    public final dhip a;
    final dgfi b;
    dgfg c;

    @Deprecated
    private final dgit g;
    private final dgim h;

    @Deprecated
    private final fcsu i;
    private final eosc j;
    private final dgfn l;
    private dgfl m;
    private int k = -1;
    private final dfyl n = new dgcr(this);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dgcs(dgit dgitVar, dgim dgimVar, fcsu fcsuVar, dgfi dgfiVar, dgfn dgfnVar, eosc eoscVar, dhip dhipVar) {
        this.g = dgitVar;
        this.h = dgimVar;
        this.i = fcsuVar;
        this.b = dgfiVar;
        this.l = dgfnVar;
        this.j = eoscVar;
        this.a = dhipVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dfyx
    public final dfyl a() {
        return this.n;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dfyx
    public final synchronized dfyu b() {
        dgfg dgfgVar = this.c;
        if (Objects.isNull(dgfgVar)) {
            return null;
        }
        return dgfgVar.w;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dfyx
    public final Optional c() {
        Optional optionalEmpty;
        dgfg dgfgVar = this.c;
        if (dgfgVar == null) {
            return Optional.empty();
        }
        dfzs dfzsVar = dgfgVar.B;
        if (dfzsVar == null || !dgfgVar.l) {
            optionalEmpty = Optional.empty();
        } else {
            try {
                optionalEmpty = Optional.of(dfyt.d(((dfzw) dgfgVar.s.b()).c.c, dfzsVar.a(), true));
            } catch (IllegalStateException unused) {
                dhja.h(dgfgVar.m, "RegistrationContext is not found.", new Object[0]);
                optionalEmpty = Optional.empty();
            }
        }
        return optionalEmpty.isEmpty() ? Optional.ofNullable(b()).map(new Function() { // from class: dfyv
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                dfyu dfyuVar = (dfyu) obj;
                return dfyt.d(dfyuVar.e.a, dfyuVar.g, false);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }) : optionalEmpty;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dfyx
    public final String d() {
        dgfg dgfgVar = this.c;
        if (!Objects.isNull(dgfgVar)) {
            String str = dgfgVar.y;
            if (!TextUtils.isEmpty(str)) {
                return str;
            }
        }
        return (dfog.J() ? this.h.a.m() : this.g.a).w();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dfyx
    public final synchronized void e() {
        dgfg dgfgVar = this.c;
        dhja.l(this.a, "Destroying RegistrationEngine.", new Object[0]);
        if (Objects.isNull(dgfgVar)) {
            return;
        }
        dgfgVar.B(dezf.SHUTDOWN);
        dgfgVar.m();
        this.c = null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dfyx
    public final void f(PrintWriter printWriter) {
        dhip dhipVar = this.a;
        dgfg dgfgVar = this.c;
        printWriter.println("    - RegistrationEngine: ".concat(String.valueOf(String.valueOf(dhipVar))));
        if (Objects.isNull(dgfgVar)) {
            return;
        }
        printWriter.println("     - RegistrationStateMachine ".concat(String.valueOf(String.valueOf(dgfgVar.m))));
        dgdq dgdqVar = (dgdq) dgfgVar.d();
        printWriter.println("       state: ".concat(dgdqVar != null ? dgdqVar.a() : "UnknownState"));
        printWriter.println("       expirePeriod: " + dgfgVar.F + "s");
        if (dgfgVar.ak.equals(dgfgVar.d())) {
            printWriter.println("       next retry in " + (dgfgVar.H - dhkl.a().longValue()) + "ms");
            printWriter.println("       retryDelayCalculator: ".concat(String.valueOf(String.valueOf(dgfgVar.G))));
        }
        printWriter.println("       publicIdentity: ".concat(String.valueOf(dhiz.URI_SIP.c(dgfgVar.y))));
        printWriter.println("       P-CSCF: ".concat(dgfgVar.I.q()));
        printWriter.println("       ConfigVersion: " + dgfgVar.J);
        printWriter.println("       useNetworkCallback: " + dgfgVar.l);
        dgfs dgfsVar = dgfgVar.L;
        printWriter.println("    - Keep Alive Manager -");
        printWriter.println("      mKeepAlivePeriod: " + dgfsVar.d);
        printWriter.println("      mLastKeepAlive: " + dgfsVar.f);
        printWriter.println("      Keep alive scheduled: " + dgfsVar.a.e());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dfyx
    public final void g(dezf dezfVar) {
        if (dezfVar == dezf.DISABLED || dezfVar == dezf.SHUTDOWN || dezfVar == dezf.CANCELED) {
            dhja.r(this.a, "Unexpected reason for restarting. reason=%s", dezfVar);
            return;
        }
        dhja.l(this.a, "RegistrationEngineStateMachine restarts after deregistration. reason=%s", dezfVar);
        int i = this.k;
        j(dezfVar);
        i(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dfyx
    public final /* synthetic */ void h(dezf dezfVar, int i) {
        g(dezfVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:104:0x03d3 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0069 A[Catch: all -> 0x03d5, TryCatch #1 {, blocks: (B:4:0x0005, B:36:0x00bd, B:38:0x00c5, B:39:0x00cc, B:41:0x00d2, B:43:0x00e5, B:44:0x00ef, B:46:0x00fe, B:48:0x010b, B:50:0x0112, B:52:0x011b, B:57:0x0130, B:63:0x02f5, B:65:0x02fb, B:69:0x0306, B:71:0x030e, B:74:0x0329, B:76:0x035a, B:84:0x0376, B:86:0x037e, B:88:0x0384, B:89:0x038c, B:83:0x036c, B:75:0x0338, B:92:0x0394, B:94:0x039a, B:96:0x03a8, B:98:0x03ae, B:101:0x03b9, B:58:0x013c, B:60:0x01fd, B:62:0x020c, B:61:0x0206, B:55:0x012b, B:51:0x0117, B:47:0x0107, B:7:0x001b, B:9:0x001f, B:10:0x0034, B:12:0x0042, B:14:0x0048, B:16:0x0051, B:18:0x0055, B:15:0x004d, B:19:0x0069, B:21:0x006f, B:23:0x007c, B:25:0x0084, B:26:0x008c, B:28:0x0092, B:30:0x00a1, B:35:0x00b4, B:29:0x009b, B:22:0x0078), top: B:109:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x039a A[Catch: all -> 0x03d5, TryCatch #1 {, blocks: (B:4:0x0005, B:36:0x00bd, B:38:0x00c5, B:39:0x00cc, B:41:0x00d2, B:43:0x00e5, B:44:0x00ef, B:46:0x00fe, B:48:0x010b, B:50:0x0112, B:52:0x011b, B:57:0x0130, B:63:0x02f5, B:65:0x02fb, B:69:0x0306, B:71:0x030e, B:74:0x0329, B:76:0x035a, B:84:0x0376, B:86:0x037e, B:88:0x0384, B:89:0x038c, B:83:0x036c, B:75:0x0338, B:92:0x0394, B:94:0x039a, B:96:0x03a8, B:98:0x03ae, B:101:0x03b9, B:58:0x013c, B:60:0x01fd, B:62:0x020c, B:61:0x0206, B:55:0x012b, B:51:0x0117, B:47:0x0107, B:7:0x001b, B:9:0x001f, B:10:0x0034, B:12:0x0042, B:14:0x0048, B:16:0x0051, B:18:0x0055, B:15:0x004d, B:19:0x0069, B:21:0x006f, B:23:0x007c, B:25:0x0084, B:26:0x008c, B:28:0x0092, B:30:0x00a1, B:35:0x00b4, B:29:0x009b, B:22:0x0078), top: B:109:0x0005 }] */
    @Override // defpackage.dfyx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void i(int i) {
        int i2;
        dgfg dgfgVar;
        final int i3 = i;
        synchronized (this) {
            dhip dhipVar = this.a;
            dhja.l(dhipVar, "Request to start registration to IMS network.", new Object[0]);
            final dgfg dgfgVar2 = this.c;
            if (!Objects.isNull(dgfgVar2)) {
                int i4 = this.k;
                if (i3 == i4) {
                    if (((Boolean) f.a()).booleanValue()) {
                        int i5 = dfog.J() ? this.h.b : this.g.b;
                        int i6 = dgfgVar2.J;
                        if (i5 != i6) {
                            dhja.l(dhipVar, "Configuration is updated from %d to %d", Integer.valueOf(i6), Integer.valueOf(i5));
                        }
                    } else {
                        if ((dfog.J() ? this.h.a.m() : this.g.a).equals(dgfgVar2.I)) {
                            Object objO = dfog.J() ? this.h.a.o() : this.i.b();
                            ebkr ebkrVar = dhjv.a;
                            boolean z = dgfgVar2.U;
                            boolean zA = ((InstantMessageConfiguration) objO).a();
                            if (zA != z) {
                                dhja.l(dhipVar, "CPM is %s.", true != zA ? "disabled" : "enabled");
                            } else {
                                i2 = 0;
                            }
                        } else {
                            dhja.l(dhipVar, "IMS configuration is updated.", new Object[0]);
                        }
                    }
                    if (Objects.isNull(dgfgVar2)) {
                        if (!((Boolean) e.a()).booleanValue() && dgfgVar2.P()) {
                            dhja.d(this.a, "Already registered", new Object[i2]);
                            return;
                        }
                        this.k = i3;
                        dhip dhipVar2 = dgfgVar2.m;
                        int i7 = dgfgVar2.J;
                        Object[] objArr = new Object[1];
                        objArr[i2] = Integer.valueOf(i7);
                        dhja.d(dhipVar2, "register: configVersion=%d", objArr);
                        dgfgVar2.r(7, i7);
                        return;
                    }
                    return;
                }
                dhja.l(dhipVar, "SubId has changed from %d to %d", Integer.valueOf(i4), Integer.valueOf(i3));
            }
            if (!Objects.isNull(this.m)) {
                dgfl dgflVar = this.m;
                dgflVar.a.removeOnSubscriptionsChangedListener(dgflVar);
            }
            if (!Objects.isNull(dgfgVar2)) {
                dgfgVar2.B(dezf.SHUTDOWN);
                if (((Boolean) d.a()).booleanValue()) {
                    this.j.submit(new Runnable() { // from class: dgcp
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.lang.Runnable
                        public final void run() throws InterruptedException {
                            dgcs dgcsVar = this.a;
                            try {
                                Thread.sleep(500L);
                            } catch (InterruptedException unused) {
                                dhja.d(dgcsVar.a, "Interrupted while waiting for deregistration on the old registration.", new Object[0]);
                            }
                            dgfg dgfgVar3 = dgfgVar2;
                            dhja.d(dgcsVar.a, "Stopping old state machine %s", dgfgVar3);
                            dgfgVar3.n();
                        }
                    });
                }
            }
            dhja.l(dhipVar, "Starting RegistrationStateMachine.", new Object[0]);
            dgfi dgfiVar = this.b;
            dgis dgisVarM = dfog.J() ? dgfiVar.e.a.m() : dgfiVar.d.a;
            int i8 = dfog.J() ? dgfiVar.e.b : dgfiVar.d.b;
            dgxi dgxiVar = (dgxi) dgfiVar.f.a(dgxi.class);
            dgxm dgxmVar = dgxiVar == null ? null : dgxiVar.h;
            if (dgxmVar == null) {
                dhja.h(dgfiVar.k, "Attempting registration without capability service", new Object[0]);
                dgfgVar = null;
            } else {
                dgaa dgaaVar = new dgaa();
                dgaaVar.b = ((Boolean) dfaq.E().e().a()).booleanValue();
                String strC = dhiz.USER_ID.c(dgisVarM.l());
                dhiz dhizVar = dhiz.GENERIC;
                dhja.c("AppAuth: username=%s password=%s realm=%s", strC, dhizVar.c(dgisVarM.j()), dhizVar.c(dgisVarM.k()));
                String strL = dgisVarM.l();
                String strJ = dgisVarM.j();
                String strK = dgisVarM.k();
                dgaaVar.c = strL;
                dgaaVar.d = strJ;
                dgaaVar.e = strK;
                dhip dhipVar3 = dgfiVar.k;
                dgcg dgcgVar = new dgcg("registration.".concat(String.valueOf(String.valueOf(dhipVar3))));
                dgch dgchVar = new dgch(((Long) dfpo.p().a.B.a()).longValue(), ((Long) dfpo.p().a.C.a()).longValue(), ((Long) dfpo.p().a.A.a()).longValue(), dgcgVar, dhipVar3);
                Context context = dgfiVar.m;
                crmx crmxVarC = dfdr.a(context.getApplicationContext()).c();
                Object objO2 = dfog.J() ? dgfiVar.e.a.o() : dgfiVar.u.b();
                ebkr ebkrVar2 = dhjv.a;
                boolean zA2 = ((InstantMessageConfiguration) objO2).a();
                ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(4);
                dgcf dgcfVar = new dgcf(dgcgVar);
                String strA = dgcfVar.a();
                eblg eblgVar = dgfiVar.b;
                dfzz dfzzVar = dgfiVar.c;
                ebkz ebkzVar = dgfiVar.g;
                dfzr dfzrVar = dgfiVar.h;
                dgfs dgfsVar = dgfiVar.i;
                String str = dgfiVar.n;
                int i9 = dgfiVar.v;
                dfyr dfyrVar = dgfiVar.o;
                dfcg dfcgVar = dgfiVar.l;
                dhej dhejVar = dgfiVar.p;
                dgve dgveVar = dgfiVar.r;
                dgfg dgfgVar3 = new dgfg(strA, i3, eblgVar, dfzzVar, ebkzVar, dfzrVar, dgfsVar, dgaaVar, dgisVarM, i8, str, dgxmVar, dfyrVar, dgchVar, crmxVarC, dhipVar3, dfcgVar, dhejVar, scheduledExecutorServiceNewScheduledThreadPool, dgfiVar.s, dgfiVar.t, dgcfVar, dhkk.a(context), dhks.b(context), dhkq.f(context), dhkv.g(context), zA2);
                dgfgVar3.O.add(dgfiVar.j);
                dgdq dgdqVar = dgfgVar3.W;
                dgfgVar3.e(dgdqVar);
                dgfgVar3.e(dgfgVar3.X);
                dgfgVar3.e(dgfgVar3.Y);
                dgfgVar3.e(dgfgVar3.Z);
                dgfgVar3.e(dgfgVar3.aa);
                dgdq dgdqVar2 = dgfgVar3.ab;
                dgfgVar3.e(dgdqVar2);
                dgfgVar3.f(dgfgVar3.ac, dgdqVar2);
                dgfgVar3.f(dgfgVar3.ad, dgdqVar2);
                dgfgVar3.f(dgfgVar3.ae, dgdqVar2);
                dgfgVar3.f(dgfgVar3.af, dgdqVar2);
                dgfgVar3.e(dgfgVar3.ag);
                dgfgVar3.e(dgfgVar3.ah);
                dgfgVar3.e(dgfgVar3.ai);
                dgfgVar3.e(dgfgVar3.aj);
                dgfgVar3.e(dgfgVar3.ak);
                dgfgVar3.e(dgfgVar3.al);
                dgfgVar3.u(dgdqVar);
                dgfgVar3.v();
                dgfgVar3.p.d();
                dgfk dgfkVar = new dgfk(strA, i3, dgfiVar.q);
                dgfgVar3.H(dgfkVar);
                dgfgVar3.H(dgfi.a);
                dgfgVar3.o(dgfkVar);
                dgfgVar = dgfgVar3;
            }
            if (Objects.isNull(dgfgVar)) {
                dhja.g("Failed to create RegistrationEngineStateMachine.", new Object[0]);
                return;
            }
            i2 = 0;
            this.c = dgfgVar;
            if (dfpk.o()) {
                final dgfn dgfnVar = this.l;
                final dgcq dgcqVar = new dgcq(this, i3);
                final SettableFuture settableFutureCreate = SettableFuture.create();
                if (!((Boolean) dgfn.a.a()).booleanValue() || i3 >= 0) {
                    Context context2 = dgfnVar.b;
                    final SubscriptionManager subscriptionManager = (SubscriptionManager) context2.getSystemService("telephony_subscription_service");
                    subscriptionManager.getClass();
                    Handler handler = new Handler(context2.getMainLooper());
                    Runnable runnable = new Runnable() { // from class: dgfm
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.lang.Runnable
                        public final void run() {
                            SubscriptionManager subscriptionManager2 = subscriptionManager;
                            int i10 = i3;
                            dgfn dgfnVar2 = dgfnVar;
                            SettableFuture settableFuture = settableFutureCreate;
                            try {
                                settableFuture.set(new dgfl(subscriptionManager2, i10, dgcqVar, dgfnVar2.c));
                            } catch (Throwable th) {
                                settableFuture.setException(th);
                            }
                        }
                    };
                    settableFutureCreate = settableFutureCreate;
                    i3 = i3;
                    handler.post(runnable);
                } else {
                    settableFutureCreate.setException(new IllegalArgumentException(a.g(i3, "Invalid SubId ")));
                }
                try {
                    this.m = (dgfl) settableFutureCreate.r(3L, TimeUnit.SECONDS);
                } catch (InterruptedException | ExecutionException | TimeoutException e2) {
                    dhja.i(e2, "Failed to create SubscriptionMonitor.", new Object[0]);
                    this.m = null;
                }
                if (!Objects.isNull(this.m)) {
                    dgfl dgflVar2 = this.m;
                    if (craf.d) {
                        dgflVar2.a.addOnSubscriptionsChangedListener(dgflVar2.b, dgflVar2);
                    } else {
                        dgflVar2.a.addOnSubscriptionsChangedListener(dgflVar2);
                    }
                }
            }
            dgfgVar2 = dgfgVar;
            if (Objects.isNull(dgfgVar2)) {
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dfyx
    public final synchronized void j(dezf dezfVar) {
        dhja.l(this.a, "Unregistering from IMS network. reason=%s", dezfVar);
        dgfg dgfgVar = this.c;
        if (Objects.isNull(dgfgVar)) {
            return;
        }
        dgfgVar.B(dezfVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dfyx
    public final boolean k() {
        dgfg dgfgVar = this.c;
        if (Objects.isNull(dgfgVar)) {
            return false;
        }
        if (l()) {
            return true;
        }
        dfmy dfmyVarD = dgfgVar.d();
        return (dfmyVarD == null || dfmyVarD.equals(dgfgVar.W) || dfmyVarD.equals(dgfgVar.ai) || dfmyVarD.equals(dgfgVar.al)) ? false : true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dfyx
    public final boolean l() {
        dgfg dgfgVar = this.c;
        if (Objects.isNull(dgfgVar)) {
            return false;
        }
        return dgfgVar.P();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dfyx
    public final boolean m() {
        dgfg dgfgVar = this.c;
        if (Objects.isNull(dgfgVar)) {
            return false;
        }
        return dgfgVar.Q();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dfyx
    public final boolean n() {
        dfyu dfyuVar;
        dgfg dgfgVar = this.c;
        return (Objects.isNull(dgfgVar) || (dfyuVar = dgfgVar.w) == null || dfyuVar.c() != 1) ? false : true;
    }
}
