package defpackage;

import android.content.Context;
import android.net.TrafficStats;
import androidx.work.WorkerParameters;
import com.google.android.ims.provisioning.config.Configuration;
import com.google.common.util.concurrent.ListenableFuture;
import j$.util.Optional;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class ckgn implements egsc {
    public static final /* synthetic */ int a = 0;
    private static final eksp b = eksp.c("BugleRcsWorker");
    private final Context c;
    private final fcsu d;
    private final fcsu e;
    private final fcsu f;
    private final fcsu g;
    private final fcsu h;
    private final fcsu i;
    private final eosc j;
    private final fcsu k;
    private final fcsu l;
    private final aqaw m;
    private final fcsu n;
    private final fcsu o;
    private final fcsu p;
    private final fcsu q;
    private final fcsu r;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ckgn(Context context, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, eosc eoscVar, fcsu fcsuVar7, fcsu fcsuVar8, aqaw aqawVar, fcsu fcsuVar9, fcsu fcsuVar10, fcsu fcsuVar11, fcsu fcsuVar12, fcsu fcsuVar13) {
        this.c = context;
        this.d = fcsuVar;
        this.e = fcsuVar2;
        this.f = fcsuVar3;
        this.g = fcsuVar4;
        this.h = fcsuVar5;
        this.i = fcsuVar6;
        this.j = eoscVar;
        this.k = fcsuVar7;
        this.l = fcsuVar8;
        this.m = aqawVar;
        this.n = fcsuVar9;
        this.o = fcsuVar10;
        this.p = fcsuVar11;
        this.q = fcsuVar12;
        this.r = fcsuVar13;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0122  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final qap e(ckja ckjaVar, enwr enwrVar, String str, boolean z) throws Throwable {
        qam qamVar;
        qam qamVar2;
        qap qanVar;
        String str2;
        qam qamVar3 = new qam();
        fcsu fcsuVar = this.k;
        deyo deyoVar = (deyo) fcsuVar.b();
        dggp dggpVar = new dggp(str);
        String str3 = ((ckip) ckjaVar).a;
        Context context = this.c;
        deyoVar.k(context, ckjaVar, str3, dggpVar);
        HttpURLConnection httpURLConnectionA = null;
        try {
            try {
                TrafficStats.setThreadStatsTag(8961);
                httpURLConnectionA = ((dgnl) this.i.b()).a(ckjaVar);
                ejxm ejxmVarC = ejxm.c(ejsz.a);
                int responseCode = httpURLConnectionA.getResponseCode();
                qamVar = qamVar3;
                try {
                    long jA = ejxmVarC.a(TimeUnit.MILLISECONDS);
                    String str4 = ((ckip) ckjaVar).b;
                    dggp dggpVar2 = new dggp(str);
                    ckjc ckjcVarF = ckjd.f(3, str3, str4);
                    ewlq ewlqVarB = ckjcVarF.b();
                    ewlqVarB.copyOnWrite();
                    ewlr ewlrVar = (ewlr) ewlqVarB.instance;
                    ewlr ewlrVar2 = ewlr.a;
                    ewlrVar.b |= 1;
                    ewlrVar.c = responseCode;
                    int iMin = (int) Math.min(2147483647L, jA);
                    ewlqVarB.copyOnWrite();
                    ewlr ewlrVar3 = (ewlr) ewlqVarB.instance;
                    ewlrVar3.b |= 2;
                    ewlrVar3.d = iMin;
                    ((deyo) fcsuVar.b()).l(context, ckjcVarF.a(), dggpVar2);
                    qanVar = responseCode == 200 ? new qao() : responseCode == 503 ? new qan() : new qam();
                } catch (SocketTimeoutException unused) {
                    ((eksl) ((eksl) b.j()).h("com/google/android/apps/messaging/shared/rcsprovisioning/DisableRcsWorker", "sendDisableRequest", 314, "DisableRcsWorker.java")).q("Timed out while connecting to server");
                    qanVar = new qan();
                    if (httpURLConnectionA != null) {
                    }
                    if (new qan().equals(qanVar)) {
                        str2 = str;
                    }
                    TrafficStats.clearThreadStatsTag();
                    i(str2, z, qanVar);
                    return qanVar;
                } catch (IOException unused2) {
                    ((eksl) ((eksl) b.j()).h("com/google/android/apps/messaging/shared/rcsprovisioning/DisableRcsWorker", "sendDisableRequest", 317, "DisableRcsWorker.java")).q("Get HTTP error while connecting with retry");
                    qanVar = new qan();
                    if (httpURLConnectionA != null) {
                    }
                    if (new qan().equals(qanVar)) {
                    }
                    TrafficStats.clearThreadStatsTag();
                    i(str2, z, qanVar);
                    return qanVar;
                }
            } catch (Throwable th) {
                th = th;
                if (httpURLConnectionA != null) {
                    g(httpURLConnectionA);
                }
                qamVar2 = qamVar;
                if (!new qan().equals(qamVar2) && j(enwrVar)) {
                    h(str);
                }
                TrafficStats.clearThreadStatsTag();
                i(str, z, qamVar2);
                throw th;
            }
        } catch (SocketTimeoutException unused3) {
            qamVar = qamVar3;
        } catch (IOException unused4) {
            qamVar = qamVar3;
        } catch (Throwable th2) {
            th = th2;
            qamVar = qamVar3;
            if (httpURLConnectionA != null) {
            }
            qamVar2 = qamVar;
            if (!new qan().equals(qamVar2)) {
                h(str);
            }
            TrafficStats.clearThreadStatsTag();
            i(str, z, qamVar2);
            throw th;
        }
        if (httpURLConnectionA != null) {
            g(httpURLConnectionA);
        }
        if (new qan().equals(qanVar) || !j(enwrVar)) {
            str2 = str;
        } else {
            str2 = str;
            h(str2);
        }
        TrafficStats.clearThreadStatsTag();
        i(str2, z, qanVar);
        return qanVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final dgiq f(String str) {
        fcsu fcsuVar = this.d;
        dgiq dgiqVarF = ((dgrs) fcsuVar.b()).f(str);
        dgiqVarF.H(-4);
        dgiqVarF.M(0);
        dgiqVarF.I(true);
        ((dgrs) fcsuVar.b()).x(str, dgiqVarF);
        return dgiqVarF;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void g(HttpURLConnection httpURLConnection) {
        ((dgkn) this.g.b()).a(httpURLConnection, null, "DisableRcsWorker");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void h(String str) {
        ((eksl) ((eksl) b.h()).h("com/google/android/apps/messaging/shared/rcsprovisioning/DisableRcsWorker", "clearConfig", 398, "DisableRcsWorker.java")).t("Clearing local RCS Configuration for simId: %s.", str);
        ((dgrs) this.d.b()).x(str, new Configuration());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void i(String str, boolean z, qap qapVar) {
        ((eksl) ((eksl) b.h()).h("com/google/android/apps/messaging/shared/rcsprovisioning/DisableRcsWorker", "scheduleReprovisioningIfNeeded", 334, "DisableRcsWorker.java")).G("scheduleReprovisioningIfNeeded with forceDisableThenReprovision = %s, result = %s", z, qapVar);
        if (!z || new qan().equals(qapVar)) {
            return;
        }
        ((cjyi) this.o.b()).i(new dggp(str), false);
        ((ckhh) this.l.b()).e(new dggp(str), ewjm.TRIGGER_PHENOTYPE_FLAG_UPDATE, enxe.REPROVISIONING_CAMPAIGN);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean j(enwr enwrVar) {
        if (enwrVar != enwr.DISABLED_VIA_FLAGS) {
            return (((arup) this.r.b()).a() && enwrVar == enwr.DISABLED_FOR_WEAR) || enwrVar == enwr.DISABLED_BY_EMM;
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.egsp
    public final /* synthetic */ ListenableFuture a(WorkerParameters workerParameters) {
        return egso.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.egsc, defpackage.egsp
    public final ListenableFuture b(final WorkerParameters workerParameters) {
        return eijx.g(new Callable() { // from class: ckgm
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                pzs pzsVar = workerParameters.b;
                return this.a.d(pzsVar.h("force_disable_then_reprovision"), ejwk.b(pzsVar.d("sim_id")));
            }
        }, this.j);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final qap d(boolean z, String str) {
        eksp ekspVar = b;
        ((eksl) ((eksl) ekspVar.h()).h("com/google/android/apps/messaging/shared/rcsprovisioning/DisableRcsWorker", "disableRcsRequestWork", 141, "DisableRcsWorker.java")).E("disableRcsRequestWork for simId: %s, forceDisableThenReprovision: %s", str, z);
        fcsu fcsuVar = this.d;
        dgiq dgiqVarF = ((dgrs) fcsuVar.b()).f(str);
        if (!z && (!dgiqVarF.Q() || !dgiqVarF.ab())) {
            ((eksl) ((eksl) ekspVar.j()).h("com/google/android/apps/messaging/shared/rcsprovisioning/DisableRcsWorker", "disableRcsRequestWork", 149, "DisableRcsWorker.java")).H("Wrong configuration, hasToken: %s, isValidAndUpdated: %s", dgiqVarF.Q(), dgiqVarF.ab());
            return new qam();
        }
        if (z) {
            dgiqVarF = f(str);
        }
        enwr enwrVarV = ((chza) ((cqbm) this.h.b()).a()).v(new dggp(str));
        ((eksl) ((eksl) ekspVar.h()).h("com/google/android/apps/messaging/shared/rcsprovisioning/DisableRcsWorker", "disableRcsRequestWork", 163, "DisableRcsWorker.java")).t("Current availability is %s", enwrVarV);
        enwr enwrVar = enwr.DISABLED_FROM_PREFERENCES;
        if (enwrVarV == enwrVar) {
            Optional optionalB = ((cefq) this.p.b()).b(new dggp(str));
            if (optionalB.isEmpty()) {
                ((eksl) ((eksl) ekspVar.h()).h("com/google/android/apps/messaging/shared/rcsprovisioning/DisableRcsWorker", "clearAuthToken", 412, "DisableRcsWorker.java")).q("Skip clearing auth token because messaging identity is not present.");
            } else {
                String strL = ((alqm) optionalB.get()).l();
                if (strL == null) {
                    ((eksl) ((eksl) ekspVar.h()).h("com/google/android/apps/messaging/shared/rcsprovisioning/DisableRcsWorker", "clearAuthToken", 417, "DisableRcsWorker.java")).q("Skip clearing auth token because normalized phone number is null.");
                } else {
                    ((eksl) ((eksl) ekspVar.h()).h("com/google/android/apps/messaging/shared/rcsprovisioning/DisableRcsWorker", "clearAuthToken", 421, "DisableRcsWorker.java")).q("Clearing auth token when the user manually disables RCS.");
                    ((cejk) this.q.b()).a(new cfre(strL)).v();
                }
            }
        }
        if (!z ? enwrVarV == enwrVar || j(enwrVarV) : !this.m.a() ? !dfpi.T() : !(dfpi.T() || ((cebq) this.n.b()).c(str).R)) {
            if (j(enwrVarV)) {
                h(str);
            }
            ((eksl) ((eksl) ekspVar.j()).h("com/google/android/apps/messaging/shared/rcsprovisioning/DisableRcsWorker", "disableRcsRequestWork", 226, "DisableRcsWorker.java")).q("Cannot send disable request due to availability mismatch");
            i(str, z, new qam());
            return new qam();
        }
        if (!z) {
            try {
                dgiqVarF = f(str);
            } catch (RuntimeException e) {
                e.printStackTrace();
                i(str, z, new qam());
                return new qam();
            } catch (MalformedURLException unused) {
                ((eksl) ((eksl) b.j()).h("com/google/android/apps/messaging/shared/rcsprovisioning/DisableRcsWorker", "disableRcsRequestWork", 215, "DisableRcsWorker.java")).q("malformed URL has occurred");
                i(str, z, new qam());
                return new qam();
            }
        }
        dgiq dgiqVar = dgiqVarF;
        String strF = z ? ((dgrs) fcsuVar.b()).d(str).d : dfpi.z() ? ((dgtg) this.e.b()).f(str) : ((dgtg) this.e.b()).e();
        int iB = dfpi.z() ? ((dgtg) this.e.b()).b(str) : ((dgtg) this.e.b()).a();
        String str2 = dgiqVar.k().mValue;
        ckiz ckizVarM = ckja.m(3);
        ((dgnj) this.f.b()).e(this.c, strF, dgiqVar, "", str2, iB, null, str, ckizVarM);
        return e(ckizVarM.j(), enwrVarV, str, z);
    }

    @Override // defpackage.egsp
    public final /* synthetic */ void c(egsf egsfVar) {
    }
}
