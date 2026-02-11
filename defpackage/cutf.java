package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.preference.Preference;
import androidx.preference.PreferenceScreen;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.ui.appsettings.PhoneNumberPreference;
import cuty.a;
import cuty.b;
import cuty.c;
import cuty.d;
import cuty.e;
import cuty.f;
import cuty.g;
import defpackage.ehol;
import j$.time.Duration;
import j$.time.Instant;
import j$.util.Collection;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import j$.util.function.Function$CC;
import j$.util.function.Predicate$CC;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cutf extends cvbz implements ehlg, eyhx, ehlc, ehnw, eifl, einn {
    private cuty aj;
    private Context ak;
    private final lvn al = new lvn(this);
    private final eics an = new eics(this);
    private final eino ao = new eino();
    private boolean ap;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public cutf() {
        ecem.c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ehlg
    public final Class F() {
        return cuty.class;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ecdm, defpackage.ea
    public final View M(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.an.k();
        try {
            View viewM = super.M(layoutInflater, viewGroup, bundle);
            if (viewM == null) {
                cuub.a(this, H());
            }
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
    /* JADX DEBUG: Method merged with bridge method: H()Ljava/lang/Object; */
    /* JADX DEBUG: Possible override for method cvbz.aY()V */
    @Override // defpackage.ehlg
    /* renamed from: aY, reason: merged with bridge method [inline-methods] */
    public final cuty H() {
        cuty cutyVar = this.aj;
        if (cutyVar == null) {
            throw new IllegalStateException("peer() called before initialized.");
        }
        if (this.ap) {
            throw new IllegalStateException("peer() called after destroyed.");
        }
        return cutyVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cvbz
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
            H().ao.af(i, i2, intent);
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
    @Override // defpackage.cvbz, defpackage.ecdm, defpackage.ea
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
            cuty cutyVarH = H();
            cutyVarH.ao.e().q().unregisterOnSharedPreferenceChangeListener(cutyVarH);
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
            cuty cutyVarH = H();
            cutyVarH.ao.e().q().registerOnSharedPreferenceChangeListener(cutyVarH);
            cutyVarH.g();
            cutyVarH.f();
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
            einc.b(this).b = view;
            H();
            cuub.a(this, H());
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
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    @Override // defpackage.cvbz, defpackage.ea
    public final void g(Context context) {
        eieu eieuVar;
        this.an.k();
        try {
            if (this.ap) {
                throw new IllegalStateException("A Fragment cannot be attached more than once. Instead, create a new Fragment instance.");
            }
            super.g(context);
            if (this.aj == null) {
                try {
                    eieu eieuVarG = eiiy.g("com/google/android/apps/messaging/ui/appsettings/PerSubscriptionSettingsFragment", 107, cutf.class, "CreateComponent");
                    try {
                        Object objBb = bb();
                        eieuVarG.close();
                        eieu eieuVarG2 = eiiy.g("com/google/android/apps/messaging/ui/appsettings/PerSubscriptionSettingsFragment", 112, cutf.class, "CreatePeer");
                        try {
                            ahkn ahknVar = ((ahhw) objBb).a;
                            Optional optional = (Optional) ahknVar.ot.b();
                            Optional optionalEmpty = Optional.empty();
                            ahnh ahnhVar = ahknVar.a;
                            ains ainsVar = (ains) ahnhVar.c.b();
                            cmwd cmwdVar = (cmwd) ahnhVar.Wy.b();
                            ayge aygeVar = (ayge) ahnhVar.VZ.b();
                            cmut cmutVar = (cmut) ahnhVar.CL.b();
                            cmum cmumVar = (cmum) ahnhVar.wF.b();
                            crny crnyVar = (crny) ahnhVar.pf.b();
                            crmx crmxVar = (crmx) ahnhVar.pB.b();
                            crqu crquVar = (crqu) ahnhVar.wH.b();
                            eosc eoscVar = (eosc) ahknVar.y.b();
                            aijh aijhVar = (aijh) ahnhVar.Uk.b();
                            cukm cukmVar = (cukm) ((ahhw) objBb).dL.b();
                            ahhe ahheVar = ((ahhw) objBb).d;
                            eieuVar = eieuVarG2;
                            try {
                                eyik eyikVar = ahheVar.o;
                                cupv cupvVar = new cupv(ahnhVar.wF, ahheVar.f, ahnhVar.wI);
                                cmut cmutVar2 = (cmut) ahnhVar.CL.b();
                                eyik eyikVar2 = ahknVar.dj;
                                egyt egytVar = (egyt) eyikVar2.b();
                                cute cuteVar = new cute(cmutVar2, egytVar, (eosc) ahknVar.y.b());
                                ehac ehacVar = (ehac) ((ahhw) objBb).g.b();
                                egpr egprVar = (egpr) ((ahhw) objBb).f.b();
                                cuur cuurVar = (cuur) ahnhVar.wI.b();
                                eils eilsVar = (eils) ((ahhw) objBb).i.b();
                                ahjr ahjrVar = ((ahhw) objBb).b;
                                eyik eyikVar3 = ahjrVar.ac;
                                dakl daklVar = (dakl) ahnhVar.BK.b();
                                egzh egzhVar = (egzh) ahknVar.aQ.b();
                                Optional optionalEmpty2 = Optional.empty();
                                Optional optional2 = (Optional) ahheVar.F.b();
                                eyik eyikVar4 = ahknVar.dL;
                                eyik eyikVar5 = ahknVar.id;
                                eyik eyikVar6 = ((ahhw) objBb).dM;
                                eyik eyikVar7 = ahheVar.Q;
                                ahng ahngVar = ahknVar.b;
                                ahkn ahknVar2 = ahngVar.a;
                                ahnh ahnhVar2 = ahknVar2.a;
                                Optional optionalOf = Optional.of(new tqd((aurx) ahnhVar2.wc.b(), (axlf) ahnhVar2.Lw.b(), (eosc) ahknVar2.p.b()));
                                eyik eyikVar8 = ahnhVar.qN;
                                eyik eyikVar9 = ahknVar.mx;
                                Optional optionalOf2 = Optional.of((cknb) ahnhVar.IS.b());
                                tpp tppVar = new tpp((aurx) ahnhVar.wc.b(), (dhes) ahknVar.aP.b(), ahnhVar.qN, (egyt) eyikVar2.b(), (cogw) ahknVar.cD.b(), ahknVar.V(), (eosc) ahknVar.p.b(), (eosc) ahknVar.y.b(), ahnhVar.rd, ahngVar.kv);
                                apqc apqcVar = (apqc) ahnhVar.afi.b();
                                eyik eyikVar10 = ahnhVar.qi;
                                efwo efwoVar = (efwo) ahjrVar.b.b();
                                ea eaVar = (ea) ((eyig) ((ahhw) objBb).e).a;
                                if (!(eaVar instanceof cutf)) {
                                    throw new IllegalStateException(a.M(eaVar, cuty.class));
                                }
                                this.aj = new cuty(optional, optionalEmpty, ainsVar, cmwdVar, aygeVar, cmutVar, cmumVar, crnyVar, crmxVar, crquVar, eoscVar, aijhVar, cukmVar, eyikVar, cupvVar, cuteVar, ehacVar, egprVar, cuurVar, eilsVar, eyikVar3, daklVar, egzhVar, optionalEmpty2, optional2, eyikVar4, eyikVar5, eyikVar6, eyikVar7, optionalOf, eyikVar8, eyikVar9, optionalOf2, tppVar, apqcVar, eyikVar10, efwoVar, (cutf) eaVar, (axky) ahnhVar.HN.b(), ahngVar.kw, ((ahhw) objBb).dO);
                                eieuVar.close();
                                this.Z.c(new ehns(this.an, this.al));
                            } catch (Throwable th) {
                                th = th;
                                Throwable th2 = th;
                                try {
                                    eieuVar.close();
                                    throw th2;
                                } catch (Throwable th3) {
                                    th2.addSuppressed(th3);
                                    throw th2;
                                }
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            eieuVar = eieuVarG2;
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
    /* JADX WARN: Removed duplicated region for block: B:62:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x034a  */
    @Override // defpackage.aiif, defpackage.ozm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void gh(Bundle bundle, String str) {
        super.gh(bundle, str);
        cuty cutyVarH = H();
        aiif aiifVar = cutyVarH.ao;
        eg egVarG = aiifVar.G();
        if (egVarG == null || !cutyVarH.O.c(egVarG)) {
            Intent intent = aiifVar.G().getIntent();
            cutyVarH.n = intent != null ? intent.getIntExtra("sub_id", -1) : -1;
            eksl ekslVar = (eksl) cuty.d.h();
            ekslVar.X(cqnc.w, Integer.valueOf(cutyVarH.n));
            ((eksl) ekslVar.h("com/google/android/apps/messaging/ui/appsettings/PerSubscriptionSettingsFragmentPeer", "onCreatePreferences", 428, "PerSubscriptionSettingsFragmentPeer.java")).q("PerSubscriptionSettingsFrag onCreatePreferences");
            cutyVarH.o = cutyVarH.J.a(cutyVarH.n);
            cutyVarH.q = cutyVarH.aq.a(cutyVarH.n);
            aiifVar.b.f(cutyVarH.q.a());
            aiifVar.f(R.xml.preferences_per_subscription);
            cutyVarH.x = aiifVar.Y(R.string.delivery_reports_pref_key);
            cutyVarH.y = aiifVar.Y(R.string.auto_retrieve_mms_pref_key);
            cutyVarH.z = aiifVar.Y(R.string.auto_retrieve_mms_when_roaming_pref_key);
            cutyVarH.A = aiifVar.Y(R.string.sms_encoding_pref_key);
            cutyVarH.B = aiifVar.Y(R.string.wap_push_si_pref_key);
            cutyVarH.l = aiifVar.Y(R.string.group_mms_pref_key);
            cutyVarH.D = aiifVar.Y(R.string.ios_reaction_classification_pref_key);
            if (cutyVarH.o.p() && ((cdzw) cutyVarH.ad.b()).a()) {
                cutyVarH.i(cutyVarH.y);
            }
            if (cutyVarH.o.p() && cutyVarH.o.j() && ((cdzw) cutyVarH.ad.b()).a()) {
                cutyVarH.i(cutyVarH.z);
            }
            if (cutyVarH.o.b.getBoolean("smsEncodingChangeable", true) || cutyVarH.o.u() || cutyVarH.q.p(cutyVarH.A)) {
                cutyVarH.i(cutyVarH.A);
            }
            if (cutyVarH.o.t()) {
                cutyVarH.i(cutyVarH.x);
            }
            if (cutyVarH.o.b.getBoolean("allowEnablingWapPushSI", false) || cutyVarH.o.k() || cutyVarH.q.p(cutyVarH.B)) {
                cutyVarH.i(cutyVarH.B);
            }
            if (cutyVarH.o.m() && ((cdzw) cutyVarH.ad.b()).b()) {
                cutyVarH.i(cutyVarH.l);
            }
            cutyVarH.ae.isPresent();
            cutyVarH.i(cutyVarH.D);
            cutyVarH.r = cutyVarH.L.G();
            ehac ehacVar = cutyVarH.S;
            final cuuq cuuqVarB = cutyVarH.b();
            ehacVar.a(new egys(cuuqVarB.a, new eopk() { // from class: cuui
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.eopk
                public final eopy a(eopt eoptVar) {
                    return new eopy(cuuqVarB.b.h());
                }
            }, cuuqVarB.c), cutyVarH.new e());
            PhoneNumberPreference phoneNumberPreference = (PhoneNumberPreference) aiifVar.a(aiifVar.Y(R.string.sms_message_center_pref_key_pre_r));
            phoneNumberPreference.getClass();
            cutyVarH.h = phoneNumberPreference;
            PhoneNumberPreference phoneNumberPreference2 = (PhoneNumberPreference) aiifVar.a(aiifVar.Y(R.string.sms_message_center_pref_key_r_plus));
            phoneNumberPreference2.getClass();
            cutyVarH.i = phoneNumberPreference2;
            if (craf.d) {
                aiifVar.e().af(cutyVarH.h);
                PhoneNumberPreference phoneNumberPreference3 = cutyVarH.i;
                phoneNumberPreference3.f = false;
                cutyVarH.k(phoneNumberPreference3, R.string.unavailable_smsc_number_pref_display_value);
                if (cutyVarH.F.c(cutyVarH.n)) {
                    cutyVarH.l(cutyVarH.i);
                } else {
                    cutyVarH.i.G(false);
                }
            } else if (cutyVarH.F.c(cutyVarH.n)) {
                aiifVar.e().af(cutyVarH.i);
                PhoneNumberPreference phoneNumberPreference4 = cutyVarH.h;
                phoneNumberPreference4.f = false;
                cutyVarH.k(phoneNumberPreference4, R.string.empty_custom_smsc_number_pref_display_value);
                cutyVarH.l(cutyVarH.h);
            } else {
                aiifVar.e().af(cutyVarH.h);
                aiifVar.e().af(cutyVarH.i);
            }
            final cute cuteVar = cutyVarH.R;
            final int i = cutyVarH.n;
            ehacVar.a(new egys(cuteVar.b, new eopk() { // from class: cutc
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.eopk
                public final eopy a(eopt eoptVar) {
                    final cute cuteVar2 = cuteVar;
                    final int i2 = i;
                    return new eopy(eijx.g(new Callable() { // from class: cutd
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            return ejwk.b(cuteVar2.a.a(i2));
                        }
                    }, cuteVar2.c));
                }
            }, a.g(i, "PER_SUBSCRIPTION_SETTINGS_DATA_SERVICE")), cutyVarH.new f());
            cutyVarH.C = aiifVar.Y(R.string.mms_disabled_pref_key);
            Preference preferenceA = aiifVar.a(cutyVarH.C);
            preferenceA.getClass();
            cutyVarH.k = preferenceA;
            cutyVarH.k.G(false);
            if (cutyVarH.o.p()) {
                fcsu fcsuVar = cutyVarH.ad;
                if (((cdzw) fcsuVar.b()).a() && ((cdzw) fcsuVar.b()).b()) {
                    aiifVar.e().af(cutyVarH.k);
                } else {
                    fcsu fcsuVar2 = cutyVarH.ad;
                    if (!((cdzw) fcsuVar2.b()).a() && !((cdzw) fcsuVar2.b()).b()) {
                        cutyVarH.k.J(R.string.mms_disabled_by_company_pref_summary);
                    } else if (!cutyVarH.o.p() && (((Boolean) axzp.b.e()).booleanValue() || ((Boolean) axzp.a.e()).booleanValue())) {
                        cutyVarH.k.J(R.string.mms_disabled_by_carrier_pref_summary);
                    } else if (!cutyVarH.o.p()) {
                        cutyVarH.k.J(R.string.outgoing_mms_disabled_by_carrier_pref_summary);
                    } else if (!((cdzw) fcsuVar2.b()).b()) {
                        cutyVarH.k.J(R.string.outgoing_mms_disabled_by_company_pref_summary);
                    } else if (!((cdzw) fcsuVar2.b()).a()) {
                        cutyVarH.k.J(R.string.incoming_mms_disabled_by_company_pref_summary);
                    }
                }
            }
            Preference preferenceA2 = aiifVar.a(aiifVar.Y(R.string.wireless_alerts_key));
            preferenceA2.getClass();
            Context contextZ = aiifVar.z();
            contextZ.getClass();
            if (cutyVarH.o.b.getBoolean("config_cellBroadcastAppLinks", true)) {
                try {
                    Context contextZ2 = aiifVar.z();
                    contextZ2.getClass();
                    if (aiifVar.G().getPackageManager().getApplicationEnabledSetting(asqu.a(contextZ2)) != 2) {
                        preferenceA2.o = new cutw(cutyVarH, contextZ);
                    }
                } catch (IllegalArgumentException unused) {
                }
            } else {
                cutyVarH.ao.e().af(preferenceA2);
            }
            final int i2 = cutyVarH.n;
            final aiif aiifVar2 = cutyVarH.ao;
            PreferenceScreen preferenceScreen = (PreferenceScreen) aiifVar2.a(aiifVar2.Y(R.string.fi_pref_key));
            preferenceScreen.getClass();
            cutyVarH.f = preferenceScreen;
            cutyVarH.f.N(false);
            ehac ehacVar2 = cutyVarH.S;
            final tpp tppVar = cutyVarH.af;
            ehacVar2.a(new egys(tppVar.e, new eopk() { // from class: tpm
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.eopk
                public final eopy a(eopt eoptVar) {
                    final tpp tppVar2 = tppVar;
                    aurx aurxVar = tppVar2.b;
                    eiju eijuVarB = eijx.b(aurxVar.q(), aurxVar.k().h(new ejvr() { // from class: tpj
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.ejvr
                        public final Object apply(Object obj) {
                            aumq aumqVar = (aumq) obj;
                            if ((aumqVar.b & 32) == 0) {
                                return false;
                            }
                            Instant instantMinus = tppVar2.f.f().minus(Duration.ofHours(((Integer) tpp.a.e()).intValue()));
                            evvp evvpVar = aumqVar.i;
                            if (evvpVar == null) {
                                evvpVar = evvp.a;
                            }
                            return Boolean.valueOf(evwz.d(evvpVar).isAfter(instantMinus));
                        }
                    }, tppVar2.i));
                    final int i3 = i2;
                    ejvr ejvrVar = new ejvr() { // from class: tpn
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.ejvr
                        public final Object apply(Object obj) {
                            List list = (List) obj;
                            tpp tppVar3 = tppVar2;
                            return Boolean.valueOf((((aqeb) tppVar3.j.b()).a() ? ((Boolean) ((cmlb) tppVar3.k.b()).i(i3).map(new Function() { // from class: tpl
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                /* renamed from: andThen */
                                public final /* synthetic */ Function mo536andThen(Function function) {
                                    return Function$CC.$default$andThen(this, function);
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                public final Object apply(Object obj2) {
                                    return Boolean.valueOf(((cmmh) obj2).o);
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                public final /* synthetic */ Function compose(Function function) {
                                    return Function$CC.$default$compose(this, function);
                                }
                            }).orElse(false)).booleanValue() : tppVar3.c.t()) || (Build.VERSION.SDK_INT >= 28 ? tppVar3.g.getSimCarrierId() == 1989 : tppVar3.g.checkCarrierPrivilegesForPackage("com.google.android.apps.tycho") == 1) || Collection.EL.stream(list).anyMatch(new Predicate() { // from class: tpk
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
                                    cczi ccziVar = tpp.a;
                                    return ((Boolean) obj2).booleanValue();
                                }
                            }));
                        }
                    };
                    eosc eoscVar = tppVar2.h;
                    return new eopy(eijuVarB.h(ejvrVar, eoscVar).e(evtj.class, new ejvr() { // from class: tpo
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.ejvr
                        public final Object apply(Object obj) {
                            ((cden) tppVar2.d.b()).b((evtj) obj);
                            return false;
                        }
                    }, eoscVar));
                }
            }, "should_show_fi_settings"), cutyVarH.new b());
            Preference preferenceA3 = aiifVar2.a(aiifVar2.Y(R.string.cmc_consent_key));
            preferenceA3.getClass();
            if (((Boolean) ((cczi) cuyu.a.get()).e()).booleanValue()) {
                cutyVarH.H.isPresent();
                aiifVar2.e().af(preferenceA3);
            } else {
                fcsu fcsuVar3 = cutyVarH.U;
                if (((Optional) fcsuVar3.b()).isPresent() && ((abvi) ((Optional) fcsuVar3.b()).get()).a()) {
                    cutyVarH.H.isPresent();
                }
                aiifVar2.e().af(preferenceA3);
            }
            cutyVarH.g();
            cutyVarH.f();
            Optional optionalOfNullable = Optional.ofNullable(aiifVar2.a(aiifVar2.Y(R.string.checkbox_settings_pref_key)));
            fcsu fcsuVar4 = cutyVarH.an;
            int i3 = srb.a;
            if (!((Boolean) ((cczi) sre.a.get()).e()).booleanValue()) {
                final fdap fdapVar = new fdap() { // from class: src
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj) {
                        Preference preference = (Preference) obj;
                        preference.getClass();
                        aiifVar2.e().af(preference);
                        return fctx.a;
                    }
                };
                optionalOfNullable.ifPresent(new Consumer() { // from class: srd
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
            } else if (((Optional) fcsuVar4.b()).isPresent()) {
                ((sre) ((Optional) fcsuVar4.b()).get()).a(aiifVar2, optionalOfNullable);
            }
        }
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
        this.an.k();
        try {
            super.h(bundle);
            cuty cutyVarH = H();
            cutyVarH.v = cutyVarH.new c();
            cutyVarH.w = cutyVarH.new a();
            cutyVarH.ak = cutyVarH.new g();
            cutyVarH.al = cutyVarH.new d();
            egpr egprVar = cutyVarH.V;
            egprVar.j(cutyVarH.v);
            egprVar.j(cutyVarH.w);
            egprVar.j(cutyVarH.ak);
            egprVar.j(cutyVarH.al);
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
            if (this.Q == null) {
                this.ao.c();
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
    @Override // defpackage.ecdm, defpackage.ea
    public final void j() {
        eifp eifpVarA = this.an.a();
        try {
            super.j();
            this.ap = true;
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
    @Override // defpackage.einn
    public final eine p(einb einbVar) {
        return this.ao.a(einbVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.einn
    public final void q(Class cls, eind eindVar) {
        this.ao.b(cls, eindVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cvbz, defpackage.ea
    public final Context z() {
        if (super.z() == null) {
            return null;
        }
        return bd();
    }
}
