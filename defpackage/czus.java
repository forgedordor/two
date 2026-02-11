package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.ui.rcs.setup.success.RcsSuccessMultiSimPopup;
import com.google.android.apps.messaging.ui.rcs.setup.success.RcsSuccessSingleSimPopup;
import com.google.android.ims.rcsservice.businessinfo.BasePaymentResult;
import j$.util.DesugarCollections;
import j$.util.Optional;
import j$.util.function.Function$CC;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class czus implements agzt, czuh {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/ui/rcs/setup/success/RcsSuccessPopupPresenter");
    public final fcsu b;
    public final fcsu c;
    public final fcsu d;
    public final fcsu e;
    public final fcsu f;
    public final fcsu g;
    public final fcsu h;
    public final fcsu i;
    public czqr j;
    public CharSequence k;
    public CharSequence l;
    public CharSequence m;
    public CharSequence n;
    public cjxj o;
    private final eosc q;
    private final eosc r;
    private final fcsu s;
    private final fcsu t;
    private final fcsu u;
    private final fcsu v;
    private agzy w;
    private cpdw x;
    private cpdw y;
    private boolean z = false;
    public Optional p = Optional.empty();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public czus(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, eosc eoscVar, eosc eoscVar2, fcsu fcsuVar7, fcsu fcsuVar8, fcsu fcsuVar9, fcsu fcsuVar10, fcsu fcsuVar11, fcsu fcsuVar12) {
        this.b = fcsuVar;
        this.c = fcsuVar2;
        this.d = fcsuVar3;
        this.e = fcsuVar4;
        this.f = fcsuVar5;
        this.q = eoscVar;
        this.r = eoscVar2;
        this.g = fcsuVar6;
        this.s = fcsuVar7;
        this.t = fcsuVar8;
        this.u = fcsuVar9;
        this.h = fcsuVar10;
        this.v = fcsuVar11;
        this.i = fcsuVar12;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final CharSequence m(Context context, String str) throws Resources.NotFoundException {
        String string = context.getResources().getString(true != l(str) ? R.string.rcs_success_popup_setting : R.string.rcs_success_popup_setting_rcs_default_on_oob);
        String string2 = context.getResources().getString(true != l(str) ? R.string.rcs_success_popup_body_v2 : R.string.rcs_success_popup_body_rcs_default_on_oob, string);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string2);
        int iLastIndexOf = string2.lastIndexOf(string);
        spannableStringBuilder.setSpan(new czur(this, context), iLastIndexOf, string.length() + iLastIndexOf, 17);
        return spannableStringBuilder;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.agzt
    public final eiju b() {
        return ((cmlb) this.t.b()).d().h(new ejvr() { // from class: czul
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX WARN: Removed duplicated region for block: B:17:0x007c  */
            @Override // defpackage.ejvr
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object apply(Object obj) {
                cjxi cjxiVar;
                Map mapUnmodifiableMap;
                cjxp cjxpVar;
                cjxp cjxpVar2;
                Iterator it = ((Set) obj).iterator();
                czus czusVar = this.a;
                while (true) {
                    if (!it.hasNext()) {
                        return false;
                    }
                    cmmh cmmhVar = (cmmh) it.next();
                    String str = cmmhVar.c;
                    try {
                        cjxiVar = (cjxi) czusVar.f.b();
                        mapUnmodifiableMap = DesugarCollections.unmodifiableMap(new evtf(((cjuu) cjxiVar.d.l()).s, cjuu.u));
                    } catch (evtj e) {
                        ((ekrd) ((ekrd) ((ekrd) czus.a.j()).g(e)).h("com/google/android/apps/messaging/ui/rcs/setup/success/RcsSuccessPopupPresenter", "wantsToShowForAnySim", 208, "RcsSuccessPopupPresenter.java")).t("wantsToShowForAnySim: failed to get rcsSuccessNotificationState for simId: %s", dhiz.SIM_ID.c(str));
                    }
                    if (mapUnmodifiableMap.containsKey(str)) {
                        cjxpVar2 = (cjxp) mapUnmodifiableMap.get(str);
                    } else {
                        int iD = ((crqu) cjxiVar.h.b()).a(-1).d("buglesub_rcs_provision_info_state", -1);
                        cjxp cjxpVar3 = cjxp.RCS_SUCCESS_NOTIFICATION_STATE_UNSPECIFIED;
                        if (((cmlb) cjxiVar.i.b()).a().f.equals(str)) {
                            if (iD == 2) {
                                cjxpVar = cjxp.RCS_SUCCESS_NOTIFICATION_STATE_SUCCESS_AWAITING_NOTIFY;
                            } else if (iD == 4) {
                                cjxpVar = cjxp.RCS_SUCCESS_NOTIFICATION_STATE_NOTIFIED;
                            }
                            cjxiVar.i(str, cjxpVar);
                            cjxpVar2 = cjxpVar;
                        } else {
                            cjxpVar = cjxpVar3;
                            cjxiVar.i(str, cjxpVar);
                            cjxpVar2 = cjxpVar;
                        }
                    }
                    cjxp cjxpVar4 = cjxp.RCS_SUCCESS_NOTIFICATION_STATE_SUCCESS_AWAITING_NOTIFY;
                    boolean z = czusVar.k(str) || dfpi.O();
                    if (cjxpVar2 == cjxpVar4 && z) {
                        if (czusVar.j(str)) {
                            czusVar.o = czusVar.j.a();
                        }
                        ((ekrd) ((ekrd) czus.a.e()).h("com/google/android/apps/messaging/ui/rcs/setup/success/RcsSuccessPopupPresenter", "wantsToShowForAnySim", BasePaymentResult.ERROR_REQUEST_TIMEOUT, "RcsSuccessPopupPresenter.java")).t("wantsToShowForAnySim: setting popupSimInfo for simId: %s", dhiz.SIM_ID.c(str));
                        czusVar.p = Optional.of(cmmhVar);
                        return true;
                    }
                }
            }
        }, this.r);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.agzt
    public final void c(agzy agzyVar, ViewGroup viewGroup) {
        this.w = agzyVar;
        this.x = new cpdw(viewGroup, R.id.conversation_list_rcs_success_single_sim_popup_stub, R.id.conversation_list_rcs_success_single_sim_popup);
        this.y = new cpdw(viewGroup, R.id.conversation_list_rcs_success_multi_sim_popup_stub, R.id.conversation_list_rcs_success_multi_sim_popup);
        this.j = ((czqs) this.s.b()).a(emfe.PROVISIONING_UI_TYPE_RCS_SUCCESS, 5);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.agzt
    public final void d() {
        this.x.e();
        this.y.e();
        this.w.b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.agzt
    public final boolean e(final Context context, ViewGroup viewGroup, boolean z) {
        fcsu fcsuVar = this.d;
        int iE = ((crny) fcsuVar.b()).e();
        final cmmh cmmhVar = (cmmh) this.p.orElse(null);
        if (cmmhVar == null) {
            ((ekrd) ((ekrd) a.e()).h("com/google/android/apps/messaging/ui/rcs/setup/success/RcsSuccessPopupPresenter", "show", 224, "RcsSuccessPopupPresenter.java")).q("popupSimInfo is empty");
            return false;
        }
        if (iE > 1) {
            cqca.c("BugleRcs", "prepareMultiSimPopup");
            cmmh cmmhVar2 = (cmmh) this.p.orElse(null);
            if (cmmhVar2 == null) {
                ((ekrd) ((ekrd) a.e()).h("com/google/android/apps/messaging/ui/rcs/setup/success/RcsSuccessPopupPresenter", "prepareMultiSimPopup", 381, "RcsSuccessPopupPresenter.java")).q("popupSimInfo is empty");
            } else {
                String str = cmmhVar2.u;
                this.l = str;
                if (TextUtils.isEmpty(str)) {
                    ((ekrd) ((ekrd) a.e()).h("com/google/android/apps/messaging/ui/rcs/setup/success/RcsSuccessPopupPresenter", "prepareMultiSimPopup", 386, "RcsSuccessPopupPresenter.java")).q("preferredSubscriptionName is empty");
                } else {
                    this.k = context.getString(R.string.rcs_success_popup_sim_slot_identifier, Integer.valueOf(cmmhVar2.e + 1));
                    this.m = (CharSequence) ((Optional) ((dghj) this.v.b()).f(new dggp(cmmhVar2.c)).map(new Function() { // from class: czun
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo536andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        public final Object apply(Object obj) {
                            return Optional.of(((alrj) this.a.i.b()).r(((dggk) obj).a));
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    }).orElse(((crny) fcsuVar.b()).h(cmmhVar2.d).i(true))).map(new Function() { // from class: czuo
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo536andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        public final Object apply(Object obj) {
                            return context.getString(R.string.rcs_success_popup_title_multi_sim_v2, ((cpga) this.a.g.b()).b(((alqm) obj).F().toString().replaceAll("\\s", " ")));
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    }).orElse(context.getString(R.string.rcs_success_popup_title_single_sim_v2));
                    this.n = m(context, cmmhVar2.c);
                    this.z = true;
                }
            }
            ((ekrd) ((ekrd) a.e()).h("com/google/android/apps/messaging/ui/rcs/setup/success/RcsSuccessPopupPresenter", "show", 231, "RcsSuccessPopupPresenter.java")).q("show: returning false, multiSimEnabled but failed to prepare multi sim popup");
            return false;
        }
        this.z = false;
        String str2 = cmmhVar.c;
        cqca.c("BugleRcs", "prepareSingleSimPopup");
        this.m = context.getString(R.string.rcs_success_popup_title_single_sim_v2);
        this.n = m(context, str2);
        eijx.f(new Runnable() { // from class: czup
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                cmmh cmmhVar3 = cmmhVar;
                czus czusVar = this.a;
                String str3 = cmmhVar3.c;
                ((cjya) czusVar.h.b()).f(czusVar.l(str3), emfc.RCS_PROVISIONING_SUCCESS_POPUP_SEEN, str3);
                if (czusVar.k(str3) || dfpi.O()) {
                    ((ains) czusVar.c.b()).c("Bugle.FastTrack.Provisioning.SuccessPopup.Seen");
                    ((crqx) czusVar.b.b()).s(61);
                }
            }
        }, this.q).k(auvh.b(), eoqg.a);
        if (l(cmmhVar.c)) {
            final czqr czqrVar = this.j;
            czqrVar.getClass();
            auvh.h(eijx.f(new Runnable() { // from class: czuq
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.lang.Runnable
                public final void run() {
                    czqrVar.e();
                }
            }, this.r));
        }
        if (this.z) {
            cqca.c("BugleRcs", "show: Show MultiSim rcs success popup");
            RcsSuccessMultiSimPopup rcsSuccessMultiSimPopup = (RcsSuccessMultiSimPopup) this.y.b();
            rcsSuccessMultiSimPopup.a = this;
            rcsSuccessMultiSimPopup.c();
            return true;
        }
        cqca.c("BugleRcs", "show: Show SingleSim rcs success popup");
        RcsSuccessSingleSimPopup rcsSuccessSingleSimPopup = (RcsSuccessSingleSimPopup) this.x.b();
        rcsSuccessSingleSimPopup.a = this;
        rcsSuccessSingleSimPopup.c();
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.agzt
    public final int f() {
        return 4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.agzt
    public final void g() {
        cqca.c("BugleRcs", "provision notification: notified. user ignored.");
        ((cjya) this.h.b()).f(false, emfc.RCS_PROVISIONING_SUCCESS_POPUP_IGNORED, ((cmmh) this.p.orElseThrow(new Supplier() { // from class: czum
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Supplier
            public final Object get() {
                return new IllegalStateException("popupSimInfo should not be empty");
            }
        })).c);
        i();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.czuh
    public final void h(TextView textView) {
        eebt.b(textView);
        eebt.c(textView);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.czuh
    public final void i() {
        cqca.c("BugleRcs", "provision notification: notified. user clicked.");
        final String str = ((cmmh) this.p.orElseThrow(new Supplier() { // from class: czuj
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Supplier
            public final Object get() {
                return new IllegalStateException("popupSimInfo should not be empty");
            }
        })).c;
        ((ekrd) ((ekrd) a.e()).h("com/google/android/apps/messaging/ui/rcs/setup/success/RcsSuccessPopupPresenter", "onDismissClicked", 310, "RcsSuccessPopupPresenter.java")).t("onDismissClicked: dismissed popup for simId: %s", dhiz.SIM_ID.c(str));
        eiju eijuVarF = eijx.f(new Runnable() { // from class: czuk
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                ((cjxi) this.a.f.b()).i(str, cjxp.RCS_SUCCESS_NOTIFICATION_STATE_NOTIFIED);
            }
        }, this.r);
        eora eoraVarB = auvh.b();
        eoqg eoqgVar = eoqg.a;
        eijuVarF.k(eoraVarB, eoqgVar);
        ((cjya) this.h.b()).f(false, emfc.RCS_PROVISIONING_SUCCESS_POPUP_DISMISSED, str);
        if (dfpi.V()) {
            ((cjxi) this.f.b()).d.j(new ejvr() { // from class: cjvd
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ejvr
                public final Object apply(Object obj) {
                    cjub cjubVar = (cjub) ((cjuu) obj).toBuilder();
                    cjubVar.copyOnWrite();
                    ((cjuu) cjubVar.instance).o = true;
                    return (cjuu) cjubVar.build();
                }
            }).h(new ejvr() { // from class: cjvk
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ejvr
                public final Object apply(Object obj) {
                    return null;
                }
            }, eoqgVar).k(auvh.b(), eoqgVar);
        }
        d();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean j(String str) {
        return dfpi.z() ? ((cebq) this.u.b()).c(str).s : dfpi.J();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean k(String str) {
        return dfpi.z() ? ((cebq) this.u.b()).c(str).n : dfar.b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean l(String str) {
        cjxj cjxjVar;
        return j(str) && (cjxjVar = this.o) != null && cjxjVar.equals(cjxj.OOB_CONSENT);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.agzt
    public final /* synthetic */ int n() {
        return agzs.a();
    }
}
