package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.provider.Settings;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.preference.Preference;
import androidx.preference.PreferenceScreen;
import androidx.preference.SwitchPreferenceCompat;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.label.settings.MessageOrganizationSettingsActivity;
import com.google.android.apps.messaging.notifications.settings.NotificationSettingsActivity;
import cunu.a;
import cunu.c;
import cunu.d;
import defpackage.ehol;
import j$.util.Objects;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cumg extends cvbv implements ehlg, eyhx, ehlc, ehnw, eifl {
    private cunu aj;
    private Context ak;
    private final lvn al = new lvn(this);
    private final eics an = new eics(this);
    private boolean ao;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public cumg() {
        ecem.c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ehlg
    public final Class F() {
        return cunu.class;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ecdm, defpackage.ea
    public final View M(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.an.k();
        try {
            View viewM = super.M(layoutInflater, viewGroup, bundle);
            eidc.q();
            return viewM;
        } catch (Throwable th) {
            try {
                eidc.q();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ea, defpackage.lvj
    public final lvc P() {
        return this.al;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ea
    public final void aA(boolean z) {
        if (z) {
            throw new IllegalArgumentException("Peered fragments cannot be retained, to avoid memory leaks. If you need a retained fragment, you should subclass Fragment directly. See http://go/tiktok-conformance-violations/FRAGMENT_SET_RETAIN_INSTANCE");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ea
    public final void aD(Intent intent) {
        if (ehlf.a(intent, z().getApplicationContext())) {
            eiid.n(intent);
        }
        aQ(intent);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ecdm, defpackage.ea
    public final boolean aM(MenuItem menuItem) {
        eifp eifpVarJ = this.an.j();
        try {
            boolean zAM = super.aM(menuItem);
            eifpVarJ.close();
            return zAM;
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
    @Override // defpackage.ea
    public final void aQ(Intent intent) {
        if (ehlf.a(intent, z().getApplicationContext())) {
            eiid.n(intent);
        }
        super.aQ(intent);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ea
    public final void aR(int i, int i2) {
        this.an.h(i, i2);
        eidc.q();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ozm, defpackage.ozx
    public final boolean aW(Preference preference) {
        cunu cunuVarH = H();
        if (!Objects.equals(preference.s, cunuVarH.R)) {
            return super.aW(preference);
        }
        Intent intent = new Intent("android.intent.action.RINGTONE_PICKER");
        intent.putExtra("android.intent.extra.ringtone.TYPE", 2);
        intent.putExtra("android.intent.extra.ringtone.SHOW_DEFAULT", true);
        intent.putExtra("android.intent.extra.ringtone.SHOW_SILENT", true);
        intent.putExtra("android.intent.extra.ringtone.DEFAULT_URI", Settings.System.DEFAULT_NOTIFICATION_URI);
        String strF = cunuVarH.h.f(cunuVarH.R, null);
        if (strF == null) {
            intent.putExtra("android.intent.extra.ringtone.EXISTING_URI", Settings.System.DEFAULT_NOTIFICATION_URI);
        } else if (strF.length() == 0) {
            intent.putExtra("android.intent.extra.ringtone.EXISTING_URI", (Parcelable) null);
        } else {
            intent.putExtra("android.intent.extra.ringtone.EXISTING_URI", Uri.parse(strF));
        }
        cunuVarH.f.startActivityForResult(intent, 1003);
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: H()Ljava/lang/Object; */
    /* JADX DEBUG: Possible override for method cvbv.aY()V */
    @Override // defpackage.ehlg
    /* renamed from: aY, reason: merged with bridge method [inline-methods] */
    public final cunu H() {
        cunu cunuVar = this.aj;
        if (cunuVar == null) {
            throw new IllegalStateException("peer() called before initialized.");
        }
        if (this.ao) {
            throw new IllegalStateException("peer() called after destroyed.");
        }
        return cunuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cvbv
    protected final /* bridge */ /* synthetic */ ehok aZ() {
        return new ehof(this, true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ecdm, defpackage.ea
    public final void ae(Bundle bundle) {
        this.an.k();
        try {
            super.ae(bundle);
            eidc.q();
        } catch (Throwable th) {
            try {
                eidc.q();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ecdm, defpackage.ea
    public final void af(int i, int i2, Intent intent) {
        eifp eifpVarF = this.an.f();
        try {
            super.af(i, i2, intent);
            cunu cunuVarH = H();
            if (i == 1001) {
                ((ajhd) cunuVarH.j.b()).ac(null, cunuVarH.i.f());
            }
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
    @Override // defpackage.cvbv, defpackage.ecdm, defpackage.ea
    public final void ag(Activity activity) {
        this.an.k();
        try {
            super.ag(activity);
            eidc.q();
        } catch (Throwable th) {
            try {
                eidc.q();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ecdm, defpackage.ea
    public final void ai() {
        eifp eifpVarB = this.an.b();
        try {
            super.ai();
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
    @Override // defpackage.ecdm, defpackage.ea
    public final void am() {
        this.an.k();
        try {
            super.am();
            eidc.q();
        } catch (Throwable th) {
            try {
                eidc.q();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ecdm, defpackage.ea
    public final void ao() {
        eifp eifpVarB = this.an.b();
        try {
            super.ao();
            cunu cunuVarH = H();
            cunuVarH.d();
            Optional optional = cunuVarH.U;
            if (optional == null || optional.isEmpty()) {
                cunu.a.p("smartsParentPreference was not found");
            } else if (!((crlk) cunuVarH.k.b()).e()) {
                cunuVarH.f.e().af((Preference) cunuVarH.U.get());
            }
            crqx crqxVar = (crqx) cunuVarH.l.b();
            if (crqxVar.f()) {
                ((PreferenceScreen) cunuVarH.V.get()).n(cunuVarH.f.Y(R.string.rich_cards_settings_enable_all_title));
            } else if (crqxVar.h()) {
                ((PreferenceScreen) cunuVarH.V.get()).n(cunuVarH.f.Y(R.string.rich_cards_settings_enable_link_preview_title));
            } else {
                ((PreferenceScreen) cunuVarH.V.get()).n(cunuVarH.f.Y(R.string.link_preview_enabled_pref_summary_off));
            }
            Optional optional2 = cunuVarH.t;
            optional2.isPresent();
            optional2.get();
            if (!craf.d) {
                Optional optional3 = cunuVarH.W;
                if (optional3 == null || optional3.isEmpty()) {
                    cunu.a.p("androidBubblePreference was not found");
                } else {
                    cunuVarH.f.e().af((Preference) cunuVarH.W.get());
                }
            }
            Optional optional4 = cunuVarH.X;
            if (optional4 == null || optional4.isEmpty()) {
                cunu.a.p("rcsPreference was not found");
            } else {
                ((PreferenceScreen) cunuVarH.X.get()).t = ((aijh) cunuVarH.g.b()).n(cunuVarH.f.e().j);
            }
            if (!((Boolean) crbf.D.e()).booleanValue()) {
                Optional optional5 = cunuVarH.Y;
                if (optional5 == null || optional5.isEmpty()) {
                    cunu.a.p("federatedLearningParentPreference was not found");
                } else {
                    cunuVarH.f.e().af((Preference) cunuVarH.Y.get());
                }
            }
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
    @Override // defpackage.aiif, defpackage.ea
    public final void ap(View view, Bundle bundle) {
        this.an.k();
        try {
            super.ap(view, bundle);
            eidc.q();
        } catch (Throwable th) {
            try {
                eidc.q();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ea
    public final void at(Bundle bundle) {
        Bundle bundle2 = this.m;
        boolean z = true;
        if (bundle2 != null && bundle2 != bundle) {
            z = false;
        }
        ejwl.m(z, "Cannot overwrite fragment arguments. See - http://go/tiktok/dev/dagger/fragmentpeers.md#argument");
        super.at(bundle);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ehlc
    @Deprecated
    public final Context bd() {
        if (this.ak == null) {
            this.ak = new ehnz(this, super.z());
        }
        return this.ak;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eifl
    public final eiik bf() {
        return this.an.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ehnw
    public final Locale bg() {
        return ehnv.a(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eifl
    public final void bh(eiik eiikVar, boolean z) {
        this.an.e(eiikVar, z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eifl
    public final void bi(eiik eiikVar) {
        this.an.b = eiikVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aiif
    protected final boolean bj() {
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:28:0x01c1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r43v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r43v1 */
    /* JADX WARN: Type inference failed for: r43v2, types: [eieu] */
    @Override // defpackage.cvbv, defpackage.ea
    public final void g(Context context) {
        this.an.k();
        try {
            if (this.ao) {
                throw new IllegalStateException("A Fragment cannot be attached more than once. Instead, create a new Fragment instance.");
            }
            super.g(context);
            if (this.aj == null) {
                try {
                    eieu eieuVarG = eiiy.g("com/google/android/apps/messaging/ui/appsettings/ApplicationSettingsFragment", 98, cumg.class, "CreateComponent");
                    try {
                        Object objBb = bb();
                        eieuVarG.close();
                        eieu eieuVarG2 = eiiy.g("com/google/android/apps/messaging/ui/appsettings/ApplicationSettingsFragment", 103, cumg.class, "CreatePeer");
                        try {
                            ahjr ahjrVar = ((ahhw) objBb).b;
                            efwo efwoVar = (efwo) ahjrVar.b.b();
                            ea eaVar = (ea) ((eyig) ((ahhw) objBb).e).a;
                            try {
                                if (!(eaVar instanceof cumg)) {
                                    throw new IllegalStateException(a.M(eaVar, cunu.class));
                                }
                                cumg cumgVar = (cumg) eaVar;
                                ahkn ahknVar = ((ahhw) objBb).a;
                                ahnh ahnhVar = ahknVar.a;
                                eyik eyikVar = ahnhVar.Uk;
                                crqv crqvVar = (crqv) ahknVar.aT.b();
                                cqzr cqzrVar = (cqzr) ahnhVar.pd.b();
                                eyik eyikVar2 = ahnhVar.yw;
                                crnf crnfVar = (crnf) ahnhVar.pg.b();
                                crmx crmxVar = (crmx) ahnhVar.pB.b();
                                eyik eyikVar3 = ahnhVar.BI;
                                eyik eyikVar4 = ahknVar.gF;
                                Optional optional = (Optional) ahknVar.mC.b();
                                cqjy cqjyVar = (cqjy) ahnhVar.Ci.b();
                                eyik eyikVar5 = ((ahhw) objBb).dC;
                                ehac ehacVar = (ehac) ((ahhw) objBb).g.b();
                                ehbb ehbbVar = (ehbb) ((ahhw) objBb).n.b();
                                egpr egprVar = (egpr) ((ahhw) objBb).f.b();
                                Optional optionalOf = Optional.of(ahknVar.cp());
                                Optional optionalOf2 = Optional.of(new cgbc());
                                eils eilsVar = (eils) ((ahhw) objBb).i.b();
                                crpp crppVar = (crpp) ahknVar.aU.b();
                                eyik eyikVar6 = ((ahhw) objBb).dD;
                                eyik eyikVar7 = ahjrVar.dx;
                                eyik eyikVar8 = ahnhVar.c;
                                Optional.of(eyie.a(((ahhw) objBb).dE));
                                Optional.of(((ahhw) objBb).h());
                                eygg eyggVarA = eyie.a(((ahhw) objBb).bd);
                                eyik eyikVar9 = ahnhVar.pG;
                                this.aj = new cunu(efwoVar, cumgVar, eyikVar, crqvVar, cqzrVar, eyikVar2, crnfVar, crmxVar, eyikVar3, eyikVar4, optional, cqjyVar, eyikVar5, ehacVar, ehbbVar, egprVar, optionalOf, optionalOf2, eilsVar, crppVar, eyikVar6, eyikVar7, eyikVar8, eyggVarA, eyikVar9, Optional.empty(), Optional.of(ahnhVar.r()), ahnhVar.rS(), ((ahhw) objBb).dF, ((ahhw) objBb).bZ, ahnhVar.zv, ahnhVar.qj, ((ahhw) objBb).bC, (Optional) ((ahhw) objBb).dG.b(), (Optional) ahknVar.cK.b(), ahknVar.b.ai());
                                eieuVarG2.close();
                                this.aj.ai = this;
                                this.Z.c(new ehns(this.an, this.al));
                            } catch (Throwable th) {
                                th = th;
                                Throwable th2 = th;
                                try {
                                    context.close();
                                    throw th2;
                                } catch (Throwable th3) {
                                    th2.addSuppressed(th3);
                                    throw th2;
                                }
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            context = eieuVarG2;
                        }
                    } finally {
                    }
                } catch (ClassCastException e) {
                    throw new IllegalStateException("Missing entry point. If you're in a test with explicit entry points specified in your @TestRoot, check that you're not missing the one for this class.", e);
                }
            }
            lvj lvjVar = this.E;
            if (lvjVar instanceof eifl) {
                eics eicsVar = this.an;
                if (eicsVar.a == null) {
                    eicsVar.e(((eifl) lvjVar).bf(), true);
                }
            }
            eidc.q();
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x00c2  */
    @Override // defpackage.aiif, defpackage.ozm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void gh(Bundle bundle, String str) {
        super.gh(bundle, str);
        final cunu cunuVarH = H();
        cpdt cpdtVar = cunuVarH.e;
        cpdtVar.c(bundle);
        cumg cumgVar = cunuVarH.f;
        cumgVar.b.f("bugle");
        cumgVar.f(R.xml.preferences_application);
        cumgVar.e().ag();
        cunuVarH.Q = cunuVarH.a(R.string.notifications_pref_key);
        cunuVarH.P = cumgVar.Y(R.string.notifications_enabled_pref_key);
        cunuVarH.Z = cunuVarH.a(R.string.notifications_remind_action_pref_key);
        cunuVarH.Q.ifPresent(new Consumer() { // from class: cumh
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Consumer
            /* renamed from: accept */
            public final void z(Object obj) {
                final cunu cunuVar = cunuVarH;
                Preference preference = (Preference) obj;
                if (cunu.f()) {
                    preference.t = new Intent(cunuVar.f.e().j, (Class<?>) NotificationSettingsActivity.class);
                } else {
                    preference.o = new ozb() { // from class: cumt
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.ozb
                        public final boolean a(Preference preference2) throws Resources.NotFoundException {
                            cunu cunuVar2 = cunuVar;
                            cumg cumgVar2 = cunuVar2.f;
                            String string = cumgVar2.G().getString(R.string.notifications_enabled_pref_key);
                            boolean z = cumgVar2.B().getBoolean(R.bool.notifications_enabled_pref_default);
                            crqv crqvVar = cunuVar2.h;
                            if (!crqvVar.q(string, z)) {
                                crqvVar.h(string, true);
                            }
                            cgld cgldVar = (cgld) cunuVar2.E.b();
                            Intent intentA = aiiw.d("android.settings.APP_NOTIFICATION_SETTINGS").a();
                            intentA.putExtra("android.provider.extra.APP_PACKAGE", cgldVar.a.getPackageName());
                            cumgVar2.startActivityForResult(intentA, 1001);
                            return true;
                        }
                    };
                }
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
        cunuVarH.R = cumgVar.Y(R.string.notification_sound_pref_key);
        cunuVarH.S = cunuVarH.b(cunuVarH.R);
        cunuVarH.U = cunuVarH.b(cumgVar.Y(R.string.smarts_settings_parent_pref));
        cunuVarH.V = cunuVarH.b(cumgVar.Y(R.string.rich_cards_settings_root_id));
        cunuVarH.W = cunuVarH.b(cumgVar.Y(R.string.bubble_settings_pref_key));
        cunuVarH.X = cunuVarH.b(cumgVar.Y(R.string.rcs_pref_key));
        final Optional optionalB = cunuVarH.b(cumgVar.Y(R.string.super_sort_pref_key));
        if (((Boolean) agnl.a.e()).booleanValue()) {
            fcsu fcsuVar = cunuVarH.w;
            if (((Optional) fcsuVar.b()).isPresent()) {
                ((Optional) fcsuVar.b()).ifPresent(new Consumer() { // from class: cunh
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Consumer
                    /* renamed from: accept */
                    public final void z(Object obj) {
                        final cumg cumgVar2 = cunuVarH.f;
                        cumgVar2.getClass();
                        final fdap fdapVar = new fdap() { // from class: afdb
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdap
                            public final Object invoke(Object obj2) {
                                Preference preference = (Preference) obj2;
                                preference.getClass();
                                boolean zBooleanValue = ((Boolean) agnl.a.e()).booleanValue();
                                ozm ozmVar = cumgVar2;
                                if (zBooleanValue) {
                                    preference.t = new Intent(ozmVar.e().j, (Class<?>) MessageOrganizationSettingsActivity.class);
                                } else {
                                    ozmVar.e().af(preference);
                                }
                                return fctx.a;
                            }
                        };
                        optionalB.ifPresent(new Consumer() { // from class: afdc
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Consumer
                            /* renamed from: accept */
                            public final void z(Object obj2) {
                                fdapVar.invoke(obj2);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                return Consumer$CC.$default$andThen(this, consumer);
                            }
                        });
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                        return Consumer$CC.$default$andThen(this, consumer);
                    }
                });
            } else {
                cunu.a.p("Message organization entry point absent, removing message organization preference");
                optionalB.ifPresent(new Consumer() { // from class: cuni
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Consumer
                    /* renamed from: accept */
                    public final void z(Object obj) {
                        cunuVarH.f.e().af((Preference) obj);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                        return Consumer$CC.$default$andThen(this, consumer);
                    }
                });
            }
        }
        cunuVarH.Y = cunuVarH.b(cumgVar.Y(R.string.federated_learning_settings_parent_pref_key));
        cunuVarH.e(cumgVar.e().q());
        cunuVarH.T = cunuVarH.b(cunuVarH.v.b());
        cunuVarH.T.ifPresent(new Consumer() { // from class: cumk
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Consumer
            /* renamed from: accept */
            public final void z(Object obj) {
                final cunu cunuVar = cunuVarH;
                ((Preference) obj).o = new ozb() { // from class: cumr
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ozb
                    public final boolean a(Preference preference) {
                        ((cupo) cunuVar.o.b()).c();
                        return true;
                    }
                };
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
        cunuVarH.c();
        if (cunuVarH.n.q()) {
            cumgVar.f(R.xml.preferences_application_debug);
        }
        Optional optional = cunuVarH.U;
        if (optional != null && optional.isPresent()) {
            ((PreferenceScreen) cunuVarH.U.get()).t = ((aijh) cunuVarH.g.b()).f(cumgVar.e().j);
        }
        cunuVarH.b(cumgVar.Y(R.string.hqms_pref_key)).ifPresent(new Consumer() { // from class: cune
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Consumer
            /* renamed from: accept */
            public final void z(Object obj) {
                cunu cunuVar = cunuVarH;
                egbf egbfVar = (egbf) cunuVar.A.b();
                efwo efwoVar = cunuVar.d;
                efwoVar.getClass();
                cunuVar.p.a(egbfVar.a(efwoVar), new cunk(cunuVar, (Preference) obj));
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
        Optional optionalB2 = cunuVarH.b(cumgVar.Y(R.string.protection_safety_settings_pref_key));
        Optional optionalB3 = cunuVarH.b(cumgVar.Y(R.string.spam_settings_pref_key));
        optionalB2.ifPresent(new Consumer() { // from class: cuml
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Consumer
            /* renamed from: accept */
            public final void z(Object obj) {
                cunu cunuVar = cunuVarH;
                ((Preference) obj).t = ((aijh) cunuVar.g.b()).m(cunuVar.f.e().j);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
        optionalB3.ifPresent(new Consumer() { // from class: cumm
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Consumer
            /* renamed from: accept */
            public final void z(Object obj) {
                cunuVarH.f.e().af((Preference) obj);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
        if (craf.d) {
            cunuVarH.W.ifPresent(new Consumer() { // from class: cumn
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Consumer
                /* renamed from: accept */
                public final void z(Object obj) {
                    cgld cgldVar = (cgld) cunuVarH.E.b();
                    Intent intent = new Intent("android.settings.APP_NOTIFICATION_BUBBLE_SETTINGS");
                    Context context = cgldVar.a;
                    intent.putExtra("android.provider.extra.APP_PACKAGE", context.getPackageName());
                    intent.putExtra("app_uid", context.getApplicationInfo().uid);
                    ((PreferenceScreen) obj).t = intent;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    return Consumer$CC.$default$andThen(this, consumer);
                }
            });
        }
        Optional optional2 = cunuVarH.V;
        if (optional2 != null && optional2.isPresent()) {
            Context context = cumgVar.e().j;
            efwo efwoVar = cunuVarH.d;
            Intent intentO = ((aijh) cunuVarH.g.b()).o(context);
            efyp.c(intentO, efwoVar);
            ((PreferenceScreen) cunuVarH.V.get()).t = intentO;
        }
        Optional optional3 = cunuVarH.Y;
        if (optional3 != null && optional3.isPresent()) {
            if (((Boolean) crbf.D.e()).booleanValue() && cunuVarH.m.isPresent()) {
                ((PreferenceScreen) cunuVarH.Y.get()).t = ((aijh) cunuVarH.g.b()).b(cumgVar.e().j);
            } else {
                cumgVar.e().af((Preference) cunuVarH.Y.get());
            }
        }
        Optional optionalB4 = cunuVarH.b(cumgVar.Y(R.string.advanced_pref_key));
        boolean booleanExtra = cumgVar.G().getIntent().getBooleanExtra("top_level_settings", false);
        if (optionalB4.isPresent()) {
            if (booleanExtra) {
                ((PreferenceScreen) optionalB4.get()).t = ((aijh) cunuVarH.g.b()).j(cumgVar.e().j);
            } else {
                cumgVar.e().af((Preference) optionalB4.get());
            }
        }
        cunuVarH.b(cumgVar.Y(R.string.swipe_action_pref_key)).ifPresent(new Consumer() { // from class: cumo
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Consumer
            /* renamed from: accept */
            public final void z(Object obj) {
                PreferenceScreen preferenceScreen = (PreferenceScreen) obj;
                preferenceScreen.N(true);
                cunu cunuVar = cunuVarH;
                preferenceScreen.t = ((aijh) cunuVar.g.b()).p(cunuVar.f.e().j);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
        cunuVarH.b(cumgVar.Y(R.string.about_app_pref_key)).ifPresent(new Consumer() { // from class: cump
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Consumer
            /* renamed from: accept */
            public final void z(Object obj) {
                cunu cunuVar = cunuVarH;
                ((PreferenceScreen) obj).t = ((aijh) cunuVar.g.b()).i(cunuVar.f.e().j);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
        Optional optionalB5 = cunuVarH.b(cumgVar.Y(R.string.google_account_pref_key));
        if (!optionalB5.isEmpty()) {
            cunuVarH.ae = Optional.of(new AtomicReference());
            cunuVarH.g();
            cumgVar.e().af((Preference) optionalB5.get());
            ehbb ehbbVar = cunuVarH.q;
            fhfu fhfuVar = cunuVarH.F;
            efwo efwoVar2 = cunuVarH.d;
            ((aurx) fhfuVar.a.b()).getClass();
            axky axkyVar = (axky) fhfuVar.b.b();
            axkyVar.getClass();
            egbf egbfVar = (egbf) fhfuVar.c.b();
            egbfVar.getClass();
            egzh egzhVar = (egzh) fhfuVar.d.b();
            egzhVar.getClass();
            fdjx fdjxVar = (fdjx) fhfuVar.e.b();
            fdjxVar.getClass();
            ehbbVar.g(R.id.bnr_ui_data_local_subscription_id, new fhfr(new fhft(axkyVar, egbfVar, egzhVar, fdjxVar, (Optional) ((eyig) fhfuVar.f).a, fhfuVar.g, efwoVar2)), new cunr(cunuVarH));
        }
        cunuVarH.aa = cunuVarH.a(R.string.split_view_pref_key);
        cunuVarH.aa.ifPresent(new Consumer() { // from class: cunc
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Consumer
            /* renamed from: accept */
            public final void z(Object obj) {
                Preference preference = (Preference) obj;
                final cunu cunuVar = cunuVarH;
                cumg cumgVar2 = cunuVar.f;
                Context contextZ = cumgVar2.z();
                contextZ.getClass();
                if (afic.b(contextZ)) {
                    preference.n = new oza() { // from class: cums
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.oza
                        public final boolean a(Preference preference2, Object obj2) {
                            cqbd cqbdVarC = cunu.a.c();
                            cqbdVarC.I("Split view prefs changed");
                            cqbdVarC.A("newValue", obj2);
                            cqbdVarC.r();
                            Boolean bool = (Boolean) obj2;
                            afic.a = bool;
                            cunu cunuVar2 = cunuVar;
                            avmp avmpVar = (avmp) cunuVar2.x.b();
                            Context contextZ2 = cunuVar2.f.z();
                            contextZ2.getClass();
                            avmpVar.l(contextZ2, null);
                            ((ains) cunuVar2.y.b()).e("Bugle.SplitView.Toggle.Count", bool.booleanValue() ? 1 : 0);
                            return true;
                        }
                    };
                } else {
                    cumgVar2.e().af(preference);
                }
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
        cunuVarH.ab = cunuVarH.a(R.string.pinch_zoom_pref_key);
        if (!cunuVarH.ab.isEmpty()) {
            eygg eyggVar = cunuVarH.z;
            if (!((Optional) eyggVar.b()).isEmpty()) {
                if (cpdtVar.b()) {
                    ((SwitchPreferenceCompat) cunuVarH.ab.get()).G(false);
                    ((SwitchPreferenceCompat) cunuVarH.ab.get()).N(false);
                    cunuVarH.p.a(((cvub) ((Optional) eyggVar.b()).get()).a(), cunuVarH.B);
                    ((SwitchPreferenceCompat) cunuVarH.ab.get()).n = new eilq(cunuVarH.u, "ApplicationSettingsFragmentPeer:setupPinchZoomPreference", new oza() { // from class: cumv
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.oza
                        public final boolean a(final Preference preference, Object obj) {
                            cunu cunuVar = cunuVarH;
                            eygg eyggVar2 = cunuVar.z;
                            if (((Optional) eyggVar2.b()).isEmpty()) {
                                return false;
                            }
                            boolean zEquals = Boolean.TRUE.equals(obj);
                            cunuVar.ab.ifPresent(new Consumer() { // from class: cumw
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Consumer
                                /* renamed from: accept */
                                public final void z(Object obj2) {
                                    cqce cqceVar = cunu.a;
                                    preference.G(false);
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                    return Consumer$CC.$default$andThen(this, consumer);
                                }
                            });
                            ((cvub) ((Optional) eyggVar2.b()).get()).b(zEquals);
                            return false;
                        }
                    });
                } else {
                    cumgVar.e().af((Preference) cunuVarH.ab.get());
                }
            }
        }
        Optional optionalA = cunuVarH.a(R.string.choose_theme_pref_key);
        fcsu fcsuVar2 = cunuVarH.I;
        ((cpch) fcsuVar2.b()).h();
        boolean z = craf.c;
        if (z) {
            optionalA.ifPresent(new Consumer() { // from class: cunb
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Consumer
                /* renamed from: accept */
                public final void z(Object obj) {
                    Preference preference = (Preference) obj;
                    final cunu cunuVar = cunuVarH;
                    preference.o = new ozb() { // from class: cumx
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.ozb
                        public final boolean a(Preference preference2) {
                            final addl addlVar = (addl) ((acsd) cunuVar.J.b()).d.b();
                            Context context2 = addlVar.c;
                            context2.getClass();
                            eeji eejiVar = new eeji(context2);
                            eejiVar.t(addlVar.d, addlVar.e, new addk(addlVar));
                            eejiVar.u(R.string.theme_setting_dialog_title);
                            eejiVar.r(android.R.string.ok, new eigf(addlVar.b, "com/google/android/apps/messaging/home/theme/ThemeSettingDialog", "show", 74, "ThemeSettingDialog#onSelectionChanged", new DialogInterface.OnClickListener() { // from class: addi
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i) {
                                    addl addlVar2 = addlVar;
                                    int i2 = addlVar2.e;
                                    if (i2 == 0) {
                                        addlVar2.a.f(1);
                                    } else if (i2 == 1) {
                                        addlVar2.a.f(2);
                                    } else {
                                        if (i2 != 2) {
                                            return;
                                        }
                                        addlVar2.a.f(-1);
                                    }
                                }
                            }));
                            eejiVar.m(android.R.string.cancel, null);
                            eejiVar.q(new DialogInterface.OnDismissListener() { // from class: addj
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // android.content.DialogInterface.OnDismissListener
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    addl addlVar2 = addlVar;
                                    addlVar2.c = null;
                                    iv ivVar = addlVar2.f;
                                    if (ivVar != null) {
                                        ivVar.dismiss();
                                        addlVar2.f = null;
                                    }
                                }
                            });
                            addlVar.f = eejiVar.create();
                            addlVar.f.show();
                            return true;
                        }
                    };
                    preference.N(true);
                    int iA = ((cpch) cunuVar.I.b()).a();
                    if (iA == 1) {
                        preference.J(R.string.theme_setting_dialog_options_light_mode);
                    } else if (iA != 2) {
                        preference.J(R.string.theme_setting_dialog_options_system_default_mode);
                    } else {
                        preference.J(R.string.theme_setting_dialog_options_dark_mode);
                    }
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    return Consumer$CC.$default$andThen(this, consumer);
                }
            });
        } else {
            optionalA.ifPresent(new Consumer() { // from class: cuna
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Consumer
                /* renamed from: accept */
                public final void z(Object obj) {
                    cunuVarH.f.e().af((Preference) obj);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    return Consumer$CC.$default$andThen(this, consumer);
                }
            });
        }
        Optional optionalA2 = cunuVarH.a(R.string.choose_theme_legacy_pref_key);
        ((cpch) fcsuVar2.b()).h();
        if (z) {
            optionalA2.ifPresent(new Consumer() { // from class: cumi
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Consumer
                /* renamed from: accept */
                public final void z(Object obj) {
                    cunuVarH.f.e().af((SwitchPreferenceCompat) obj);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    return Consumer$CC.$default$andThen(this, consumer);
                }
            });
        } else {
            optionalA2.ifPresent(new Consumer() { // from class: cumj
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Consumer
                /* renamed from: accept */
                public final void z(Object obj) {
                    SwitchPreferenceCompat switchPreferenceCompat = (SwitchPreferenceCompat) obj;
                    final cunu cunuVar = cunuVarH;
                    switchPreferenceCompat.o = new ozb() { // from class: cumz
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.ozb
                        public final boolean a(Preference preference) {
                            fcsu fcsuVar3 = ((acsd) cunuVar.J.b()).b;
                            if (((cpch) fcsuVar3.b()).g()) {
                                ((cpch) fcsuVar3.b()).b();
                                return true;
                            }
                            ((cpch) fcsuVar3.b()).c();
                            return true;
                        }
                    };
                    switchPreferenceCompat.k(((cpch) cunuVar.I.b()).g());
                    switchPreferenceCompat.N(true);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    return Consumer$CC.$default$andThen(this, consumer);
                }
            });
        }
        cunuVarH.a(R.string.gemini_screen_pref_key).ifPresent(new Consumer() { // from class: cunf
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Consumer
            /* renamed from: accept */
            public final void z(Object obj) {
                Preference preference = (Preference) obj;
                boolean zBooleanValue = ((Boolean) ((cczi) crbf.ak.get()).e()).booleanValue();
                cunu cunuVar = cunuVarH;
                if (!zBooleanValue || cunuVar.L.isEmpty()) {
                    cunuVar.f.e().af(preference);
                    return;
                }
                cumg cumgVar2 = cunuVar.f;
                preference.M(cumgVar2.Y(R.string.gemini_settings_page_title));
                preference.t = ((aijh) cunuVar.g.b()).c(cumgVar2.e().j);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
        cunuVarH.ac = cunuVarH.a(R.string.vmt_pref_key);
        cunuVarH.ac.ifPresent(new Consumer() { // from class: cung
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Consumer
            /* renamed from: accept */
            public final void z(Object obj) {
                PreferenceScreen preferenceScreen = (PreferenceScreen) obj;
                boolean zBooleanValue = ((Boolean) ((cczi) stu.a.get()).e()).booleanValue();
                cunu cunuVar = cunuVarH;
                if (zBooleanValue) {
                    Optional optional4 = cunuVar.D;
                    if (!optional4.isEmpty()) {
                        optional4.get();
                        preferenceScreen.L(R.string.vmt_preference_page_title);
                        preferenceScreen.t = syc.a(cunuVar.f.e().j);
                        return;
                    }
                }
                cunuVar.f.e().af(preferenceScreen);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
        cunuVarH.ag = cunuVarH.a(R.string.fast_photo_send_pref_key);
        if (!cunuVarH.ag.isEmpty()) {
            ((SwitchPreferenceCompat) cunuVarH.ag.get()).G(false);
            ((SwitchPreferenceCompat) cunuVarH.ag.get()).N(false);
            if (!cunuVarH.M.a()) {
                cunuVarH.q.g(R.id.fast_image_sending_setting_subscription_id, new cqtb((cqtc) cunuVarH.H.b()), new cunq(cunuVarH));
                ((SwitchPreferenceCompat) cunuVarH.ag.get()).n = new eilq(cunuVarH.u, "ApplicationSettingsFragmentPeer:setupFastImageSendingPreference", new oza() { // from class: cumy
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.oza
                    public final boolean a(Preference preference, Object obj) {
                        final cqtc cqtcVar = (cqtc) cunuVarH.H.b();
                        final boolean zEquals = Boolean.TRUE.equals(obj);
                        cqtcVar.b.a(cqtcVar.b().j(new ejvr() { // from class: cqta
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.ejvr
                            public final Object apply(Object obj2) {
                                cqtc cqtcVar2 = cqtcVar;
                                cqsz cqszVar = (cqsz) obj2;
                                if (zEquals) {
                                    cqsy cqsyVar = (cqsy) cqszVar.toBuilder();
                                    cqsyVar.copyOnWrite();
                                    cqsz cqszVar2 = (cqsz) cqsyVar.instance;
                                    cqszVar2.b |= 4;
                                    cqszVar2.e = true;
                                    int iIntValue = ((Integer) cqtd.a.e()).intValue();
                                    cqsyVar.copyOnWrite();
                                    cqsz cqszVar3 = (cqsz) cqsyVar.instance;
                                    cqszVar3.b = 1 | cqszVar3.b;
                                    cqszVar3.c = iIntValue;
                                    int iIntValue2 = ((Integer) cqtd.b.e()).intValue();
                                    cqsyVar.copyOnWrite();
                                    cqsz cqszVar4 = (cqsz) cqsyVar.instance;
                                    cqszVar4.b |= 2;
                                    cqszVar4.d = iIntValue2;
                                    cqsz cqszVar5 = (cqsz) cqsyVar.build();
                                    ((ains) cqtcVar2.c.b()).c("Bugle.Media.FastImageSending.OptIn.Count");
                                    return cqszVar5;
                                }
                                cqsy cqsyVar2 = (cqsy) cqszVar.toBuilder();
                                cqsyVar2.copyOnWrite();
                                cqsz cqszVar6 = (cqsz) cqsyVar2.instance;
                                cqszVar6.b |= 4;
                                cqszVar6.e = false;
                                int iIntValue3 = ((Integer) cqtd.c.e()).intValue();
                                cqsyVar2.copyOnWrite();
                                cqsz cqszVar7 = (cqsz) cqsyVar2.instance;
                                cqszVar7.b = 1 | cqszVar7.b;
                                cqszVar7.c = iIntValue3;
                                int iIntValue4 = ((Integer) cqtd.d.e()).intValue();
                                cqsyVar2.copyOnWrite();
                                cqsz cqszVar8 = (cqsz) cqsyVar2.instance;
                                cqszVar8.b |= 2;
                                cqszVar8.d = iIntValue4;
                                cqsz cqszVar9 = (cqsz) cqsyVar2.build();
                                ((ains) cqtcVar2.c.b()).c("Bugle.Media.FastImageSending.OptOut.Count");
                                return cqszVar9;
                            }
                        }), cqtc.a);
                        return false;
                    }
                });
            }
        }
        cunuVarH.ad = cunuVarH.a(R.string.send_sound_pref_key);
        if (!cunuVarH.ad.isEmpty()) {
            ((Preference) cunuVarH.ad.get()).L(R.string.incoming_outgoing_sound_pref_title);
        }
        cunuVarH.ah = cunuVarH.a(R.string.expressive_animations_pref_key);
        if (cunuVarH.ah.isEmpty()) {
            return;
        }
        Optional optional4 = cunuVarH.K;
        if (optional4.isEmpty()) {
            cumgVar.e().af((Preference) cunuVarH.ah.get());
            return;
        }
        SwitchPreferenceCompat switchPreferenceCompat = (SwitchPreferenceCompat) cunuVarH.ah.get();
        switchPreferenceCompat.L(R.string.expressive_animations_pref_title);
        ((SwitchPreferenceCompat) cunuVarH.ah.get()).G(false);
        ((SwitchPreferenceCompat) cunuVarH.ah.get()).N(false);
        cunuVarH.q.g(R.id.expressive_animations_settings_subscription_id, ((culc) optional4.get()).a(), new cunn(cunuVarH));
        ((SwitchPreferenceCompat) cunuVarH.ah.get()).n = new eilq(cunuVarH.u, "ApplicationSettingsFragmentPeer:setupExpressiveAnimationsPreference", new oza() { // from class: cumq
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.oza
            public final boolean a(Preference preference, Object obj) {
                ((culc) cunuVarH.K.get()).c(Boolean.TRUE.equals(obj));
                return false;
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ea
    public final LayoutInflater go(Bundle bundle) {
        this.an.k();
        try {
            LayoutInflater layoutInflaterAO = aO();
            LayoutInflater layoutInflaterCloneInContext = layoutInflaterAO.cloneInContext(new ehol.a(layoutInflaterAO, this));
            LayoutInflater layoutInflaterCloneInContext2 = layoutInflaterCloneInContext.cloneInContext(new ehnz(this, layoutInflaterCloneInContext));
            eidc.q();
            return layoutInflaterCloneInContext2;
        } catch (Throwable th) {
            try {
                eidc.q();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ecdm, defpackage.ozm, defpackage.ea
    public final void h(Bundle bundle) {
        fcsu fcsuVar;
        this.an.k();
        try {
            super.h(bundle);
            final cunu cunuVarH = H();
            cunuVarH.s.ifPresent(new Consumer() { // from class: cumu
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Consumer
                /* renamed from: accept */
                public final void z(Object obj) {
                    egyi egyiVarA = ((clfl) obj).a();
                    egzr egzrVar = egzr.FEW_SECONDS;
                    cunu cunuVar = cunuVarH;
                    cunuVar.p.b(egyiVarA, egzrVar, cunuVar.new c());
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    return Consumer$CC.$default$andThen(this, consumer);
                }
            });
            cunuVarH.N = cunuVarH.new d();
            egpr egprVar = cunuVarH.r;
            egprVar.j(cunuVarH.N);
            cunuVarH.O = cunuVarH.new a();
            egprVar.j(cunuVarH.O);
            cunuVarH.af = cunuVarH.b(cunuVarH.f.Y(R.string.swipe_action_pref_key));
            if (!cunuVarH.af.isEmpty() && (fcsuVar = cunuVarH.G) != null) {
                cunuVarH.q.g(R.id.swipe_action_settings_summary_subscription_id, new cvbj((cvbm) fcsuVar.b()), new ehay() { // from class: cunj
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ehay
                    public final /* synthetic */ void a(Throwable th) {
                        ehax.a(th);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ehay
                    public final void b(Object obj) {
                        Optional optional = (Optional) obj;
                        if (optional.isPresent()) {
                            cunu cunuVar = cunuVarH;
                            Preference preference = (Preference) cunuVar.af.get();
                            Context contextZ = cunuVar.f.z();
                            contextZ.getClass();
                            cvbc cvbcVar = (cvbc) optional.get();
                            cvbb cvbbVarB = cvbb.b(cvbcVar.c);
                            if (cvbbVarB == null) {
                                cvbbVarB = cvbb.ARCHIVE;
                            }
                            cvbb cvbbVarB2 = cvbb.b(cvbcVar.d);
                            if (cvbbVarB2 == null) {
                                cvbbVarB2 = cvbb.ARCHIVE;
                            }
                            String strA = cvbm.a(contextZ, cvbbVarB2);
                            String strA2 = cvbm.a(contextZ, cvbbVarB);
                            preference.n(contextZ.getString(R.string.swipe_actions_summary_right, strA) + "\n" + contextZ.getString(R.string.swipe_actions_summary_left, strA2));
                        }
                    }
                });
            }
            eidc.q();
        } catch (Throwable th) {
            try {
                eidc.q();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ecdm, defpackage.ozm, defpackage.ea
    public final void i() {
        eifp eifpVarB = this.an.b();
        try {
            super.i();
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
    @Override // defpackage.ecdm, defpackage.ea
    public final void j() {
        eifp eifpVarA = this.an.a();
        try {
            super.j();
            this.ao = true;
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
    @Override // defpackage.ecdm, defpackage.ea
    public final void k(Bundle bundle) {
        this.an.k();
        try {
            super.k(bundle);
            H().e.a(bundle);
            eidc.q();
        } catch (Throwable th) {
            try {
                eidc.q();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ecdm, defpackage.ozm, defpackage.ea
    public final void l() {
        this.an.k();
        try {
            super.l();
            cunu cunuVarH = H();
            cunuVarH.f.e().q().registerOnSharedPreferenceChangeListener(cunuVarH);
            eidc.q();
        } catch (Throwable th) {
            try {
                eidc.q();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ecdm, defpackage.ozm, defpackage.ea
    public final void m() {
        this.an.k();
        try {
            super.m();
            cunu cunuVarH = H();
            cunuVarH.f.e().q().unregisterOnSharedPreferenceChangeListener(cunuVarH);
            eidc.q();
        } catch (Throwable th) {
            try {
                eidc.q();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cvbv, defpackage.ea
    public final Context z() {
        if (super.z() == null) {
            return null;
        }
        return bd();
    }
}
