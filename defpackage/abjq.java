package defpackage;

import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.webkit.WebSettings;
import android.webkit.WebStorage;
import android.webkit.WebView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.dittosatellite.impl.DittoWebFragment;
import com.google.android.ims.rcsservice.businessinfo.BasePaymentResult;
import com.google.common.util.concurrent.ListenableFuture;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import j$.util.function.Function$CC;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class abjq {
    public static final cqce a = cqce.g("Bugle", "DittoWebFragment");
    public static final eksp b = eksp.c("Bugle");
    public static final AtomicReference c = new AtomicReference(Optional.empty());
    static final AtomicReference d = new AtomicReference(new Consumer() { // from class: abjn
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // java.util.function.Consumer
        /* renamed from: accept */
        public final void z(Object obj) {
            cqce cqceVar = abjq.a;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public final /* synthetic */ Consumer andThen(Consumer consumer) {
            return Consumer$CC.$default$andThen(this, consumer);
        }
    });
    public cquc B;
    final egzv C;
    public Uri D;
    public String E;
    final adi H;
    public abto I;
    final absx J;
    public final adj K;
    final WebStorage L;
    private final fcsu M;
    private final fcsu N;
    private final fcsu O;
    private final fcsu P;
    private final fcsu Q;
    private final egzv R;
    public final DittoWebFragment e;
    public final fcsu f;
    public final fcsu g;
    public final fcsu h;
    public final fcsu i;
    public final fcsu j;
    public final fcsu k;
    public final fcsu l;
    public final fcsu m;
    public final fcsu n;
    public final fcsu o;
    public final fcsu p;
    public final fcsu q;
    public final fcsu r;
    public final eygg s;
    public final fcsu t;
    public final fcsu u;
    public final Optional v;
    public final fcsu w;
    public final fcsu x;
    public final fcsu y;
    public AlertDialog z;
    public boolean A = true;
    public final egps F = new egps<Void, evwl<eppl>>() { // from class: abjq.1
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        private final void d() {
            cqce cqceVar = abjq.a;
            cqceVar.p("Exit app since Ditto doesn't handle the NavigateBack.");
            abjq abjqVar = abjq.this;
            if (abjqVar.e == null) {
                cqceVar.r("DittoWebFragment is null.");
            } else {
                abjqVar.a().finish();
            }
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.egps
        public final /* bridge */ /* synthetic */ void c(Object obj, Object obj2) {
            evwl evwlVar = (evwl) obj2;
            if (evwlVar == null) {
                d();
                return;
            }
            eppl epplVar = (eppl) evwlVar.a(eppl.a, evrr.a());
            if ((epplVar.b == 208 ? (epox) epplVar.c : epox.a).b) {
                d();
            } else {
                abjq.a.p("NavigateBack is handled by Ditto.");
            }
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.egps
        public final /* bridge */ /* synthetic */ void f(Object obj, Throwable th) {
            if ((th instanceof IllegalArgumentException) || (th instanceof abob)) {
                d();
                return;
            }
            cqbd cqbdVarB = abjq.a.b();
            cqbdVarB.I("Error reading NavigationDidNotOccur from NavigateBackResponsePayload");
            cqbdVarB.s(th);
        }

        @Override // defpackage.egps
        public final /* synthetic */ void b(Object obj) {
        }
    };
    public final adi G = new abjr(this);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public abjq(DittoWebFragment dittoWebFragment, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, eygg eyggVar, fcsu fcsuVar7, fcsu fcsuVar8, fcsu fcsuVar9, fcsu fcsuVar10, fcsu fcsuVar11, fcsu fcsuVar12, eygg eyggVar2, fcsu fcsuVar13, fcsu fcsuVar14, fcsu fcsuVar15, fcsu fcsuVar16, fcsu fcsuVar17, fcsu fcsuVar18, fcsu fcsuVar19, fcsu fcsuVar20, fcsu fcsuVar21, fcsu fcsuVar22, fcsu fcsuVar23) {
        abjs abjsVar = new abjs(this);
        this.H = abjsVar;
        this.e = dittoWebFragment;
        this.f = fcsuVar;
        this.g = fcsuVar2;
        this.M = fcsuVar3;
        this.N = fcsuVar4;
        this.O = fcsuVar5;
        this.h = fcsuVar6;
        this.s = eyggVar;
        this.t = fcsuVar7;
        this.i = fcsuVar8;
        this.j = fcsuVar9;
        this.k = fcsuVar10;
        this.l = fcsuVar11;
        this.m = fcsuVar12;
        this.n = fcsuVar13;
        this.o = fcsuVar14;
        this.p = fcsuVar16;
        this.q = fcsuVar17;
        this.r = fcsuVar18;
        this.u = fcsuVar15;
        absx absxVar = new absx(dittoWebFragment.fg().h);
        this.J = absxVar;
        this.w = fcsuVar19;
        this.P = fcsuVar20;
        this.Q = fcsuVar21;
        this.x = fcsuVar22;
        this.y = fcsuVar23;
        dittoWebFragment.a.c(absxVar);
        this.K = dittoWebFragment.O(new srt(), abjsVar);
        this.C = new abju(this);
        this.R = new abjv();
        this.L = WebStorage.getInstance();
        fcsu fcsuVar24 = new fcsu() { // from class: abje
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fcsu
            public final Object b() {
                abjq abjqVar = this.a;
                abto abtoVar = abjqVar.I;
                abtoVar.getClass();
                return new abjx(abtoVar, ejwk.b(abjqVar.a().getIntent().getStringExtra("conversation_id_for_launch")));
            }
        };
        abkx abkxVar = (abkx) eyggVar2.b();
        abmr abmrVar = (abmr) abkxVar.a.b();
        abdy abdyVar = (abdy) abkxVar.b.b();
        abdyVar.getClass();
        abfv abfvVar = (abfv) abkxVar.c.b();
        abfvVar.getClass();
        eosc eoscVar = (eosc) abkxVar.d.b();
        eoscVar.getClass();
        this.v = Optional.of(new abkw(abmrVar, abdyVar, abfvVar, eoscVar, fcsuVar24));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void f() {
        ((Optional) c.getAndSet(Optional.empty())).ifPresent(new Consumer() { // from class: abjm
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Consumer
            /* renamed from: accept */
            public final void z(Object obj) {
                abjq.a.p("Cleaning up persisted WebView");
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eg a() {
        DittoWebFragment dittoWebFragment = this.e;
        dittoWebFragment.getClass();
        eg egVarG = dittoWebFragment.G();
        egVarG.getClass();
        return egVarG;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(abto abtoVar) {
        fcsu fcsuVar = this.O;
        if (!pqx.a("FORCE_DARK") || !pqx.a("FORCE_DARK_STRATEGY")) {
            a.p("WebView does not support dark mode");
            return;
        }
        int i = this.e.B().getConfiguration().uiMode & 48;
        if (i == 0 || i == 16) {
            a.p("Enabling WebView Light mode");
            abtv.a(abtoVar, 0);
        } else {
            if (i != 32) {
                throw new IllegalStateException("Invalid UiMode state");
            }
            a.p("Enabling WebView Dark mode");
            abtv.a(abtoVar, 2);
        }
        WebSettings settings = ((WebView) abtoVar.b().orElseThrow(new abtu())).getSettings();
        if (!pqx.g.d()) {
            throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
        }
        ppn.a(settings).b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(final Intent intent) {
        a.p("Handle forwarded draft intent.");
        ((ehac) this.k.b()).a(new egys((egyt) this.P.b(), new eopk() { // from class: abjd
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eopk
            public final eopy a(eopt eoptVar) {
                abno abnoVar = (abno) this.a.w.b();
                return new eopy(auvw.c(abnoVar.e, fcyi.a, fdjz.a, new abnn(abnoVar, intent, null)));
            }
        }, "draft_message_js_bridge_request_key"), this.R);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d() {
        if (this.A) {
            final abkw abkwVar = (abkw) this.v.get();
            if (abkwVar.e.compareAndSet(true, false)) {
                eiju eijuVarD = abkwVar.b.d();
                ejvr ejvrVar = new ejvr() { // from class: abkm
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejvr
                    public final Object apply(Object obj) {
                        abkw.a.s("Could not connect to foreground JsBridge. Pausing.", (Exception) obj);
                        abkwVar.b();
                        return false;
                    }
                };
                eosc eoscVar = abkwVar.d;
                eijuVarD.e(Exception.class, ejvrVar, eoscVar).k(auvh.b(), eoscVar);
                abkwVar.a(new eooy() { // from class: abkn
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.eooy
                    public final ListenableFuture a() {
                        final abkw abkwVar2 = abkwVar;
                        eiju eijuVarA = abkwVar2.c.a();
                        ejvr ejvrVar2 = new ejvr() { // from class: abko
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.ejvr
                            public final Object apply(Object obj) {
                                return null;
                            }
                        };
                        eosc eoscVar2 = abkwVar2.d;
                        return eijuVarA.h(ejvrVar2, eoscVar2).f(Exception.class, new eooz() { // from class: abkp
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.eooz
                            public final ListenableFuture a(Object obj) {
                                abkw.a.s("Could not pause background handler. Attempting to tear it down.", (Exception) obj);
                                return abkwVar2.c.c();
                            }
                        }, eoscVar2).e(Exception.class, new ejvr() { // from class: abkq
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.ejvr
                            public final Object apply(Object obj) {
                                abkw.a.o("Could not tear down background handler.", (Exception) obj);
                                return null;
                            }
                        }, eoscVar2);
                    }
                }).k(auvh.b(), eoscVar);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(ViewGroup viewGroup, String str) throws PackageManager.NameNotFoundException, NumberFormatException {
        int i;
        int i2;
        Context contextZ = this.e.z();
        Uri uri = pps.a;
        PackageInfo currentWebViewPackage = WebView.getCurrentWebViewPackage();
        if (currentWebViewPackage == null) {
            currentWebViewPackage = null;
            try {
                String str2 = (String) Class.forName("android.webkit.WebViewUpdateService").getMethod("getCurrentWebViewPackageName", null).invoke(null, null);
                if (str2 != null) {
                    currentWebViewPackage = contextZ.getPackageManager().getPackageInfo(str2, 0);
                }
            } catch (PackageManager.NameNotFoundException | ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            }
        }
        if (currentWebViewPackage != null) {
            ains ainsVar = (ains) this.l.b();
            i = 5;
            switch (currentWebViewPackage.packageName) {
                case "com.android.webview":
                case "com.google.android.webview":
                    i = 2;
                    break;
                case "com.android.chrome":
                case "com.google.android.apps.chrome":
                    i = 3;
                    break;
                case "com.chrome.beta":
                    i = 4;
                    break;
                case "com.chrome.dev":
                    break;
                case "com.chrome.canary":
                    i = 6;
                    break;
                default:
                    i = 1;
                    break;
            }
            ainsVar.e("Bugle.Satellite.WebView.Package", i);
            if (currentWebViewPackage.versionName.indexOf(46) != -1) {
                try {
                    i2 = Integer.parseInt(currentWebViewPackage.versionName.substring(0, currentWebViewPackage.versionName.indexOf(46)));
                } catch (NumberFormatException e) {
                    cqbd cqbdVarE = a.e();
                    cqbdVarE.I("Could not parse WebView version");
                    cqbdVarE.A("versionName", currentWebViewPackage.versionName);
                    cqbdVarE.s(e);
                    i2 = currentWebViewPackage.baseRevisionCode;
                }
            } else {
                i2 = currentWebViewPackage.baseRevisionCode;
            }
            ((ains) this.l.b()).e("Bugle.Satellite.WebView.MajorVersion", i2);
            cqbd cqbdVarC = a.c();
            cqbdVarC.I("Using WebView package");
            cqbdVarC.A("Package Name", currentWebViewPackage.packageName);
            cqbdVarC.A("Version Name", currentWebViewPackage.versionName);
            cqbdVarC.y("Major Version", i2);
            cqbdVarC.r();
        }
        Optional optional = (Optional) c.getAndSet(Optional.empty());
        if (this.I != null && !ejwk.c(str)) {
            a.m("loading ditto view");
            abod abodVarA = ((aboe) this.s.b()).a();
            abou abouVar = abou.FOREGROUND;
            eppg eppgVar = (eppg) eppi.a.createBuilder();
            eppy eppyVar = (eppy) eppz.a.createBuilder();
            eppyVar.copyOnWrite();
            eppz eppzVar = (eppz) eppyVar.instance;
            str.getClass();
            eppzVar.b = str;
            eppgVar.copyOnWrite();
            eppi eppiVar = (eppi) eppgVar.instance;
            eppz eppzVar2 = (eppz) eppyVar.build();
            eppzVar2.getClass();
            eppiVar.c = eppzVar2;
            eppiVar.b = BasePaymentResult.ERROR_BOT_DOMAIN_NOT_WHITELISTED;
            abodVarA.d(abouVar, (eppi) eppgVar.build());
            return;
        }
        if (viewGroup != null && optional.isPresent()) {
            a.p("Rehydrating view from a persisted WebView");
            abjy abjyVar = (abjy) optional.get();
            ((CoordinatorLayout) viewGroup.findViewById(R.id.ditto_web_fragment_container)).addView(abjyVar.a());
            aky$$ExternalSyntheticApiModelOutline0.m177m(d.get()).z(abjyVar.a());
            this.I = abjyVar.b();
            this.A = false;
            return;
        }
        if (viewGroup != null) {
            a.m("creating ditto view");
            WebView webView = (WebView) ((ViewStub) viewGroup.findViewById(R.id.ditto_web_view_layout_stub)).inflate().findViewById(R.id.ditto_web_view);
            aky$$ExternalSyntheticApiModelOutline0.m177m(d.get()).z(webView);
            abtd abtdVarA = ((abte) this.M.b()).a("Bugle.Satellite.Foreground.LoadDuration");
            abtdVarA.f();
            this.B = abtdVarA.f.a(new cqtk() { // from class: abjo
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.cqtk
                public final eiju a(Object obj) {
                    abjq.a.p("Stopping BG service in response to Ditto being unauthenticated");
                    abkw abkwVar = (abkw) this.a.v.get();
                    eiju eijuVarC = abkwVar.c.c();
                    ejvr ejvrVar = new ejvr() { // from class: abkr
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.ejvr
                        public final Object apply(Object obj2) {
                            abkw.a.o("Could not tear down background handler.", (Exception) obj2);
                            return null;
                        }
                    };
                    eosc eoscVar = abkwVar.d;
                    eijuVarC.e(Exception.class, ejvrVar, eoscVar).k(auvh.b(), eoscVar);
                    return eijx.e(null);
                }
            }, "Subscribe to Ditto Needs Authentication Events", "Stop BG service on unpair", "Unsubscribe from Ditto Needs Authentication Events");
            final abki abkiVar = (abki) this.j.b();
            abkiVar.i = abtdVarA.e.a(new cqtk() { // from class: abkc
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.cqtk
                public final eiju a(Object obj) {
                    final abki abkiVar2 = abkiVar;
                    if (!abkiVar2.g.get()) {
                        abki.a.p("Starting FailToLoadTimer in response to DittoLoadFinish");
                        return eijx.f(new Runnable() { // from class: abkb
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.lang.Runnable
                            public final void run() {
                                abkiVar2.d();
                            }
                        }, abkiVar2.e);
                    }
                    abki.a.p("In response to DittoLoadFinish: Skip starting FailToLoadTimer since already received ReportSettledRequest.");
                    ((ains) abkiVar2.d.b()).c("Bugle.Satellite.ReportSettledRequestReceived.BeforePageLoadFinished.Counts");
                    return eijx.e(null);
                }
            }, "Subscribe to Ditto Load Finish Events", "Start failToLoadTimer", "Unsubscribe from Ditto Load Finish Events");
            abkiVar.h = abtdVarA.a("Reset isReportSettledRequestReceived", new cqtk() { // from class: abkd
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.cqtk
                public final eiju a(Object obj) {
                    abki.a.p("Reset isReportSettledRequestReceived in response to DittoLoadStart");
                    final abki abkiVar2 = abkiVar;
                    return eijx.f(new Runnable() { // from class: abkg
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.lang.Runnable
                        public final void run() {
                            abkiVar2.g.set(false);
                        }
                    }, abkiVar2.e);
                }
            });
            abkiVar.j = abkiVar.b.b.a(new cqtk() { // from class: abke
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.cqtk
                public final eiju a(Object obj) {
                    abki.a.p("Stopping FailToLoadTimer in response to ReportSettledRequest");
                    abki abkiVar2 = abkiVar;
                    abkiVar2.a();
                    abkiVar2.g.set(true);
                    return ((abfv) abkiVar2.c.b()).j(false);
                }
            }, "Subscribe to Received ReportSettledRequest Events", "Stop failToLoadTimer", "Unsubscribe from Received ReportSettledRequest Events");
            abto abtoVarA = ((abtp) this.N.b()).a(webView, abtdVarA, this.J);
            this.I = abtoVarA;
            WebSettings webSettings = (WebSettings) abtoVarA.c().orElseThrow(new Supplier() { // from class: abjp
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Supplier
                public final Object get() {
                    cqce cqceVar = abjq.a;
                    return new IllegalStateException("Could not get WebSettings from ditto WebView");
                }
            });
            webSettings.setJavaScriptEnabled(true);
            webSettings.setDomStorageEnabled(true);
            String strValueOf = String.valueOf((String) this.I.c().map(new Function() { // from class: abjk
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return ((WebSettings) obj).getUserAgentString() + " " + new ejwc(" ").b((Iterable) this.a.r.b());
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            }).orElseThrow(new Supplier() { // from class: abjl
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Supplier
                public final Object get() {
                    cqce cqceVar = abjq.a;
                    return new IllegalStateException("Could not set UserAgent");
                }
            }));
            boolean zB = ((abjz) this.Q.b()).b();
            String strConcat = strValueOf.concat(" Gaia_Pairing_Enabled");
            if (zB) {
                strConcat = strConcat.concat(" Bugle_DittoSatellite_WiFi_Only");
            }
            webSettings.setUserAgentString(strConcat);
            b(this.I);
            this.I.f();
        }
    }
}
