package defpackage;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.support.v7.widget.AppCompatImageView;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.apps.messaging.R;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cyor extends vo {
    public final ains a;
    public final ains d;
    public final eigp e;
    public final Context f;
    public final fcsu g;
    public final einm h;
    public List i;
    private final ekgp j;
    private final String k;
    private final cqjk l;
    private final cqtj m;
    private final cema n;
    private final cfga o;
    private final fcsu p;
    private final Optional q;
    private final fcsu r;
    private final fcsu s;
    private View t;
    private View u;
    private boolean v = false;
    private boolean w = false;
    private boolean x = false;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cyor(cqjk cqjkVar, cqtj cqtjVar, ains ainsVar, ains ainsVar2, cema cemaVar, cfga cfgaVar, fcsu fcsuVar, einm einmVar, eigp eigpVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, Context context, Optional optional) throws Resources.NotFoundException {
        this.l = cqjkVar;
        this.m = cqtjVar;
        this.a = ainsVar;
        this.d = ainsVar2;
        this.n = cemaVar;
        this.o = cfgaVar;
        this.p = fcsuVar2;
        this.e = eigpVar;
        this.f = context;
        this.h = einmVar;
        this.r = fcsuVar;
        this.s = fcsuVar4;
        this.q = optional;
        this.g = fcsuVar3;
        Resources resources = context.getResources();
        String string = resources.getString(R.string.desktop_browser_type_unknown);
        this.k = string;
        ekgi ekgiVar = new ekgi();
        ekgiVar.i(epnp.UNKNOWN, string);
        ekgiVar.i(epnp.OTHER, resources.getString(R.string.desktop_browser_type_other));
        ekgiVar.i(epnp.CHROME, resources.getString(R.string.desktop_browser_type_chrome));
        ekgiVar.i(epnp.FIREFOX, resources.getString(R.string.desktop_browser_type_firefox));
        ekgiVar.i(epnp.SAFARI, resources.getString(R.string.desktop_browser_type_safari));
        ekgiVar.i(epnp.OPERA, resources.getString(R.string.desktop_browser_type_opera));
        ekgiVar.i(epnp.IE, resources.getString(R.string.desktop_browser_type_ie));
        ekgiVar.i(epnp.EDGE, resources.getString(R.string.desktop_browser_type_edge));
        this.j = ekgiVar.c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean I() {
        return ((aqpb) this.s.b()).a() ? abxb.b() && this.x && this.q.isPresent() && ((Optional) this.g.b()).isPresent() : abxb.b() && this.q.isPresent() && ((Optional) this.g.b()).isPresent();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void F(boolean z) {
        this.v = true;
        this.w = z;
        p();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void G(boolean z) {
        this.x = z;
        p();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void H(LottieAnimationView lottieAnimationView) {
        (((cpch) this.p.b()).g() ? this.w ? eebi.a : eebk.a : this.w ? eebj.a : eebl.a).g(lottieAnimationView);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.vo
    public final int a() {
        if (!this.v) {
            return 0;
        }
        List list = this.i;
        if (list == null || list.isEmpty()) {
            return 1;
        }
        return this.i.size() + 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.vo
    public final int dF(int i) {
        if (i == 0) {
            return 0;
        }
        return i == this.i.size() + 1 ? 2 : 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.vo
    public final wv e(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f);
        if (i != 0) {
            if (i == 1) {
                return new cyoq(layoutInflaterFrom.inflate(R.layout.paired_desktop_list_item_view, viewGroup, false));
            }
            if (i == 2) {
                return new cyoq(layoutInflaterFrom.inflate(R.layout.delete_all_desktops_button, viewGroup, false));
            }
            throw new IllegalStateException(a.e(i, "View type ", " is not supported."));
        }
        View viewInflate = layoutInflaterFrom.inflate(this.w ? R.layout.cms_no_qr_welcome_banner : (((aqpb) this.s.b()).a() || I()) ? R.layout.qr_welcome_banner_animated_add_gaia : R.layout.qr_welcome_banner_animated, viewGroup, false);
        this.t = viewInflate.findViewById(R.id.ditto_welcome_banner);
        this.u = viewInflate.findViewById(R.id.simplified_ditto_welcome_banner);
        LottieAnimationView lottieAnimationView = this.w ? (LottieAnimationView) this.t.findViewById(R.id.cms_illustration) : (LottieAnimationView) this.t.findViewById(R.id.qr_illustration);
        H(lottieAnimationView);
        lottieAnimationView.d();
        return new cyoq(viewInflate);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0255  */
    @Override // defpackage.vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(wv wvVar, int i) throws Resources.NotFoundException {
        String strS;
        Button button;
        Optional optionalEmpty;
        if (dF(i) != 0) {
            if (dF(i) != 1) {
                if (dF(i) == 2) {
                    Button button2 = (Button) wvVar.a.findViewById(R.id.delete_all_desktops_button);
                    if (this.w) {
                        button2.setVisibility(8);
                        button2.setText(this.f.getString(R.string.qr_welcome_hangouts_unpair_devices_text));
                    } else {
                        button2.setText(this.f.getString(R.string.qr_delete_all_paired_desktops_button_text));
                    }
                    button2.setOnClickListener(new View.OnClickListener() { // from class: cyoj
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) throws Resources.NotFoundException {
                            final cyor cyorVar = this.a;
                            cyorVar.a.c("Bugle.Ditto.Pairing.Computers.SignOut.All");
                            Context context = cyorVar.f;
                            eeji eejiVar = new eeji(context);
                            eejiVar.l(context.getResources().getString(R.string.delete_all_paired_desktops_dialog_title));
                            String string = context.getResources().getString(R.string.delete_paired_desktop_positive_button_text);
                            DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: cyol
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i2) {
                                    cyor cyorVar2 = cyorVar;
                                    cyorVar2.a.c("Bugle.Ditto.Pairing.Computers.SignOut.All.Confirm");
                                    List list = cyorVar2.i;
                                    if (list != null) {
                                        cyorVar2.l(list);
                                    }
                                }
                            };
                            eigp eigpVar = cyorVar.e;
                            eejiVar.s(string, new eigf(eigpVar, "com/google/android/apps/messaging/ui/ditto/DittoWelcomeFragmentPeerDelegate$PairedDesktopsAdapter", "onDeleteAllDesktopsClicked", 882, "DittoWelcome.confirm_signout_all", onClickListener));
                            eejiVar.n(context.getResources().getString(R.string.delete_paired_desktop_negative_button_text), new eigf(eigpVar, "com/google/android/apps/messaging/ui/ditto/DittoWelcomeFragmentPeerDelegate$PairedDesktopsAdapter", "onDeleteAllDesktopsClicked", 893, "DittoWelcome.cancel_signout_all", new DialogInterface.OnClickListener() { // from class: cyom
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i2) {
                                    dialogInterface.dismiss();
                                }
                            }));
                            eejiVar.a();
                        }
                    });
                    return;
                }
                return;
            }
            View view = wvVar.a;
            final baia baiaVar = (baia) this.i.get(i - 1);
            bowp bowpVar = baiaVar.a;
            if (TextUtils.isEmpty(bowpVar.s())) {
                epnp epnpVarA = baiaVar.a();
                if (epnpVarA != null) {
                    ekgp ekgpVar = this.j;
                    strS = ekgpVar.containsKey(epnpVarA) ? (String) ekgpVar.get(epnpVarA) : this.k;
                }
            } else {
                strS = bowpVar.s();
                if (!TextUtils.isEmpty(bowpVar.t())) {
                    strS = strS + " " + bowpVar.t();
                }
            }
            TextView textView = (TextView) view.findViewById(R.id.paired_desktop_list_item_name);
            textView.setText(strS);
            AppCompatImageView appCompatImageView = (AppCompatImageView) view.findViewById(R.id.paired_desktop_list_item_icon);
            bvdm bvdmVarO = bowpVar.o();
            bvdm bvdmVar = bvdm.SATELLITE;
            epnp epnpVarA2 = baiaVar.a();
            if (epnpVarA2 == null) {
                epnpVarA2 = epnp.UNRECOGNIZED;
            }
            int iOrdinal = epnpVarA2.ordinal();
            int i2 = iOrdinal != 2 ? iOrdinal != 3 ? iOrdinal != 4 ? iOrdinal != 5 ? iOrdinal != 7 ? -1 : R.drawable.product_logo_microsoft_edge_color_36 : R.drawable.product_logo_opera_color_36 : R.drawable.product_logo_apple_safari_color_36 : R.drawable.product_logo_mozilla_firefox_color_36 : R.drawable.product_logo_chrome_color_36;
            if (bvdmVarO == bvdmVar) {
                appCompatImageView.setImageResource(R.drawable.quantum_ic_tablet_android_white_36);
                appCompatImageView.setImageTintMode(PorterDuff.Mode.MULTIPLY);
            } else if (i2 != -1) {
                appCompatImageView.setImageResource(i2);
                appCompatImageView.setImageTintMode(PorterDuff.Mode.DST);
            } else {
                appCompatImageView.setImageResource(R.drawable.quantum_ic_desktop_windows_white_36);
                appCompatImageView.setImageTintMode(PorterDuff.Mode.MULTIPLY);
            }
            TextView textView2 = (TextView) view.findViewById(R.id.paired_desktop_list_item_connection_time);
            long jN = bowpVar.n();
            if (jN == 0) {
                Context context = this.f;
                textView2.setText(context.getString(R.string.paired_desktops_last_connection_time, context.getString(R.string.paired_desktops_last_connection_time_unknown)));
            } else {
                textView2.setText(this.f.getString(R.string.paired_desktops_last_connection_time, this.l.c(jN)));
            }
            View viewFindViewById = view.findViewById(R.id.delete_paired_desktop_button);
            viewFindViewById.setContentDescription(this.f.getResources().getString(R.string.delete_paired_desktop_button_content_description, textView.getText()));
            viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: cyok
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) throws Resources.NotFoundException {
                    final cyor cyorVar = this.a;
                    cyorVar.a.c("Bugle.Ditto.Pairing.Computers.SignOut");
                    Context context2 = cyorVar.f;
                    eeji eejiVar = new eeji(context2);
                    eejiVar.l(context2.getResources().getString(R.string.delete_paired_desktop_dialog_title));
                    String string = context2.getResources().getString(R.string.delete_paired_desktop_positive_button_text);
                    final baia baiaVar2 = baiaVar;
                    DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: cyoh
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i3) {
                            cyor cyorVar2 = cyorVar;
                            cyorVar2.a.c("Bugle.Ditto.Pairing.Computers.SignOut.Confirm");
                            cyorVar2.l(Collections.singletonList(baiaVar2));
                        }
                    };
                    eigp eigpVar = cyorVar.e;
                    eejiVar.s(string, new eigf(eigpVar, "com/google/android/apps/messaging/ui/ditto/DittoWelcomeFragmentPeerDelegate$PairedDesktopsAdapter", "onDeleteDesktopClicked", 861, "DittoWelcome.confirm_signout", onClickListener));
                    eejiVar.n(context2.getResources().getString(R.string.delete_paired_desktop_negative_button_text), new eigf(eigpVar, "com/google/android/apps/messaging/ui/ditto/DittoWelcomeFragmentPeerDelegate$PairedDesktopsAdapter", "onDeleteDesktopClicked", 870, "DittoWelcome.cancel_signout", new DialogInterface.OnClickListener() { // from class: cyoi
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i3) {
                            dialogInterface.dismiss();
                        }
                    }));
                    eejiVar.a();
                }
            });
            if (this.w) {
                viewFindViewById.setVisibility(8);
                view.setVisibility(8);
                return;
            }
            return;
        }
        TextView textView3 = (TextView) this.t.findViewById(R.id.ditto_bottom_text);
        TextView textView4 = (TextView) this.t.findViewById(R.id.ditto_footer_text);
        cczi ccziVar = bvfd.i;
        String str = (String) ccziVar.e();
        if (this.w) {
            this.u.setVisibility(8);
            this.t.setVisibility(0);
            textView4.setVisibility(8);
            Context context2 = this.f;
            String string = context2.getResources().getString(R.string.cms_no_qr_welcome_bottom_text, str);
            SpannableStringBuilder spannableStringBuilderValueOf = SpannableStringBuilder.valueOf(string);
            int iIndexOf = string.indexOf(str);
            if (iIndexOf >= 0) {
                spannableStringBuilderValueOf.setSpan(new StyleSpan(1), iIndexOf, str.length() + iIndexOf, 33);
            }
            textView3.setText(spannableStringBuilderValueOf);
            this.t.findViewById(R.id.cms_illustration).setVisibility(true != dakl.m(context2) ? 0 : 8);
            textView3.setClickable(false);
            textView3.setLongClickable(false);
            optionalEmpty = Optional.empty();
        } else {
            if (a() == 1) {
                button = (Button) this.t.findViewById(R.id.scan_qr_code_button);
                Context context3 = this.f;
                textView3.setText(context3.getResources().getString(R.string.qr_welcome_bottom_text, str));
                this.u.setVisibility(8);
                this.t.setVisibility(0);
                this.t.findViewById(R.id.qr_illustration).setVisibility(true != dakl.m(context3) ? 0 : 8);
                textView3.setClickable(false);
                textView3.setLongClickable(false);
                String string2 = context3.getString(R.string.qr_welcome_terms_of_service);
                String string3 = context3.getString(R.string.qr_welcome_privacy);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(context3.getString(R.string.qr_welcome_footer_text, string2, string3));
                cqtj cqtjVar = this.m;
                dajs.h(context3, spannableStringBuilder, string2, new cyoo(this, cqtjVar.b()));
                dajs.h(context3, spannableStringBuilder, string3, new cyop(this, cqtjVar.a()));
                textView4.setText(spannableStringBuilder);
                eebt.b(textView4);
                eebt.c(textView4);
            } else {
                Button button3 = (Button) this.u.findViewById(R.id.scan_qr_code_button);
                this.t.setVisibility(8);
                this.u.setVisibility(0);
                this.u.findViewById(R.id.simplified_qr_illustration).setVisibility(8);
                LottieAnimationView lottieAnimationView = (LottieAnimationView) this.u.findViewById(R.id.scan_qr_illustration);
                Context context4 = this.f;
                boolean zM = dakl.m(context4);
                lottieAnimationView.setVisibility(true != zM ? 0 : 8);
                if (!zM) {
                    H(lottieAnimationView);
                    lottieAnimationView.d();
                }
                this.u.findViewById(R.id.simplified_qr_url_top_spacing).setVisibility(true != dakl.m(context4) ? 8 : 0);
                ((TextView) this.u.findViewById(R.id.simplified_ditto_url_text_view)).setText(Html.fromHtml(context4.getResources().getString(R.string.qr_simplified_welcome_banner_url_text, ccziVar.e())));
                button = button3;
            }
            fcsu fcsuVar = this.s;
            Optional optionalOf = Optional.of(button);
            if (((aqpb) fcsuVar.b()).a() || I()) {
                Button button4 = a() == 1 ? (Button) this.t.findViewById(R.id.switch_to_gaia_button) : (Button) this.u.findViewById(R.id.switch_to_gaia_button);
                if (!((aqpb) fcsuVar.b()).a()) {
                    button4.setOnClickListener(new eifs(this.e, "com/google/android/apps/messaging/ui/ditto/DittoWelcomeFragmentPeerDelegate$PairedDesktopsAdapter", "setupSwitchToGaiaPairingButtonType", 776, "DittoWelcome.switch_to_gaia", new View.OnClickListener() { // from class: cyon
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            cyor cyorVar = this.a;
                            cyorVar.d.c("Bugle.Gaia.SwitchToGaia.Button.Clicked");
                            ((cyqs) ((Optional) cyorVar.g.b()).get()).b();
                        }
                    }));
                } else if (I()) {
                    button4.setVisibility(0);
                    button4.setOnClickListener(new eifs(this.e, "com/google/android/apps/messaging/ui/ditto/DittoWelcomeFragmentPeerDelegate$PairedDesktopsAdapter", "setupSwitchToGaiaPairingButtonType", 776, "DittoWelcome.switch_to_gaia", new View.OnClickListener() { // from class: cyon
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            cyor cyorVar = this.a;
                            cyorVar.d.c("Bugle.Gaia.SwitchToGaia.Button.Clicked");
                            ((cyqs) ((Optional) cyorVar.g.b()).get()).b();
                        }
                    }));
                } else {
                    button4.setVisibility(8);
                }
            }
            optionalEmpty = optionalOf;
        }
        optionalEmpty.ifPresent(new Consumer() { // from class: cyog
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Consumer
            /* renamed from: accept */
            public final void z(Object obj) {
                cyqi cyqiVar = new cyqi();
                this.a.h.b((Button) obj, cyqiVar);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void l(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ezol ezolVarA = bvfe.a(((baia) it.next()).a.q());
            ((bvio) this.r.b()).r(ezolVarA.c, 11);
            this.n.a(this.o.a(ezolVarA));
        }
    }
}
