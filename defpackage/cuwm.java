package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.LayoutInflater;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.preference.Preference;
import androidx.preference.PreferenceScreen;
import androidx.preference.TwoStatePreference;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.ui.appsettings.RcsMultiSimStatusCheckboxView;
import com.google.android.apps.messaging.ui.appsettings.RcsSimStatusPreference;
import com.google.android.apps.messaging.ui.appsettings.RcsSimStatusView;
import j$.time.Instant;
import j$.util.Collection;
import j$.util.Optional;
import j$.util.function.Function$CC;
import j$.util.function.Predicate$CC;
import j$.util.stream.Collector;
import j$.util.stream.Stream;
import java.util.Iterator;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class cuwm implements ehay {
    final /* synthetic */ cuwp a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cuwm(cuwp cuwpVar) {
        this.a = cuwpVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ehay
    public final void a(Throwable th) {
        cuwr cuwrVar = this.a.Z;
        cuwrVar.getClass();
        TwoStatePreference twoStatePreference = ((cuol) cuwrVar).a;
        twoStatePreference.G(true);
        twoStatePreference.N(true);
        twoStatePreference.k(false);
        ((ekrd) ((ekrd) ((ekrd) cuwp.a.j()).g(th)).h("com/google/android/apps/messaging/ui/appsettings/RcsSettingsFragmentV2Peer$1", "onLoadError", (char) 401, "RcsSettingsFragmentV2Peer.java")).q("rcsSettingsLoaded: Error loading RCS Settings UI data");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v28, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0431  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x06d8  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x06ed  */
    @Override // defpackage.ehay
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* synthetic */ void b(Object obj) {
        ekrg ekrgVar;
        boolean z;
        cuwr cuwrVar;
        RcsSimStatusView rcsSimStatusView;
        boolean z2;
        boolean z3;
        String str;
        SpannableStringBuilder spannableStringBuilder;
        RcsMultiSimStatusCheckboxView rcsMultiSimStatusCheckboxViewA;
        ckck ckckVar = (ckck) obj;
        ekrg ekrgVar2 = cuwp.a;
        String str2 = "com/google/android/apps/messaging/ui/appsettings/RcsSettingsFragmentV2Peer$1";
        ((ekrd) ((ekrd) ekrgVar2.h()).h("com/google/android/apps/messaging/ui/appsettings/RcsSettingsFragmentV2Peer$1", "onLoaded", 244, "RcsSettingsFragmentV2Peer.java")).q("rcsSettingsLoaded: loading RCS Settings UI data");
        final cuwp cuwpVar = this.a;
        if (!((crnp) cuwpVar.W.b()).d()) {
            ((ekrd) ((ekrd) ekrgVar2.h()).h("com/google/android/apps/messaging/ui/appsettings/RcsSettingsFragmentV2Peer$1", "onLoaded", 247, "RcsSettingsFragmentV2Peer.java")).q("rcsSettingsLoaded: not default SMS app");
            cuwpVar.s.e().G(false);
            return;
        }
        cuwr cuwrVar2 = cuwpVar.Z;
        cuwrVar2.getClass();
        ((cuol) cuwrVar2).a.G(true);
        if (dfpi.z()) {
            cuwpVar.j = ckckVar.c;
            cuwpVar.n = ckckVar.d;
            if (((arwz) cuwpVar.X.b()).a()) {
                cuwpVar.o = Collection.EL.stream(ckckVar.b).anyMatch(new Predicate() { // from class: cuwh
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
                        return ((ckcg) obj2).s;
                    }
                });
            }
            List list = ckckVar.b;
            cuwpVar.p = Collection.EL.stream(list).anyMatch(new Predicate() { // from class: cuwi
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
                    return ((ckcg) obj2).m;
                }
            });
            cuwpVar.q = Collection.EL.stream(list).allMatch(new Predicate() { // from class: cuwi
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
                    return ((ckcg) obj2).m;
                }
            });
            ((ekrd) ((ekrd) ekrgVar2.e()).h("com/google/android/apps/messaging/ui/appsettings/RcsSettingsFragmentV2Peer$1", "onLoaded", 270, "RcsSettingsFragmentV2Peer.java")).J("rcsSettingsLoaded, hasRcsDefaultOnConsent: %s, showGoogleTosFlag: %s, legalFyiFlowEnabledForAnySim: %s, legalFyiFlowEnabledForAllSims: %s", Boolean.valueOf(cuwpVar.j), Boolean.valueOf(cuwpVar.n), Boolean.valueOf(cuwpVar.p), Boolean.valueOf(cuwpVar.q));
        }
        if (((dflk) cuwpVar.Y.b()).a()) {
            cuwpVar.r = Collection.EL.stream(ckckVar.b).anyMatch(new Predicate() { // from class: cuwj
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
                    return ((ckcg) obj2).v == 5;
                }
            });
        }
        fcsu fcsuVar = cuwpVar.T;
        if (((apwv) fcsuVar.b()).a() || ((arwz) cuwpVar.X.b()).a()) {
            Stream map = Collection.EL.stream(ckckVar.b).map(new Function() { // from class: cuwk
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj2) {
                    return ((ckcg) obj2).b;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            int i = ekgb.d;
            Collector collector = ekcv.a;
            cuwpVar.l = (ekgb) map.collect(collector);
            cuwpVar.m = true;
            if (cuwpVar.j()) {
                cuwr cuwrVar3 = cuwpVar.Z;
                cuwrVar3.getClass();
                cuvm cuvmVar = cuwpVar.s;
                final String strY = cuvmVar.Y(R.string.rcs_not_available_more_about_rcs_chats);
                if (cuwpVar.l.isEmpty()) {
                    ((ekrd) ((ekrd) ekrgVar2.h()).h("com/google/android/apps/messaging/ui/appsettings/RcsSettingsFragmentV2Peer", "showRcsUnavailablePreference", 1130, "RcsSettingsFragmentV2Peer.java")).q("showRcsUnavailablePreference: device has no available SIMs, removing all preferences");
                    cuvmVar.e().ab();
                    PreferenceScreen preferenceScreenE = cuvmVar.e();
                    Preference preference = ((cuol) cuwrVar3).f;
                    preferenceScreenE.ae(preference);
                    preference.L(R.string.rcs_not_available_learn_more_title_v2);
                    preference.n(dajs.g(cuvmVar.z(), cuwpVar.a(enwr.DISABLED_SIM_ABSENT, strY, false), strY));
                    ekrgVar = ekrgVar2;
                    cuwrVar = cuwrVar2;
                } else {
                    ekrgVar = ekrgVar2;
                    final boolean z4 = cuwpVar.l.size() > 1;
                    cuwrVar = cuwrVar2;
                    ekgb ekgbVar = (ekgb) Collection.EL.stream(cuwpVar.l).map(new Function() { // from class: cuvz
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo536andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        public final Object apply(Object obj2) {
                            cuwp cuwpVar2 = cuwpVar;
                            return cuwpVar2.a(((chza) ((cqbm) cuwpVar2.w.b()).a()).e(dggo.a((dggn) obj2).a), strY, z4);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    }).collect(collector);
                    if (Collection.EL.stream(ekgbVar).distinct().count() == 1) {
                        ((ekrd) ((ekrd) ekrgVar.h()).h("com/google/android/apps/messaging/ui/appsettings/RcsSettingsFragmentV2Peer", "showRcsUnavailablePreference", 1166, "RcsSettingsFragmentV2Peer.java")).q("showRcsUnavailablePreference: one distinct RCS unavailable string, removing all preferences");
                        cuvmVar.e().ab();
                        PreferenceScreen preferenceScreenE2 = cuvmVar.e();
                        Preference preference2 = ((cuol) cuwrVar3).f;
                        preferenceScreenE2.ae(preference2);
                        preference2.L(R.string.rcs_not_available_learn_more_title_v2);
                        preference2.n(dajs.g(cuvmVar.z(), (String) ekgbVar.get(0), strY));
                    } else {
                        ((ekrd) ((ekrd) ekrgVar.h()).h("com/google/android/apps/messaging/ui/appsettings/RcsSettingsFragmentV2Peer", "showRcsUnavailablePreference", 1183, "RcsSettingsFragmentV2Peer.java")).q("showRcsUnavailablePreference: multiple RCS unavailable strings, displaying unavailable text in RCS sim statuses");
                        cuvmVar.e().ab();
                        PreferenceScreen preferenceScreenE3 = cuvmVar.e();
                        cuol cuolVar = (cuol) cuwrVar3;
                        TwoStatePreference twoStatePreference = cuolVar.a;
                        preferenceScreenE3.ae(twoStatePreference);
                        PreferenceScreen preferenceScreenE4 = cuvmVar.e();
                        RcsSimStatusPreference rcsSimStatusPreference = cuolVar.h;
                        preferenceScreenE4.ae(rcsSimStatusPreference);
                        PreferenceScreen preferenceScreenE5 = cuvmVar.e();
                        Preference preference3 = cuolVar.f;
                        preferenceScreenE5.ae(preference3);
                        preference3.M(dajs.g(cuvmVar.z(), cuvmVar.Y(R.string.rcs_status_about_rcs_chats), cuvmVar.Y(R.string.rcs_status_about_rcs_chats)));
                        preference3.o = new ozb() { // from class: cuwa
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.ozb
                            public final boolean a(Preference preference4) {
                                cuwp cuwpVar2 = cuwpVar;
                                achu achuVar = (achu) cuwpVar2.v.b();
                                eg egVarG = cuwpVar2.s.G();
                                egVarG.getClass();
                                achuVar.g(egVarG);
                                return true;
                            }
                        };
                        twoStatePreference.G(false);
                        rcsSimStatusPreference.G(false);
                    }
                }
                if (cuvmVar.a(cuwpVar.d) == null) {
                    ((ekrd) ((ekrd) ekrgVar.h()).h("com/google/android/apps/messaging/ui/appsettings/RcsSettingsFragmentV2Peer$1", "onLoaded", 301, "RcsSettingsFragmentV2Peer.java")).q("rcsSettingsLoaded: RCS is unavailable and all preferences have been removed, not setting up RCS sim statuses");
                    return;
                } else {
                    cuwrVar2 = cuwrVar;
                    z = true;
                }
            } else {
                ekrgVar = ekrgVar2;
                if (cuwpVar.s.e().k() <= 2) {
                    ((ekrd) ((ekrd) ekrgVar.h()).h("com/google/android/apps/messaging/ui/appsettings/RcsSettingsFragmentV2Peer$1", "onLoaded", 308, "RcsSettingsFragmentV2Peer.java")).q("rcsSettingsLoaded: RCS is available again, recreating preference screen");
                    cuwpVar.d();
                    cuwrVar2 = cuwpVar.Z;
                    cuwrVar2.getClass();
                    ((cuol) cuwrVar2).a.G(true);
                } else {
                    cuwrVar2 = cuwrVar2;
                }
                z = false;
            }
        } else {
            ekrgVar = ekrgVar2;
            z = false;
        }
        final List list2 = ckckVar.b;
        if (((apwv) fcsuVar.b()).a() || ((arwz) cuwpVar.X.b()).a() || dfpi.z()) {
            ((cuol) cuwrVar2).a.n = new eilq((eils) cuwpVar.L.b(), "RcsSettingsFragmentV2Peer:rcsEnabledPreference", new oza() { // from class: cuwl
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.oza
                public final boolean a(Preference preference4, Object obj2) {
                    return this.a.a.m(obj2, list2);
                }
            });
        }
        cuwpVar.k = ckckVar.a.equals(ckbz.TOGGLE_STATE_ENABLED);
        cuwpVar.h();
        RcsSimStatusPreference rcsSimStatusPreference2 = ((cuol) cuwrVar2).h;
        LinearLayout linearLayout = rcsSimStatusPreference2.a;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
        }
        boolean z5 = (((apwv) fcsuVar.b()).a() || ((arwz) cuwpVar.X.b()).a()) && list2.size() > 1;
        ((ekrd) ((ekrd) ekrgVar.h()).h("com/google/android/apps/messaging/ui/appsettings/RcsSettingsFragmentV2Peer$1", "onLoaded", 343, "RcsSettingsFragmentV2Peer.java")).H("rcsSettingsLoaded: Multi-sim enabled and user has multiple sims: %s, enableMultiSimRcs: %s", z5, ((apwv) fcsuVar.b()).a());
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            final ckcg ckcgVar = (ckcg) it.next();
            Context contextZ = cuwpVar.s.z();
            boolean z6 = ((eotp.a("cslib.enable_consent_free_provisioning", "cslib") && ckcgVar.v == 5) || !ckcgVar.m || cuwpVar.j) ? false : true;
            if (z5) {
                rcsSimStatusView = (RcsSimStatusView) LayoutInflater.from(contextZ).inflate(R.layout.rcs_multi_sim_status_v2, (ViewGroup) null);
                cuxa cuxaVarH = rcsSimStatusView.H();
                int i2 = (z6 || !ckcgVar.a) ? 0 : 1;
                RcsMultiSimStatusCheckboxView rcsMultiSimStatusCheckboxView = cuxaVarH.d;
                if (rcsMultiSimStatusCheckboxView != null) {
                    rcsMultiSimStatusCheckboxView.f(i2);
                }
                cuxa cuxaVarH2 = rcsSimStatusView.H();
                int i3 = ckcgVar.c;
                cuxaVarH2.i = i3;
                RcsMultiSimStatusCheckboxView rcsMultiSimStatusCheckboxView2 = cuxaVarH2.d;
                if (rcsMultiSimStatusCheckboxView2 != null) {
                    rcsMultiSimStatusCheckboxView2.setContentDescription(cuxaVarH2.b.getString(R.string.rcs_status_multi_sim_checkbox_content_description, Integer.valueOf(i3)));
                }
                rcsSimStatusView.H().j = z;
                if (dfln.a()) {
                    rcsSimStatusView.H().c = ckcgVar.b;
                    rcsSimStatusView.H().p = ckcgVar.r;
                }
                z2 = true;
            } else {
                rcsSimStatusView = (RcsSimStatusView) LayoutInflater.from(contextZ).inflate(R.layout.rcs_sim_status_v2, (ViewGroup) null);
                if (dfln.a()) {
                    rcsSimStatusView.H().c = ckcgVar.b;
                    rcsSimStatusView.H().p = ckcgVar.r;
                }
                z2 = false;
            }
            cuxa cuxaVarH3 = rcsSimStatusView.H();
            TextView textView = cuxaVarH3.e;
            if (textView != null) {
                String string = ckcgVar.d;
                if (!dhim.d(string)) {
                    String str3 = ckcgVar.e;
                    if (!dhim.d(str3)) {
                        string = a.q(str3, string, " ");
                    } else if (dhim.d(string)) {
                        string = ckcgVar.e;
                        if (dhim.d(string)) {
                            z3 = z2;
                            string = cuxaVarH3.b.getString(R.string.rcs_status_sim_slot, Integer.valueOf(ckcgVar.c));
                        }
                        textView.setText(new SpannableString(string));
                    }
                    z3 = z2;
                    textView.setText(new SpannableString(string));
                }
            } else {
                z3 = z2;
            }
            final cuxa cuxaVarH4 = rcsSimStatusView.H();
            final dggn dggnVar = ckcgVar.b;
            boolean z7 = ckcgVar.k;
            int i4 = ckcgVar.h;
            evvp evvpVar = ckcgVar.i;
            Iterator it2 = it;
            Optional optional = ckcgVar.j;
            boolean z8 = z5;
            boolean z9 = z6;
            boolean z10 = z;
            cuxaVarH4.g = ((crqv) cuxaVarH4.r.b()).f("manual_msisdn_entered_phone_number_for_sim_".concat(dggo.a(dggnVar).a), "");
            cuxaVarH4.h = optional;
            cuxaVarH4.f.setOnClickListener(new View.OnClickListener() { // from class: cuwt
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    cuxa cuxaVar = cuxaVarH4;
                    ((aijh) cuxaVar.s.b()).K((Activity) cuxaVar.t.b(), dggo.a(dggnVar).a, 4);
                }
            });
            if (!z7) {
                ((ekrd) ((ekrd) cuxa.a.e()).h("com/google/android/apps/messaging/ui/appsettings/RcsSimStatusViewPeer", "setupRetryButton", 875, "RcsSimStatusViewPeer.java")).t("setupRetryButton: allowManualPhoneNumberInput is disabled for simId: %s", dhiz.SIM_ID.c(dggo.a(dggnVar).a));
                cuxaVarH4.w = 4;
            } else if (i4 >= ((Integer) cuwp.c.e()).intValue()) {
                ((ekrd) ((ekrd) cuxa.a.e()).h("com/google/android/apps/messaging/ui/appsettings/RcsSimStatusViewPeer", "setupRetryButton", 884, "RcsSimStatusViewPeer.java")).t("setupRetryButton: reached daily max retries for simId: %s", dhiz.SIM_ID.c(dggo.a(dggnVar).a));
                cuxaVarH4.w = 2;
            } else if (((cogw) cuxaVarH4.q.b()).f().minusMillis(evxc.a(evvpVar)).isBefore(Instant.ofEpochMilli(((Long) cuwp.b.e()).longValue()))) {
                ((ekrd) ((ekrd) cuxa.a.e()).h("com/google/android/apps/messaging/ui/appsettings/RcsSimStatusViewPeer", "setupRetryButton", 897, "RcsSimStatusViewPeer.java")).t("setupRetryButton: provisioning in progress for simId: %s", dhiz.SIM_ID.c(dggo.a(dggnVar).a));
                cuxaVarH4.w = 3;
            } else {
                cuxaVarH4.w = 1;
            }
            final cuxa cuxaVarH5 = rcsSimStatusView.H();
            enwr enwrVar = ckcgVar.f;
            if (enwrVar.equals(enwr.AVAILABLE)) {
                boolean zBooleanValue = dfpi.z() ? ckcgVar.n : ((Boolean) dfaq.E().y().a()).booleanValue();
                if (ckcgVar.u == 3) {
                    final String str4 = ckcgVar.o;
                    if (str4.isEmpty()) {
                        str = str2;
                        final String str5 = ckcgVar.l;
                        Context context = cuxaVarH5.b;
                        String string2 = context.getString(R.string.carrier_tos_pref_with_link_hilighted_text);
                        spannableStringBuilder = dajs.e(context, context.getString(R.string.carrier_tos_pref_with_link_text, string2), string2, new View.OnClickListener() { // from class: cuwv
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                cuxa cuxaVar = cuxaVarH5;
                                ((aijh) cuxaVar.s.b()).t(cuxaVar.b, str5);
                            }
                        });
                    } else {
                        final String str6 = ckcgVar.l;
                        Context context2 = cuxaVarH5.b;
                        String string3 = context2.getString(R.string.carrier_tos_pref_with_link_hilighted_terms_text);
                        String string4 = context2.getString(R.string.carrier_tos_pref_with_link_hilighted_privacy_policy_text);
                        str = str2;
                        spannableStringBuilder = dajs.e(context2, context2.getString(R.string.carrier_tos_pref_with_link_text_v2, string3, string4), string3, new View.OnClickListener() { // from class: cuwx
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                cuxa cuxaVar = cuxaVarH5;
                                ((aijh) cuxaVar.s.b()).t(cuxaVar.b, str6);
                            }
                        });
                        cpef.d(context2, spannableStringBuilder, string4, false, new View.OnClickListener() { // from class: cuwy
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                cuxa cuxaVar = cuxaVarH5;
                                ((aijh) cuxaVar.s.b()).t(cuxaVar.b, str4);
                            }
                        });
                    }
                } else {
                    str = str2;
                    spannableStringBuilder = zBooleanValue ? new SpannableStringBuilder(cuxaVarH5.b.getString(R.string.carrier_tos_pref_title_v4)) : null;
                }
                if (spannableStringBuilder != null) {
                    ImageView imageView = cuxaVarH5.l;
                    imageView.setVisibility(0);
                    View view = (View) imageView.getParent();
                    Rect rect = new Rect();
                    imageView.getHitRect(rect);
                    Context context3 = cuxaVarH5.b;
                    int dimensionPixelSize = context3.getResources().getDimensionPixelSize(R.dimen.min_touch_target_size) / 2;
                    rect.top -= dimensionPixelSize;
                    rect.left -= dimensionPixelSize;
                    rect.bottom += dimensionPixelSize;
                    rect.right += dimensionPixelSize;
                    view.setTouchDelegate(new TouchDelegate(rect, imageView));
                    imageView.setContentDescription(cuxaVarH5.d == null ? context3.getString(R.string.rcs_status_single_sim_tooltip_content_description) : context3.getString(R.string.rcs_status_multi_sim_tooltip_content_description, Integer.valueOf(ckcgVar.c)));
                    imageView.setOnClickListener(new View.OnClickListener() { // from class: cuww
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            cuxa cuxaVar = cuxaVarH5;
                            if (cuxaVar.k.d()) {
                                cuxaVar.k.a();
                            } else {
                                cuxaVar.k.c();
                            }
                        }
                    });
                    FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context3).inflate(R.layout.rcs_tos_tooltip, (ViewGroup) null);
                    cuxaVarH5.m = (TextView) frameLayout.findViewById(R.id.tooltip_content);
                    cuxaVarH5.m.setText(spannableStringBuilder);
                    eebt.b(cuxaVarH5.m);
                    ley.p(cuxaVarH5.m, new cuwz(cuxaVarH5, new lhd(1048576, context3.getString(R.string.rcs_status_tooltip_accessibility_description))));
                    cuxaVarH5.k = new dajw(frameLayout, 2, imageView, 2);
                    cuxaVarH5.k.b(cuiu.b(context3));
                    cuxaVarH5.k.a.d = true;
                }
                rcsSimStatusView.H().n = ckcgVar.p;
                rcsSimStatusView.H().o = ckcgVar.q;
                if (z3) {
                    rcsSimStatusView.H().e(ckcgVar.g, new dgid(enwrVar), ckcgVar.t);
                } else {
                    cuxa cuxaVarH6 = rcsSimStatusView.H();
                    int i5 = ckcgVar.g;
                    if (z9) {
                        enwrVar = enwr.DISABLED_FROM_PREFERENCES;
                    }
                    cuxaVarH6.e(i5, new dgid(enwrVar), ckcgVar.t);
                }
                rcsSimStatusPreference2.l(rcsSimStatusView, dggnVar);
                if (!z8 && (rcsMultiSimStatusCheckboxViewA = rcsSimStatusView.H().a()) != null) {
                    rcsMultiSimStatusCheckboxViewA.H().b = ckcgVar.e;
                    rcsMultiSimStatusCheckboxViewA.e = new CompoundButton.OnCheckedChangeListener() { // from class: cuvp
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // android.widget.CompoundButton.OnCheckedChangeListener
                        public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                            cuwp cuwpVar2 = cuwpVar;
                            eieh eiehVarC = ((eigp) cuwpVar2.G.b()).c("RcsSettingsFragmentV2Peer:setMultiSimCheckboxListener", "com/google/android/apps/messaging/ui/appsettings/RcsSettingsFragmentV2Peer", "setMultiSimCheckboxListener", 1046);
                            ckcg ckcgVar2 = ckcgVar;
                            try {
                                ckcc ckccVar = z11 ? ckcc.PER_SIM_TOGGLE_STATE_ENABLED : ckcc.PER_SIM_TOGGLE_STATE_DISABLED;
                                dggn dggnVar2 = dggnVar;
                                if (z11) {
                                    ((cvdg) cuwpVar2.K.b()).a(dggnVar2);
                                    if (((apwv) cuwpVar2.T.b()).a() || ((arwz) cuwpVar2.X.b()).a()) {
                                        ((egpr) cuwpVar2.I.b()).g(egpq.b(((cjyi) cuwpVar2.V.b()).e(dggnVar2)), cuwpVar2.ae);
                                    }
                                    if (dfpi.z() ? ckcgVar2.m : cuwpVar2.P.b()) {
                                        ((ekrd) ((ekrd) cuwp.a.e()).h("com/google/android/apps/messaging/ui/appsettings/RcsSettingsFragmentV2Peer", "setMultiSimCheckboxListener", 1073, "RcsSettingsFragmentV2Peer.java")).q("multiSimCheckboxEnabled: showing LegalFYI Banner");
                                        cuwpVar2.b();
                                        cuwpVar2.e();
                                    }
                                } else {
                                    ((cvdg) cuwpVar2.K.b()).c(3, dggnVar2);
                                }
                                Bundle bundle = new Bundle();
                                bundle.putString("rcs_per_sim_provisioning_id", dggo.a(dggnVar2).a);
                                bundle.putBoolean("rcs_per_sim_toggle_state", z11);
                                ((egpr) cuwpVar2.I.b()).h(egpq.b(((cjzq) cuwpVar2.S.b()).f(dggnVar2, ckccVar)), new egpo(bundle), cuwpVar2.ac);
                                eiehVarC.close();
                            } catch (Throwable th) {
                                try {
                                    eiehVarC.close();
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                }
                                throw th;
                            }
                        }
                    };
                }
                it = it2;
                z5 = z8;
                z = z10;
                str2 = str;
            } else {
                str = str2;
            }
            rcsSimStatusView.H().n = ckcgVar.p;
            rcsSimStatusView.H().o = ckcgVar.q;
            if (z3) {
            }
            rcsSimStatusPreference2.l(rcsSimStatusView, dggnVar);
            if (!z8) {
            }
            it = it2;
            z5 = z8;
            z = z10;
            str2 = str;
        }
        String str7 = str2;
        boolean zB = dfpi.z() ? cuwpVar.n : dfar.b();
        boolean zB2 = dfpi.z() ? cuwpVar.p : cuwpVar.P.b();
        cpdt cpdtVar = cuwpVar.Q;
        if (cpdtVar.b() && zB && zB2) {
            cuwpVar.e();
        }
        if (!cuwpVar.k || !cuwpVar.l()) {
            ((ekrd) ((ekrd) ekrgVar.e()).h(str7, "onLoaded", 377, "RcsSettingsFragmentV2Peer.java")).H("rcsSettingsLoaded: Hiding RCS sim status preference, rcsEnabledGlobal: %s, isReadyToEnableRcsChats: %s", cuwpVar.k, cuwpVar.l());
            LinearLayout linearLayout2 = rcsSimStatusPreference2.a;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(8);
            }
            if (cpdtVar.b() && zB && zB2) {
                rcsSimStatusPreference2.ab(8);
            }
        }
        if (dfpi.z()) {
            cuwpVar.f();
        }
        cuwpVar.g();
    }
}
