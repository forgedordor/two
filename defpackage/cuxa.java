package defpackage;

import android.app.Activity;
import android.content.Context;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.ui.appsettings.RcsMultiSimStatusCheckboxView;
import com.google.android.apps.messaging.ui.appsettings.RcsSimStatusView;
import com.google.android.material.button.MaterialButton;
import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cuxa {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/ui/appsettings/RcsSimStatusViewPeer");
    private boolean C;
    private final fcsu D;
    private final fcsu E;
    private final fcsu F;
    private final fcsu G;
    private final fcsu H;
    private final fcsu I;
    private final fcsu J;
    public final Context b;
    public dggn c;
    public final RcsMultiSimStatusCheckboxView d;
    public final TextView e;
    public final MaterialButton f;
    public String g;
    public int i;
    public dajw k;
    public final ImageView l;
    public TextView m;
    public boolean n;
    public boolean o;
    public boolean p;
    public final fcsu q;
    public final fcsu r;
    public final fcsu s;
    public final fcsu t;
    public final fcsu u;
    public final fcsu v;
    private final TextView x;
    private final TextView y;
    private dgid z;
    private int A = 8;
    private boolean B = true;
    public Optional h = Optional.empty();
    public int w = 1;
    public boolean j = false;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cuxa(RcsSimStatusView rcsSimStatusView, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, fcsu fcsuVar7, fcsu fcsuVar8, fcsu fcsuVar9, fcsu fcsuVar10, fcsu fcsuVar11, fcsu fcsuVar12, fcsu fcsuVar13) {
        this.b = rcsSimStatusView.getContext();
        this.t = fcsuVar;
        this.q = fcsuVar2;
        this.r = fcsuVar4;
        this.D = fcsuVar5;
        this.s = fcsuVar3;
        this.E = fcsuVar6;
        this.u = fcsuVar7;
        this.F = fcsuVar8;
        this.G = fcsuVar9;
        this.v = fcsuVar10;
        this.H = fcsuVar11;
        this.J = fcsuVar12;
        this.I = fcsuVar13;
        this.e = (TextView) rcsSimStatusView.findViewById(R.id.rcs_sim_status_title);
        this.x = (TextView) rcsSimStatusView.findViewById(R.id.rcs_sim_status_status_text);
        this.y = (TextView) rcsSimStatusView.findViewById(R.id.rcs_sim_status_summary);
        this.d = (RcsMultiSimStatusCheckboxView) rcsSimStatusView.findViewById(R.id.rcs_multi_sim_checkbox);
        this.l = (ImageView) rcsSimStatusView.findViewById(R.id.tos_tooltip_info_view);
        this.f = (MaterialButton) rcsSimStatusView.findViewById(R.id.verify_number_button);
        h(this.A);
        g(this.B);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final SpannableStringBuilder f() {
        Context context = this.b;
        String string = context.getString(R.string.rcs_status_setting_up_desc_fi_multi_sync_link_text);
        return dajs.e(context, context.getString(R.string.rcs_status_setting_up_desc_fi_multi_sync, string), string, new View.OnClickListener() { // from class: cuwu
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                cuxa cuxaVar = this.a;
                ((aijh) cuxaVar.s.b()).t(cuxaVar.b, "https://support.google.com/messages?p=".concat(String.valueOf((String) dfpi.t().a.ar.a())));
                ((ckkx) cuxaVar.v.b()).c(dggo.a(cuxaVar.c).a, 3);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void g(boolean z) {
        boolean z2 = false;
        if (!dfog.G() && z) {
            z2 = true;
        }
        this.f.setEnabled(z2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void h(int i) {
        if (true == dfog.G()) {
            i = 8;
        }
        this.f.setVisibility(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void i(int i, int i2) {
        Context context = this.b;
        String string = context.getString(i2);
        String string2 = context.getString(R.string.rcs_status_label);
        SpannableString spannableString = new SpannableString(String.valueOf(string2).concat(String.valueOf(string)));
        spannableString.setSpan(new ForegroundColorSpan(context.getColor(R.color.settings_rcs_status_label)), 0, string2.length(), 33);
        spannableString.setSpan(new ForegroundColorSpan(context.getColor(i)), string2.length(), string2.length() + string.length(), 33);
        TextView textView = this.x;
        textView.setText(spannableString);
        if (((apwv) this.E.b()).a() || ((arwz) this.I.b()).a()) {
            textView.setContentDescription(context.getString(R.string.rcs_status_multi_sim_text_context_description, Integer.valueOf(this.i), string));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean j() {
        if (!this.h.isEmpty() && ((cjtu) this.h.get()).d.size() != 0) {
            cjtr cjtrVar = ((cjtt) ekis.j(((cjtu) this.h.get()).d)).d;
            if (cjtrVar == null) {
                cjtrVar = cjtr.a;
            }
            cjtq cjtqVarB = cjtq.b(cjtrVar.e);
            if (cjtqVarB == null) {
                cjtqVarB = cjtq.UNRECOGNIZED;
            }
            if (cjtqVarB == cjtq.OTP_FORCE_VERIFICATION_THROTTLED && (cjtrVar.b & 2) != 0) {
                evvp evvpVarC = evxc.c(((cogw) this.q.b()).f().toEpochMilli());
                evvp evvpVar = cjtrVar.d;
                if (evvpVar == null) {
                    evvpVar = evvp.a;
                }
                if (evxb.a(evvpVarC, evvpVar) < 0) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean k() {
        if (!((dflm) this.G.b()).a() || !this.p) {
            return false;
        }
        b(f());
        if (!dfpi.S()) {
            return true;
        }
        ((ckkx) this.v.b()).c(dggo.a(this.c).a, 2);
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final RcsMultiSimStatusCheckboxView a() {
        RcsMultiSimStatusCheckboxView rcsMultiSimStatusCheckboxView = this.d;
        if (rcsMultiSimStatusCheckboxView != null) {
            return rcsMultiSimStatusCheckboxView;
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void b(SpannableStringBuilder spannableStringBuilder) {
        TextView textView = this.y;
        if (textView != null) {
            d(0);
            textView.setText(spannableStringBuilder);
            eebt.b(textView);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void c(String str) {
        TextView textView = this.y;
        if (textView != null) {
            d(0);
            textView.setText(str);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void d(int i) {
        this.y.setVisibility(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0069, code lost:
    
        if (r0 == false) goto L136;
     */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0217  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final void e(int i, dgid dgidVar, boolean z) {
        RcsMultiSimStatusCheckboxView rcsMultiSimStatusCheckboxView;
        String string;
        if (!((arwx) this.H.b()).a()) {
            z = ((chwq) this.D.b()).D(i);
        }
        this.C = z;
        this.z = dgidVar;
        if (dgidVar == null) {
            return;
        }
        this.A = 8;
        MaterialButton materialButton = this.f;
        if (materialButton != null) {
            h(8);
        }
        if (this.C && this.z.c()) {
            i(R.color.settings_rcs_indicator_connected, R.string.rcs_status_connected);
            d(8);
            return;
        }
        dgid dgidVar2 = this.z;
        boolean zE = dfpi.E();
        int iOrdinal = dgidVar2.a.ordinal();
        if (iOrdinal != 3 && iOrdinal != 10 && iOrdinal != 16 && iOrdinal != 17) {
            switch (iOrdinal) {
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                    break;
                default:
                    if (!this.C && this.z.c()) {
                        Context context = this.b;
                        if (!dhhi.a(context)) {
                            i(R.color.settings_rcs_indicator_disconnected, R.string.rcs_status_disconnected);
                            c(context.getString(R.string.rcs_status_disconnected_desc_v3));
                            break;
                        } else {
                            i(R.color.settings_rcs_indicator_connecting, R.string.rcs_status_connecting);
                            c(context.getString(R.string.rcs_status_connecting_desc));
                            break;
                        }
                    } else if (!this.z.f()) {
                        if (dfpi.E()) {
                            enwr enwrVar = this.z.a;
                            if (enwrVar.equals(enwr.DISABLED_BY_CONFIG_VERSION_ZERO_POSITIVE_VALIDITY) || enwrVar.equals(enwr.DISABLED_BY_CONFIG_VERSION_PERMANENT) || enwrVar.equals(enwr.DISABLED_BY_CONFIG_VERSION_AWAITING_INPUT) || enwrVar.equals(enwr.DISABLED_BY_CONFIG_VERSION_ATTESTATION_FAILURE) || enwrVar.equals(enwr.DISABLED_BY_CONFIG_VERSION_VENDOR_NOT_SUPPORTED) || enwrVar.equals(enwr.DISABLED_BY_CONFIG_VERSION_OTHER) || enwrVar.equals(enwr.DISABLED_BY_CONFIG_VERSION_APP_VERSION) || enwrVar.equals(enwr.DISABLED_BY_CONFIG_VERSION_CARRIER) || (((arwy) this.J.b()).a() && enwrVar.equals(enwr.DISABLED_VIA_FLAGS))) {
                                enwr enwrVar2 = this.z.a;
                                i(R.color.settings_rcs_indicator_not_supported, R.string.rcs_status_not_supported);
                                d(8);
                                int iOrdinal2 = enwrVar2.ordinal();
                                if (iOrdinal2 == 23) {
                                    if (((arwy) this.J.b()).a()) {
                                        c(this.b.getString(R.string.rcs_not_supported_desc_disabled_by_region));
                                        break;
                                    }
                                } else if (iOrdinal2 == 30) {
                                    k();
                                    break;
                                } else if (iOrdinal2 == 31 && !k()) {
                                    c(this.b.getString(R.string.rcs_not_supported_desc_disabled_by_carrier));
                                    break;
                                }
                            }
                        }
                        fcsu fcsuVar = this.E;
                        if ((((apwv) fcsuVar.b()).a() || ((arwz) this.I.b()).a()) && (rcsMultiSimStatusCheckboxView = this.d) != null) {
                            Context context2 = this.b;
                            String string2 = context2.getString(R.string.rcs_not_available_more_about_rcs_chats);
                            int iOrdinal3 = this.z.a.ordinal();
                            if (iOrdinal3 == 2 || iOrdinal3 == 6) {
                                string = this.j ? context2.getString(R.string.rcs_not_available_desc_sim_not_supported_without_learn_more) : context2.getString(R.string.rcs_not_available_desc_sim_not_supported, string2);
                            } else if (iOrdinal3 == 8) {
                                string = this.j ? context2.getString(R.string.rcs_not_available_desc_device_not_supported_without_learn_more) : context2.getString(R.string.rcs_not_available_desc_device_not_supported, string2);
                            } else if (iOrdinal3 != 26) {
                                if (iOrdinal3 != 11) {
                                    if (iOrdinal3 != 12) {
                                        if (iOrdinal3 != 14 && iOrdinal3 != 15) {
                                            string = null;
                                            if (iOrdinal3 != 23) {
                                                if (iOrdinal3 == 24) {
                                                    string = this.j ? context2.getString(R.string.rcs_not_available_desc_disabled_by_it_admin_without_learn_more) : context2.getString(R.string.rcs_not_available_desc_disabled_by_it_admin_v2, string2);
                                                }
                                            } else if (!((arwy) this.J.b()).a()) {
                                                string = this.j ? context2.getString(R.string.rcs_not_available_desc_sim_not_supported_without_learn_more) : context2.getString(R.string.rcs_not_available_desc_sim_not_supported, string2);
                                            }
                                        }
                                    }
                                }
                            }
                            if (string != null) {
                                TextView textView = this.x;
                                textView.setText(dajs.e(context2, string, string2, new View.OnClickListener() { // from class: cuws
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view) {
                                        cuxa cuxaVar = this.a;
                                        ((achu) cuxaVar.u.b()).g((Activity) cuxaVar.t.b());
                                    }
                                }));
                                eebt.b(textView);
                                if (((apwv) fcsuVar.b()).a() || ((arwz) this.I.b()).a()) {
                                    textView.setContentDescription(context2.getString(R.string.rcs_status_multi_sim_text_context_description, Integer.valueOf(this.i), string));
                                }
                                d(8);
                                h(8);
                                rcsMultiSimStatusCheckboxView.f(1);
                                rcsMultiSimStatusCheckboxView.setEnabled(false);
                                break;
                            }
                        }
                    } else {
                        i(R.color.settings_rcs_indicator_disconnected, R.string.rcs_status_disconnected);
                        d(8);
                        break;
                    }
                    break;
            }
            return;
        }
        i(R.color.settings_rcs_indicator_setting_up, R.string.rcs_status_setting_up);
        if (dhim.d(this.g)) {
            c(this.b.getString(R.string.rcs_status_setting_up_desc));
        } else {
            c(this.b.getString(R.string.rcs_status_setting_up_desc_phone_number, this.g));
        }
        if (this.n) {
            i(R.color.settings_rcs_indicator_setting_up, R.string.rcs_status_set_up_paused);
            c(this.b.getString(R.string.rcs_status_setting_up_desc_roaming));
        }
        if (!this.o) {
            i(R.color.settings_rcs_indicator_setting_up, R.string.rcs_status_cant_set_up);
            c(this.b.getString(R.string.rcs_status_setting_up_desc_no_connectivity));
        }
        if (!dfpi.E() && ((dflm) this.G.b()).a() && this.p) {
            i(R.color.settings_rcs_indicator_setting_up, R.string.rcs_status_trouble_setting_up);
            b(f());
            if (dfpi.S()) {
                ((ckkx) this.v.b()).c(dggo.a(this.c).a, 2);
            }
        }
        int i2 = this.w;
        if (i2 != 4) {
            this.A = 0;
            this.B = i2 == 1 && !j();
            if (materialButton != null) {
                h(0);
                g(this.B);
            }
        }
        if (this.w == 2) {
            i(R.color.settings_rcs_indicator_setting_up, R.string.rcs_status_setting_up);
            c(this.b.getString(R.string.rcs_status_setting_up_desc_max_amount_v2));
        }
        if (j()) {
            i(R.color.settings_rcs_indicator_setting_up, R.string.rcs_status_setting_up);
            c(this.b.getString(R.string.rcs_status_setting_up_desc_max_otp_v2));
        }
    }
}
