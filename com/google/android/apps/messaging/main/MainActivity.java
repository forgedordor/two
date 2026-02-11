package com.google.android.apps.messaging.main;

import android.app.Activity;
import android.app.assist.AssistContent;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.SystemClock;
import android.support.v7.widget.Toolbar;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewTreeObserver;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;
import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import defpackage.a;
import defpackage.abww;
import defpackage.abxb;
import defpackage.acgx;
import defpackage.acom;
import defpackage.acrt;
import defpackage.adci;
import defpackage.afhw;
import defpackage.afic;
import defpackage.afjd;
import defpackage.afjl;
import defpackage.afjm;
import defpackage.afjn;
import defpackage.agbg;
import defpackage.ahhk;
import defpackage.ahho;
import defpackage.ahkn;
import defpackage.ahng;
import defpackage.ahnh;
import defpackage.ajso;
import defpackage.apwj;
import defpackage.aqki;
import defpackage.avmp;
import defpackage.cczi;
import defpackage.cpyl;
import defpackage.crnp;
import defpackage.cuhe;
import defpackage.dssz;
import defpackage.dzfh;
import defpackage.dztc;
import defpackage.ea;
import defpackage.ehld;
import defpackage.ehlf;
import defpackage.ehlg;
import defpackage.ehnq;
import defpackage.ehnr;
import defpackage.ehoe;
import defpackage.eibp;
import defpackage.eidc;
import defpackage.eieh;
import defpackage.eieu;
import defpackage.eifp;
import defpackage.eigp;
import defpackage.eiid;
import defpackage.eiiy;
import defpackage.einc;
import defpackage.einf;
import defpackage.einp;
import defpackage.ekrd;
import defpackage.ekrw;
import defpackage.eksq;
import defpackage.eyhb;
import defpackage.eyie;
import defpackage.eyig;
import defpackage.eyik;
import defpackage.fczl;
import defpackage.fdap;
import defpackage.fdbq;
import defpackage.fdjx;
import defpackage.im;
import defpackage.lvc;
import defpackage.lvn;
import defpackage.sqw;
import defpackage.srp;
import defpackage.tlt;
import defpackage.tsi;
import defpackage.ufg;
import defpackage.umn;
import defpackage.uok;
import j$.util.Objects;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import java.io.IOException;
import java.util.function.Consumer;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class MainActivity extends afhw implements ehlg, ehld, ehnq {
    private boolean M;
    private Context N;
    private lvn P;
    private boolean Q;
    private afjl n;
    private final eibp L = new eibp(this, this);
    private final long O = SystemClock.elapsedRealtime();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final afjl ae() {
        af();
        return this.n;
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, INVOKE, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    private final void af() {
        if (this.n != null) {
            return;
        }
        if (!this.M) {
            throw new IllegalStateException("createPeer() called outside of onCreate");
        }
        if (this.Q && !isFinishing()) {
            throw new IllegalStateException("createPeer() called after destroyed.");
        }
        eieu eieuVarK = eiiy.k("CreateComponent");
        try {
            bb();
            eieuVarK.close();
            eieuVarK = eiiy.k("CreatePeer");
            try {
                try {
                    Object objBb = bb();
                    Activity activity = (Activity) ((ahhk) objBb).d.b();
                    if (!(activity instanceof MainActivity)) {
                        throw new IllegalStateException(a.L(activity, afjl.class, "Attempt to inject a Activity wrapper of type "));
                    }
                    MainActivity mainActivity = (MainActivity) activity;
                    mainActivity.getClass();
                    ahkn ahknVar = ((ahhk) objBb).b;
                    eyik eyikVar = ahknVar.cD;
                    eyik eyikVar2 = ((ahhk) objBb).ar;
                    ahnh ahnhVar = ahknVar.a;
                    eyik eyikVar3 = ahnhVar.Jm;
                    eyik eyikVar4 = ahnhVar.c;
                    eyik eyikVar5 = ((ahhk) objBb).at;
                    eyik eyikVar6 = ahknVar.hu;
                    ahng ahngVar = ahknVar.b;
                    eyik eyikVar7 = ahngVar.kI;
                    eyik eyikVar8 = ahnhVar.vh;
                    ahho ahhoVar = ((ahhk) objBb).c;
                    eyik eyikVar9 = ahhoVar.e;
                    eyik eyikVar10 = ahnhVar.Uk;
                    eyik eyikVar11 = ahnhVar.yw;
                    eyik eyikVar12 = ((ahhk) objBb).f;
                    eigp eigpVar = (eigp) ahknVar.aI.b();
                    eyik eyikVar13 = ((ahhk) objBb).ax;
                    tlt tltVar = (tlt) ((ahhk) objBb).n.b();
                    umn umnVar = (umn) ((ahhk) objBb).ay.b();
                    eyik eyikVar14 = ((ahhk) objBb).y;
                    eyik eyikVar15 = ((ahhk) objBb).aA;
                    Optional optionalOf = Optional.of(ahngVar.nB);
                    eyik eyikVar16 = ahngVar.c;
                    eyik eyikVar17 = ((ahhk) objBb).x;
                    sqw sqwVar = (sqw) ahngVar.mZ.b();
                    eyik eyikVar18 = ((ahhk) objBb).aC;
                    eyik eyikVar19 = ((ahhk) objBb).aD;
                    eyik eyikVar20 = ((ahhk) objBb).ao;
                    eyik eyikVar21 = ahknVar.cI;
                    eyik eyikVar22 = ahknVar.dz;
                    eyik eyikVar23 = ((ahhk) objBb).aJ;
                    eyik eyikVar24 = ((ahhk) objBb).ap;
                    eyik eyikVar25 = ((ahhk) objBb).E;
                    eyik eyikVar26 = ahngVar.aa;
                    eyik eyikVar27 = ((ahhk) objBb).ad;
                    eyik eyikVar28 = ((ahhk) objBb).aK;
                    eyik eyikVar29 = ahnhVar.HO;
                    Optional optionalEmpty = Optional.empty();
                    eyik eyikVar30 = ((ahhk) objBb).aL;
                    eyik eyikVar31 = ((ahhk) objBb).aN;
                    eyie.a(((ahhk) objBb).aO);
                    this.n = new afjl(mainActivity, eyikVar, eyikVar3, eyikVar4, eyikVar5, eyikVar6, eyikVar7, eyikVar8, eyikVar9, eyikVar10, eyikVar11, eyikVar12, eigpVar, eyikVar13, tltVar, umnVar, eyikVar14, optionalOf, eyikVar16, eyikVar17, sqwVar, eyikVar18, eyikVar19, eyikVar20, eyikVar21, eyikVar22, eyikVar23, eyikVar24, eyikVar25, eyikVar26, eyikVar27, eyikVar28, eyikVar29, optionalEmpty, eyikVar30, eyikVar31, Optional.empty(), ((ahhk) objBb).aP, ((ahhk) objBb).af, ahngVar.jd, (fdjx) ahnhVar.oS.b(), ahhoVar.aF, ahnhVar.aaV, ahngVar.nD, ahngVar.ko, ahngVar.mv, ahngVar.nE, ahngVar.nF, ahnhVar.qa, ahnhVar.Xm, ahnhVar.adE, ahngVar.jy, (apwj) ahngVar.nG.b(), ahnhVar.vR, ahnhVar.MX, ahngVar.jo);
                    eieuVarK.close();
                    this.n.O = this;
                } catch (ClassCastException e) {
                    throw new IllegalStateException("Missing entry point. If you're in a test with explicit entry points specified in your @TestRoot, check that you're not missing the one for this class.", e);
                }
            } finally {
            }
        } finally {
            try {
                eieuVarK.close();
                throw th;
            } catch (Throwable th) {
                th.addSuppressed(th);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ehld
    public final long D() {
        return this.O;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cukp
    public final /* synthetic */ eyhb E() {
        return new ehoe(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ehlg
    public final Class F() {
        return afjl.class;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ehlg
    public final /* bridge */ /* synthetic */ Object H() {
        afjl afjlVar = this.n;
        if (afjlVar == null) {
            throw new IllegalStateException("peer() called before initialized.");
        }
        if (this.Q) {
            throw new IllegalStateException("peer() called after destroyed.");
        }
        return afjlVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cukc
    protected final boolean I() {
        return ae().u.isEmpty();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cukf
    public final boolean K() {
        ae().u.isPresent();
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cukc
    protected final void L() {
        afjl afjlVarAe = ae();
        afjlVarAe.u.isPresent();
        if (afjlVarAe.n().e()) {
            dztc.a.d(new dzfh("HomeScreen"));
        } else if (afjlVarAe.n().d()) {
            dztc.a.d(new dzfh("ConversationScreen"));
        } else {
            super.L();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void M(Bundle bundle) {
        super.onCreate(bundle);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void N() {
        super.recreate();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cukf
    public final boolean O() {
        return ae().B();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hl, defpackage.lvj
    public final lvc P() {
        if (this.P == null) {
            this.P = new ehnr(this);
        }
        return this.P;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ContextThemeWrapper
    public final void applyOverrideConfiguration(Configuration configuration) {
        Context baseContext = getBaseContext();
        if (baseContext == null) {
            baseContext = this.N;
        }
        einp.b(baseContext);
        super.applyOverrideConfiguration(configuration);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.iy, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    protected final void attachBaseContext(Context context) {
        this.N = context;
        einp.a(context);
        super.attachBaseContext(context);
        this.N = null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cukn, defpackage.cukf, defpackage.cukc
    public final cuhe fa() {
        ae();
        return cuhe.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ecdl, android.app.Activity
    public final void finish() {
        eifp eifpVarA = this.L.a();
        try {
            super.finish();
            eifpVarA.close();
        } catch (Throwable th) {
            try {
                eifpVarA.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cukf
    protected final void fw(im imVar) {
        super.fw(imVar);
        afjl afjlVarAe = ae();
        afjlVarAe.u.isPresent();
        afjlVarAe.C();
        if (afjlVarAe.n().d()) {
            imVar.hide();
            return;
        }
        afjlVarAe.E();
        if (afjlVarAe.m() != null) {
            afjlVarAe.n().c();
        }
        if (afjlVarAe.n().e()) {
            imVar.hide();
        } else {
            imVar.show();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ecdl, defpackage.eg
    public final void h(ea eaVar) {
        super.h(eaVar);
        afjl afjlVarAe = ae();
        afjlVarAe.u.isPresent();
        if (eaVar instanceof acom) {
            afjlVarAe.A = ((acom) eaVar).H();
        }
        acrt acrtVar = afjlVarAe.A;
        if (acrtVar != null) {
            acrtVar.aO = afjlVarAe;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.iy
    public final boolean hb() {
        eifp eifpVarK = this.L.k();
        try {
            boolean zHb = super.hb();
            eifpVarK.close();
            return zHb;
        } catch (Throwable th) {
            try {
                eifpVarK.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.iy, android.app.Activity
    public final void invalidateOptionsMenu() {
        eifp eifpVarK = eidc.k();
        try {
            super.invalidateOptionsMenu();
            eifpVarK.close();
        } catch (Throwable th) {
            try {
                eifpVarK.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cukn, defpackage.iy
    public final void n(Toolbar toolbar) {
        afjl afjlVarAe = ae();
        afjlVarAe.u.isPresent();
        if (!afjlVarAe.n().e()) {
            afjlVarAe.C();
        }
        if (toolbar != null) {
            toolbar.setVisibility(8);
        } else {
            toolbar = null;
        }
        afjlVarAe.B = toolbar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a9  */
    @Override // defpackage.ecdl, defpackage.eg, defpackage.abi, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected final void onActivityResult(int i, int i2, Intent intent) {
        acrt acrtVarQ;
        eifp eifpVarR = this.L.r();
        try {
            super.onActivityResult(i, i2, intent);
            afjl afjlVarAe = ae();
            afjlVarAe.u.isPresent();
            cczi ccziVar = cpyl.q;
            if (((Boolean) ccziVar.e()).booleanValue() && (acrtVarQ = afjlVarAe.q()) != null && abxb.a() && cpyl.a() && ((Boolean) ccziVar.e()).booleanValue() && acrtVarQ.bs.get()) {
                Optional optional = (Optional) ((eyig) acrtVarQ.av).a;
                if (optional.isPresent()) {
                    ((tsi) optional.get()).a();
                }
            }
            if (i == 2) {
                if (i2 == -1) {
                    afjlVarAe.E();
                    ekrw ekrwVarI = afjl.a.i();
                    ekrwVarI.X(eksq.a, "Bugle");
                    ((ekrd) ekrwVarI.h("com/google/android/apps/messaging/main/MainActivityPeer", "onActivityResult", 2023, "MainActivityPeer.kt")).q("ConversationFragment is missing after launching AttachmentChooserActivity!");
                } else if (i2 == 1) {
                    afjlVarAe.b.finish();
                }
            } else if (i == 1038) {
                String string = i2 == -1 ? afjlVarAe.b.getString(R.string.manual_msisdn_complete_snack_bar_text) : afjlVarAe.b.getString(R.string.manual_msisdn_skipped_snack_bar_text_v2);
                string.getClass();
                adci.b(afjlVarAe.b, string);
            }
            eifpVarR.close();
        } catch (Throwable th) {
            try {
                eifpVarR.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ecdl, android.app.Activity, android.view.Window.Callback
    public final void onAttachedToWindow() {
        eifp eifpVarB = this.L.b();
        try {
            super.onAttachedToWindow();
            eifpVarB.close();
        } catch (Throwable th) {
            try {
                eifpVarB.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ecdl, defpackage.abi, android.app.Activity
    public final void onBackPressed() {
        eifp eifpVarC = this.L.c();
        try {
            super.onBackPressed();
            eifpVarC.close();
        } catch (Throwable th) {
            try {
                eifpVarC.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ecdl, defpackage.iy, defpackage.abi, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        ViewTreeObserver viewTreeObserver;
        eifp eifpVarS = this.L.s();
        try {
            super.onConfigurationChanged(configuration);
            afjl afjlVarAe = ae();
            afjlVarAe.u.isPresent();
            afjlVarAe.E();
            MainActivity mainActivity = afjlVarAe.b;
            if (afic.a(mainActivity, afjlVarAe.h.a) != afjlVarAe.H) {
                View viewFindViewById = mainActivity.findViewById(android.R.id.content);
                if (viewFindViewById != null && (viewTreeObserver = viewFindViewById.getViewTreeObserver()) != null) {
                    viewTreeObserver.addOnPreDrawListener(new afjd(afjlVarAe, viewFindViewById));
                }
                afjlVarAe.y();
            }
            eifpVarS.close();
        } catch (Throwable th) {
            try {
                eifpVarS.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Type inference failed for: r2v3, types: [ehoa, java.lang.Object] */
    @Override // defpackage.cukn, defpackage.cukf, defpackage.cukc, defpackage.cukp, defpackage.ecdl, defpackage.eg, defpackage.abi, defpackage.hl, android.app.Activity
    protected final void onCreate(Bundle bundle) {
        eibp eibpVar = this.L;
        eifp eifpVarT = eibpVar.t();
        try {
            this.M = true;
            af();
            ((ehnr) P()).h(eibpVar);
            bb().at().a();
            ae().u(bundle);
            einc.a(this).b = findViewById(android.R.id.content);
            afjl afjlVar = this.n;
            einf.a(this, agbg.class, new afjm(afjlVar));
            einf.a(this, abww.class, new afjn(afjlVar));
            this.M = false;
            eibpVar.m();
            eifpVarT.close();
        } catch (Throwable th) {
            try {
                eifpVarT.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.abi, android.app.Activity, android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i, Menu menu) {
        eifp eifpVarU = this.L.u();
        try {
            super.onCreatePanelMenu(i, menu);
            eifpVarU.close();
            return true;
        } catch (Throwable th) {
            try {
                eifpVarU.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cukp, defpackage.ecdl, defpackage.iy, defpackage.eg, android.app.Activity
    public final void onDestroy() {
        eifp eifpVarD = this.L.d();
        try {
            super.onDestroy();
            afjl afjlVarAe = ae();
            afjlVarAe.u.isPresent();
            afjlVarAe.E();
            afjlVarAe.M = null;
            this.Q = true;
            eifpVarD.close();
        } catch (Throwable th) {
            try {
                eifpVarD.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ecdl, android.app.Activity
    public final void onGetDirectActions(CancellationSignal cancellationSignal, Consumer consumer) {
        afjl afjlVarAe = ae();
        cancellationSignal.getClass();
        consumer.getClass();
        srp srpVar = afjlVarAe.K;
        super.onGetDirectActions(cancellationSignal, consumer);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Removed duplicated region for block: B:9:0x008b A[Catch: all -> 0x00bb, TryCatch #1 {all -> 0x00bb, blocks: (B:3:0x000a, B:6:0x004f, B:8:0x005e, B:9:0x008b, B:12:0x0097, B:14:0x009d, B:15:0x00ae), top: B:27:0x000a }] */
    @Override // defpackage.ecdl, defpackage.abi, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected final void onNewIntent(Intent intent) {
        eifp eifpVarE = this.L.e(intent);
        try {
            super.onNewIntent(intent);
            afjl afjlVarAe = ae();
            intent.getClass();
            Optional optional = afjlVarAe.u;
            optional.isPresent();
            ekrw ekrwVarH = afjl.a.h();
            ekrwVarH.X(eksq.a, "Bugle");
            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/main/MainActivityPeer", "onNewIntent", 772, "MainActivityPeer.kt")).C("onNewIntent: conversationId: %s, timestamp: %d", afjlVarAe.r(intent), intent.getLongExtra("intent_timestamp", 0L));
            ConversationId conversationIdR = afjlVarAe.r(intent);
            if (conversationIdR != null) {
                optional.isPresent();
                if (fdbq.f(conversationIdR, afjlVarAe.n().b)) {
                    afjlVarAe.L = true;
                    MainActivity mainActivity = afjlVarAe.b;
                    MessageCoreData messageCoreDataS = afjlVarAe.s(intent);
                    if (conversationIdR == null && (messageCoreDataS != null || intent.getBooleanExtra("open_keyboard", false))) {
                        ajso.d(afjlVarAe.n().b, intent, false);
                    }
                    mainActivity.setIntent(intent);
                    afjlVarAe.E();
                    afjlVarAe.s(intent);
                } else {
                    Bundle extras = intent.getExtras();
                    Integer numValueOf = Integer.valueOf(intent.getIntExtra("conversation_state", 1));
                    avmp avmpVar = (avmp) afjlVarAe.c.b();
                    MainActivity mainActivity2 = afjlVarAe.b;
                    avmpVar.x(mainActivity2, conversationIdR, numValueOf, (MessageCoreData) intent.getParcelableExtra("draft_data"), intent.getBooleanExtra("open_keyboard", false), extras);
                    mainActivity2.finish();
                }
            }
            eifpVarE.close();
        } catch (Throwable th) {
            try {
                eifpVarE.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cukf, defpackage.ecdl, android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        eifp eifpVarW = this.L.w();
        try {
            afjl afjlVarAe = ae();
            menuItem.getClass();
            afjlVarAe.u.isPresent();
            boolean z = true;
            if (!super.onOptionsItemSelected(menuItem)) {
                if (menuItem.getItemId() == 16908332) {
                    afjlVarAe.v();
                } else {
                    z = false;
                }
            }
            eifpVarW.close();
            return z;
        } catch (Throwable th) {
            try {
                eifpVarW.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cukf, defpackage.cukc, defpackage.ecdl, defpackage.eg, android.app.Activity
    protected final void onPause() {
        eifp eifpVarF = this.L.f();
        try {
            super.onPause();
            afjl afjlVarAe = ae();
            afjlVarAe.u.isPresent();
            afjlVarAe.F = true;
            ((dssz) afjlVarAe.d.b()).b();
            eifpVarF.close();
        } catch (Throwable th) {
            try {
                eifpVarF.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ecdl, android.app.Activity
    public final void onPerformDirectAction(String str, Bundle bundle, CancellationSignal cancellationSignal, Consumer consumer) {
        afjl afjlVarAe = ae();
        str.getClass();
        bundle.getClass();
        cancellationSignal.getClass();
        consumer.getClass();
        srp srpVar = afjlVarAe.K;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.abi, android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z, Configuration configuration) {
        eifp eifpVarX = this.L.x();
        try {
            super.onPictureInPictureModeChanged(z, configuration);
            eifpVarX.close();
        } catch (Throwable th) {
            try {
                eifpVarX.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ecdl, defpackage.iy, android.app.Activity
    protected final void onPostCreate(Bundle bundle) {
        eifp eifpVarY = this.L.y();
        try {
            super.onPostCreate(bundle);
            eifpVarY.close();
        } catch (Throwable th) {
            try {
                eifpVarY.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ecdl, defpackage.iy, defpackage.eg, android.app.Activity
    protected final void onPostResume() {
        eifp eifpVarG = this.L.g();
        try {
            super.onPostResume();
            eifpVarG.close();
        } catch (Throwable th) {
            try {
                eifpVarG.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cukf, defpackage.ecdl, android.app.Activity
    public final boolean onPrepareOptionsMenu(Menu menu) {
        eifp eifpVarK = eidc.k();
        try {
            boolean zOnPrepareOptionsMenu = super.onPrepareOptionsMenu(menu);
            eifpVarK.close();
            return zOnPrepareOptionsMenu;
        } catch (Throwable th) {
            try {
                eifpVarK.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ecdl, android.app.Activity
    public final void onProvideAssistContent(AssistContent assistContent) {
        uok uokVarP;
        super.onProvideAssistContent(assistContent);
        afjl afjlVarAe = ae();
        assistContent.getClass();
        afjlVarAe.u.isPresent();
        afjlVarAe.E();
        if (!((aqki) afjlVarAe.x.b()).a() || (uokVarP = afjlVarAe.p()) == null) {
            return;
        }
        uokVarP.d(assistContent);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cukc, defpackage.ecdl, defpackage.eg, defpackage.abi, android.app.Activity
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        eifp eifpVarZ = this.L.z();
        try {
            super.onRequestPermissionsResult(i, strArr, iArr);
            eifpVarZ.close();
        } catch (Throwable th) {
            try {
                eifpVarZ.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cukf, defpackage.cukc, android.app.Activity
    protected final void onRestart() {
        super.onRestart();
        afjl afjlVarAe = ae();
        afjlVarAe.u.isPresent();
        if (abxb.b() || abxb.a()) {
            Optional optional = (Optional) afjlVarAe.q.b();
            final fdap fdapVar = new fdap() { // from class: afip
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj) {
                    abxa abxaVar = (abxa) obj;
                    abxaVar.getClass();
                    abxaVar.e = true;
                    return fctx.a;
                }
            };
            optional.ifPresent(new Consumer() { // from class: afiq
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Consumer
                /* renamed from: accept */
                public final void z(Object obj) {
                    fdapVar.invoke(obj);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    return Consumer$CC.$default$andThen(this, consumer);
                }
            });
        }
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    @Override // defpackage.cukf, defpackage.cukc, defpackage.ecdl, defpackage.eg, android.app.Activity
    protected final void onResume() {
        eifp eifpVarH = this.L.h();
        try {
            super.onResume();
            final afjl afjlVarAe = ae();
            eieu eieuVarH = eiiy.h("MainActivity#onResume");
            try {
                afjlVarAe.u.isPresent();
                afjlVarAe.E = false;
                afjlVarAe.F = false;
                dssz dsszVar = (dssz) afjlVarAe.d.b();
                acgx acgxVar = (acgx) afjlVarAe.g.b();
                MainActivity mainActivity = afjlVarAe.b;
                dsszVar.a(acgxVar.a(mainActivity, null));
                afjlVarAe.A();
                if (afjlVarAe.L) {
                    Intent intent = mainActivity.getIntent();
                    intent.getClass();
                    afjlVarAe.x(intent, null, true);
                    afjlVarAe.w(intent, intent.getBooleanExtra("via_notification", false));
                    afjlVarAe.L = false;
                }
                if (!((crnp) afjlVarAe.n.b()).d() && afjlVarAe.n().c() && afjlVarAe.c() != null) {
                    afjlVarAe.z();
                }
                if (abxb.b() || abxb.a()) {
                    Optional optional = (Optional) afjlVarAe.q.b();
                    final fdap fdapVar = new fdap() { // from class: afiv
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj) {
                            abxa abxaVar = (abxa) obj;
                            abxaVar.getClass();
                            efxf efxfVar = (efxf) afjlVarAe.k.b();
                            fcsu fcsuVar = abxaVar.c;
                            efwo efwoVar = abxaVar.b.a;
                            if (((aram) fcsuVar.b()).a()) {
                                ekrw ekrwVarH = abxa.a.h();
                                ekrwVarH.X(eksq.a, "BugleAccountSignOut");
                                ekrd ekrdVar = (ekrd) ekrwVarH;
                                ekrdVar.X(new ekrz("is_restarted_from_backstack", Boolean.class, false, false), Boolean.valueOf(abxaVar.e));
                                ekrdVar.X(new ekrz("activity_account_id", efwo.class, false, false), abxaVar.d);
                                ekrdVar.X(new ekrz("last_selected_id", efwo.class, false, false), efwoVar);
                                ((ekrd) ekrdVar.h("com/google/android/apps/messaging/gaia/BackstackAccountSwitcherImpl", "onActivityResume", 65, "BackstackAccountSwitcherImpl.java")).q("BackstackSwitcher: onActivityResume, checking if we should switch accounts");
                            }
                            if (abxaVar.e && efwoVar != null && !Objects.equals(abxaVar.d, efwoVar)) {
                                efxfVar.b(efwoVar);
                            }
                            abxaVar.e = false;
                            return fctx.a;
                        }
                    };
                    optional.ifPresent(new Consumer() { // from class: afiw
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Consumer
                        /* renamed from: accept */
                        public final void z(Object obj) {
                            fdapVar.invoke(obj);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Consumer andThen(Consumer consumer) {
                            return Consumer$CC.$default$andThen(this, consumer);
                        }
                    });
                }
                fczl.a(eieuVarH, null);
                eifpVarH.close();
            } finally {
            }
        } catch (Throwable th) {
            try {
                eifpVarH.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cukc, defpackage.ecdl, defpackage.abi, defpackage.hl, android.app.Activity
    protected final void onSaveInstanceState(Bundle bundle) {
        eifp eifpVarA = this.L.A();
        try {
            super.onSaveInstanceState(bundle);
            afjl afjlVarAe = ae();
            bundle.getClass();
            afjlVarAe.u.isPresent();
            bundle.putParcelable("uistate", afjlVarAe.n().clone());
            bundle.putParcelable("usstate", afjlVarAe.o());
            bundle.putBoolean("rcscapabilityupdate", afjlVarAe.I);
            bundle.putBoolean("shouldclearactivitystack", afjlVarAe.J);
            afjlVarAe.E = true;
            eifpVarA.close();
        } catch (Throwable th) {
            try {
                eifpVarA.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    @Override // defpackage.cukf, defpackage.cukc, defpackage.ecdl, defpackage.iy, defpackage.eg, android.app.Activity
    protected final void onStart() {
        eifp eifpVarI = this.L.i();
        try {
            super.onStart();
            afjl afjlVarAe = ae();
            eieu eieuVarH = eiiy.h("MainActivity#onStart");
            try {
                afjlVarAe.u.isPresent();
                afjlVarAe.G = false;
                fczl.a(eieuVarH, null);
                eifpVarI.close();
            } finally {
            }
        } catch (Throwable th) {
            try {
                eifpVarI.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cukf, defpackage.cukc, defpackage.ecdl, defpackage.iy, defpackage.eg, android.app.Activity
    protected final void onStop() {
        eifp eifpVarJ = this.L.j();
        try {
            super.onStop();
            afjl afjlVarAe = ae();
            afjlVarAe.u.isPresent();
            afjlVarAe.G = true;
            eifpVarJ.close();
        } catch (Throwable th) {
            try {
                eifpVarJ.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ecdl, android.app.Activity
    public final void onUserInteraction() {
        eifp eifpVarL = this.L.l();
        try {
            super.onUserInteraction();
            eifpVarL.close();
        } catch (Throwable th) {
            try {
                eifpVarL.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    @Override // defpackage.ecdl, android.app.Activity, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) throws IOException {
        super.onWindowFocusChanged(z);
        afjl afjlVarAe = ae();
        afjlVarAe.u.isPresent();
        eieh eiehVarA = afjlVarAe.f.a("ConversationActivityPeer onWindowFocusChanged");
        try {
            if (((Boolean) ufg.a.e()).booleanValue()) {
                afjlVarAe.E();
                fczl.a(eiehVarA, null);
            } else {
                if (z) {
                    afjlVarAe.E();
                }
                fczl.a(eiehVarA, null);
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                fczl.a(eiehVarA, th);
                throw th2;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Activity
    public final void recreate() {
        ae().y();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ecdl, android.app.Activity, android.content.ContextWrapper, android.content.Context
    public final void startActivity(Intent intent) {
        if (ehlf.a(intent, getApplicationContext())) {
            eiid.n(intent);
        }
        super.startActivity(intent);
    }

    @Override // defpackage.ecdl, android.app.Activity, android.content.ContextWrapper, android.content.Context
    public final void startActivity(Intent intent, Bundle bundle) {
        if (ehlf.a(intent, getApplicationContext())) {
            eiid.n(intent);
        }
        super.startActivity(intent, bundle);
    }

    @Override // defpackage.iy
    protected final void r() {
    }

    @Override // defpackage.iy
    protected final void s() {
    }
}
