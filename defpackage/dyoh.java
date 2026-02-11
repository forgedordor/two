package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.apps.messaging.R;
import com.google.android.libraries.onegoogle.account.disc.AccountParticleDisc;
import com.google.android.libraries.onegoogle.accountmanagement.SelectedAccountView;
import com.google.android.libraries.onegoogle.accountmenu.viewproviders.MyAccountChip;
import com.google.android.libraries.onegoogle.popovercontainer.ExpandableDialogView;
import com.google.android.material.button.MaterialButton;
import java.util.ArrayList;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dyoh {
    public final dydh a;
    public final dyay b;
    private final dzdb c;
    private final dzcx d;
    private final dzcx e;
    private final dzcx f;
    private final dzcx g;
    private final dzcx h;
    private final dzcx i;
    private final dzcx j;
    private final dzcx k;
    private final dzcx l = new dzcx() { // from class: dynv
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.dzcx
        public final View a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
            return dyoh.c(layoutInflater);
        }
    };
    private int m;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dyoh(final dydh dydhVar, final dzdb dzdbVar, final exbg exbgVar) {
        dzda dzdaVar;
        dzcz dzczVar;
        dzcy dzcyVar;
        dyyb dyybVar;
        dyrh dyrhVar;
        this.a = dydhVar;
        this.c = dzdbVar;
        new dyog(dzdbVar);
        dzbr dzbrVar = new dzbr();
        dzbrVar.a = new dzda() { // from class: dzcr
            @Override // defpackage.dzda
            public final void a(View view) {
            }
        };
        dzbrVar.b = new dzcz() { // from class: dzcs
            @Override // defpackage.dzcz
            public final void a() {
            }
        };
        dzbrVar.c = new dzcy() { // from class: dzct
            @Override // defpackage.dzcy
            public final void a() {
            }
        };
        dzbrVar.a();
        dzbrVar.b();
        dzbrVar.d = new dzcu();
        dzbrVar.a = new dzda() { // from class: dyns
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.dzda
            public final void a(View view) {
                dyoh dyohVar = this.a;
                dydm dydmVar = (dydm) dyohVar.a;
                dydmVar.k.a(view, true != ((dyii) dydmVar.e).g.e() ? 90575 : 90576);
                dyohVar.d(37);
            }
        };
        dzbrVar.b = new dzcz() { // from class: dynt
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.dzcz
            public final void a() {
                this.a.d(38);
            }
        };
        dzbrVar.c = new dzcy() { // from class: dynu
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.dzcy
            public final void a() {
                dyif dyifVar = ((dydm) this.a.a).e;
            }
        };
        dydm dydmVar = (dydm) dydhVar;
        dzbrVar.d = dydmVar.k;
        dyif dyifVar = dydmVar.e;
        dzbrVar.a();
        dyif dyifVar2 = ((dydm) dydhVar).e;
        dzbrVar.b();
        dzbrVar.e = ((dyii) ((dydm) dydhVar).e).o;
        if (dzbrVar.f != 1 || (dzdaVar = dzbrVar.a) == null || (dzczVar = dzbrVar.b) == null || (dzcyVar = dzbrVar.c) == null || (dyybVar = dzbrVar.d) == null || dzbrVar.g == 0 || (dyrhVar = dzbrVar.e) == null) {
            StringBuilder sb = new StringBuilder();
            if (dzbrVar.a == null) {
                sb.append(" onViewCreatedCallback");
            }
            if (dzbrVar.b == null) {
                sb.append(" onDismissCallback");
            }
            if (dzbrVar.c == null) {
                sb.append(" onDestroyCallback");
            }
            if (dzbrVar.d == null) {
                sb.append(" visualElements");
            }
            if (dzbrVar.f == 0) {
                sb.append(" isExperimental");
            }
            if (dzbrVar.g == 0) {
                sb.append(" largeScreenDialogAlignment");
            }
            if (dzbrVar.e == null) {
                sb.append(" materialVersion");
            }
            throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
        }
        dzbs dzbsVar = new dzbs(dzdaVar, dzczVar, dzcyVar, dyybVar, dyrhVar);
        if (dzdbVar.an == null) {
            ejwl.m(dzdbVar.al == null, "initialize() must be called before setViewProviders()");
            dzdbVar.an = dzbsVar;
            dzdbVar.ao.b();
        }
        final dyod dyodVar = new dyod(dzdbVar);
        this.d = new dzcx() { // from class: dyop
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.dzcx
            public final View a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
                dyas dyasVar = new dyas(layoutInflater.getContext());
                final dydh dydhVar2 = dydhVar;
                dydm dydmVar2 = (dydm) dydhVar2;
                dyjb dyjbVar = ((dyii) dydmVar2.e).e;
                final dyan dyanVar = new dyan(dydmVar2.c, ejud.a, dydmVar2.m);
                lcj lcjVar = new lcj() { // from class: dyoq
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.lcj
                    public final Object a() {
                        dydm dydmVar3 = (dydm) dydhVar2;
                        ejwi ejwiVar = dydmVar3.h;
                        return dydmVar3.b.a();
                    }
                };
                dywb dywbVar = dydmVar2.f;
                exbg exbgVar2 = exbgVar;
                if (exbgVar2 == null) {
                    throw new NullPointerException("Null logContext");
                }
                dyqd dyqdVar = dyodVar;
                dyyb dyybVar2 = dydmVar2.k;
                dxxj dxxjVar = (dxxj) dyjbVar.c().e(new dxxj() { // from class: dyor
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.dxxj
                    public final void a(View view, Object obj) {
                        dyan dyanVar2 = dyanVar;
                        dyat.a(view, dyanVar2.b, etzq.MISC_PRIVACY_POLICY_SCREEN, dyanVar2.a, obj, "https://www.google.com/policies/privacy");
                    }
                });
                dxxj dxxjVar2 = (dxxj) dyjbVar.d().e(new dxxj() { // from class: dyos
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.dxxj
                    public final void a(View view, Object obj) {
                        dyan dyanVar2 = dyanVar;
                        dyat.a(view, dyanVar2.b, etzq.TERMS_OF_SERVICE_SCREEN, dyanVar2.a, obj, "https://myaccount.google.com/termsofservice");
                    }
                });
                ejwi ejwiVarB = dyjbVar.b();
                ejwi ejwiVarA = dyjbVar.a();
                ejwl.a(true);
                dyam dyamVar = new dyam(lcjVar, dywbVar, exbgVar2, dyybVar2, dxxjVar, dxxjVar2, ejwiVarB, ejwiVarA, dyqdVar);
                dyasVar.o = dyamVar.b;
                dyasVar.p = dyamVar.c;
                dyasVar.t = dyamVar.d;
                dyasVar.q = dyamVar.a;
                dyasVar.s = dyamVar.g;
                ArrayList arrayList = dyasVar.n;
                arrayList.clear();
                dyasVar.i.setOnClickListener(dyasVar.g(dyamVar.e, 18));
                dyasVar.j.setOnClickListener(dyasVar.g(dyamVar.f, 19));
                arrayList.add(new dyar(dyasVar));
                dyasVar.r = new dyaq(dyasVar);
                dyasVar.b(dyasVar.t);
                int iC = dypw.c(dyasVar.getContext(), R.attr.ogContainerInternalAdditionalHorizontalSpacing) + dypw.c(dyasVar.getContext(), R.attr.ogContainerExternalHorizontalSpacing);
                dyasVar.setPadding(dyasVar.getPaddingLeft() + iC, dyasVar.getPaddingTop(), dyasVar.getPaddingRight() + iC, dyasVar.getPaddingBottom());
                return dyasVar;
            }
        };
        this.e = new dzcx() { // from class: dyph
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.dzcx
            public final View a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
                Context context = layoutInflater.getContext();
                TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, dyno.a, R.attr.ogAccountMenuStyle, R.style.OneGoogle_AccountMenu_DayNight);
                try {
                    typedArrayObtainStyledAttributes.getColor(4, dynn.a(context, R.color.og_background_light));
                    typedArrayObtainStyledAttributes.getColor(10, dynn.a(context, R.color.og_default_icon_color_light));
                    typedArrayObtainStyledAttributes.getColor(11, dynn.a(context, R.color.og_incognito_top_tight_icon_color_light));
                    typedArrayObtainStyledAttributes.getColor(8, dynn.a(context, R.color.og_menu_title_color_light));
                    typedArrayObtainStyledAttributes.getColor(9, dynn.a(context, R.color.google_white));
                    Drawable drawableA = ku.a(context, typedArrayObtainStyledAttributes.getResourceId(2, R.drawable.googlelogo_standard_color_74x24_vd));
                    typedArrayObtainStyledAttributes.recycle();
                    ImageView imageView = new ImageView(layoutInflater.getContext());
                    imageView.setImageDrawable(drawableA);
                    return imageView;
                } catch (Throwable th) {
                    typedArrayObtainStyledAttributes.recycle();
                    throw th;
                }
            }
        };
        this.f = new dzcx() { // from class: dypg
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.dzcx
            public final View a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
                Context context = layoutInflater.getContext();
                TextView textView = new TextView(context);
                textView.setText(R.string.og_choose_an_account_title);
                textView.setTextAppearance(dypw.d(context, R.attr.ogTextAppearanceSubhead1));
                textView.setTextColor(dqoc.a(context, R.attr.colorOnSurface));
                textView.setGravity(1);
                textView.setMaxLines(2);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                dxxt.a(textView);
                return textView;
            }
        };
        this.g = new dzcx() { // from class: dynw
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.dzcx
            public final View a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
                dzdb dzdbVar2 = dzdbVar;
                if (dzdbVar2.Q == null) {
                    return dyoh.c(layoutInflater);
                }
                final exbg exbgVar2 = exbgVar;
                dyqd dyqdVar = dyodVar;
                final dydh dydhVar2 = dydhVar;
                dypm dypmVar = new dypm(layoutInflater.getContext());
                lvj lvjVarQ = dzdbVar2.Q();
                View viewFindViewById = dypmVar.findViewById(R.id.sign_in_button);
                dyqs dyqsVar = new dyqs(new View.OnClickListener() { // from class: dypl
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        exbf exbfVar = (exbf) exbgVar2.toBuilder();
                        exbfVar.copyOnWrite();
                        exbg exbgVar3 = (exbg) exbfVar.instance;
                        exbgVar3.c = 10;
                        exbgVar3.b |= 1;
                        exbg exbgVar4 = (exbg) exbfVar.build();
                        dydm dydmVar2 = (dydm) dydhVar2;
                        dydmVar2.f.a(null, exbgVar4);
                        ((dydk) dydmVar2.d).b.a(view, null);
                    }
                });
                dyqsVar.d = dyqdVar.b();
                dyqsVar.e = dyqdVar.a();
                viewFindViewById.setOnClickListener(new dyqq(dyqsVar));
                dyom dyomVar = new dyom(dydhVar2, dypmVar.getContext(), lvjVarQ);
                dyomVar.b();
                dyomVar.c();
                dydq dydqVar = new dydq(dydhVar2);
                dydqVar.b();
                dyomVar.d = dydqVar.a();
                dyol dyolVarA = dyomVar.a();
                int iC = dypw.c(dypmVar.getContext(), R.attr.ogContainerInternalAdditionalHorizontalSpacing) + dypw.c(dypmVar.getContext(), R.attr.ogContainerExternalHorizontalSpacing);
                dymv dymvVar = ((dyii) ((dydm) dydhVar2).e).o;
                dyoi dyoiVar = (dyoi) dyolVarA;
                dypm.b((RecyclerView) dypmVar.findViewById(R.id.cards_and_actions), dypmVar.a(dyoiVar.a, dymvVar, dydhVar2, dyqdVar, iC));
                dypm.b((RecyclerView) dypmVar.findViewById(R.id.common_actions), dypmVar.a(dyoiVar.b, dymvVar, dydhVar2, dyqdVar, iC));
                return dypmVar;
            }
        };
        this.h = new dzcx() { // from class: dynx
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.dzcx
            public final View a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
                dzdb dzdbVar2 = dzdbVar;
                if (dzdbVar2.Q == null) {
                    return dyoh.c(layoutInflater);
                }
                exbg exbgVar2 = exbgVar;
                final dyqd dyqdVar = dyodVar;
                final dydh dydhVar2 = dydhVar;
                lvj lvjVarQ = dzdbVar2.Q();
                dyoo dyooVar = new dyoo(layoutInflater.getContext());
                dyaf dyafVarB = dyoh.b(dydhVar2, lvjVarQ);
                int iC = dypw.c(dyooVar.getContext(), R.attr.ogContainerInternalAdditionalHorizontalSpacing);
                dydm dydmVar2 = (dydm) dydhVar2;
                dyoo.b((RecyclerView) dyooVar.findViewById(R.id.accounts), new dybw(dyooVar.getContext(), dynr.a(dydhVar2), new dybk() { // from class: dyon
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.dybk
                    public final void a(Object obj) {
                        dyqdVar.a().run();
                        ((dydm) dydhVar2).b.h(obj);
                    }
                }, dyqdVar, exbgVar2, dydmVar2.k, iC, dyafVarB, true));
                dyom dyomVar = new dyom(dydhVar2, dyooVar.getContext(), lvjVarQ);
                dyomVar.e = dynq.a(dyooVar.getContext(), dydhVar2, exbgVar2);
                dyomVar.b();
                dyomVar.c();
                dydq dydqVar = new dydq(dydhVar2);
                dydqVar.b();
                dyomVar.d = dydqVar.a();
                dyol dyolVarA = dyomVar.a();
                dymv dymvVar = ((dyii) dydmVar2.e).o;
                dyoi dyoiVar = (dyoi) dyolVarA;
                dyoo.b((RecyclerView) dyooVar.findViewById(R.id.cards_and_actions), dyooVar.a(dyoiVar.a, dymvVar, dydhVar2, dyqdVar, iC));
                dyoo.b((RecyclerView) dyooVar.findViewById(R.id.common_actions), dyooVar.a(dyoiVar.b, dymvVar, dydhVar2, dyqdVar, iC + dypw.c(dyooVar.getContext(), R.attr.ogContainerExternalHorizontalSpacing)));
                return dyooVar;
            }
        };
        this.i = new dzcx() { // from class: dyny
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX WARN: Removed duplicated region for block: B:16:0x0103  */
            /* JADX WARN: Removed duplicated region for block: B:36:0x0238  */
            /* JADX WARN: Type inference failed for: r11v6, types: [dyja, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r9v11, types: [dyja, java.lang.Object] */
            @Override // defpackage.dzcx
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final View a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
                String string;
                String string2;
                SelectedAccountView selectedAccountView;
                RecyclerView recyclerView;
                dydh dydhVar2;
                dypf dypfVar;
                dydm dydmVar2;
                dzdb dzdbVar2 = dzdbVar;
                if (dzdbVar2.Q == null) {
                    return dyoh.c(layoutInflater);
                }
                final exbg exbgVar2 = exbgVar;
                final dyqd dyqdVar = dyodVar;
                final dydh dydhVar3 = dydhVar;
                lvj lvjVarQ = dzdbVar2.Q();
                final dypf dypfVar2 = new dypf(layoutInflater.getContext());
                dyaf dyafVarB = dyoh.b(dydhVar3, lvjVarQ);
                ecem.c();
                dypfVar2.r = dyafVarB;
                dypfVar2.o = dydhVar3;
                dypfVar2.p = exbgVar2;
                dypfVar2.l = dyqdVar;
                dydm dydmVar3 = (dydm) dydhVar3;
                dyii dyiiVar = (dyii) dydmVar3.e;
                dypfVar2.j = dyiiVar.k;
                dypfVar2.k = dyiiVar.m;
                dydi dydiVar = dydmVar3.b;
                dypfVar2.m = new dyqr(dydmVar3.f, exbgVar2, dydiVar);
                dyyb dyybVar2 = dydmVar3.k;
                dypfVar2.i = dyybVar2;
                dypfVar2.b(dypfVar2.i);
                int iC = dypw.c(dypfVar2.getContext(), R.attr.ogContainerInternalAdditionalHorizontalSpacing);
                dybw dybwVar = new dybw(dypfVar2.getContext(), dynr.a(dydhVar3), new dybk() { // from class: dyov
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.dybk
                    public final void a(Object obj) {
                        int i = dypf.t;
                        dyqdVar.a().run();
                        dydm dydmVar4 = (dydm) dydhVar3;
                        dyif dyifVar3 = dydmVar4.e;
                        dydmVar4.b.h(obj);
                    }
                }, dyqdVar, exbgVar2, dyybVar2, iC, dyafVarB, true);
                RecyclerView recyclerView2 = dypfVar2.c;
                dypf.d(recyclerView2, dybwVar);
                MyAccountChip myAccountChip = dypfVar2.a;
                myAccountChip.b = dydhVar3;
                myAccountChip.b(dyybVar2);
                dyqs dyqsVar = new dyqs(new View.OnClickListener() { // from class: dypk
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i = MyAccountChip.c;
                        dsve dsveVar = new dsve(5);
                        dydm dydmVar4 = (dydm) dydhVar3;
                        dydmVar4.k.f(dsveVar, view);
                        Object objA = dydmVar4.b.a();
                        exbf exbfVar = (exbf) exbgVar2.toBuilder();
                        exbfVar.copyOnWrite();
                        exbg exbgVar3 = (exbg) exbfVar.instance;
                        exbgVar3.c = 9;
                        exbgVar3.b |= 1;
                        dydmVar4.f.a(objA, (exbg) exbfVar.build());
                        ((dydk) dydmVar4.d).a.a(view, objA);
                    }
                });
                dyqsVar.d = dyqdVar.b();
                dyqsVar.e = dyqdVar.a();
                myAccountChip.setOnClickListener(new dyqq(dyqsVar));
                dyix dyixVar = dyiiVar.g;
                dypfVar2.n = dyixVar;
                if (dypfVar2.n.b().g()) {
                    Context context = dypfVar2.getContext();
                    dypfVar2.n.b().c();
                    string = context.getString(R.string.og_collapse_account_list_a11y);
                } else {
                    string = null;
                }
                if (dypfVar2.n.b().g()) {
                    Context context2 = dypfVar2.getContext();
                    dypfVar2.n.b().c();
                    string2 = context2.getString(R.string.og_expand_account_list_a11y);
                } else {
                    string2 = null;
                }
                SelectedAccountView selectedAccountView2 = dypfVar2.b;
                AccountParticleDisc accountParticleDisc = selectedAccountView2.i;
                accountParticleDisc.h();
                dxyj dxyjVar = dydmVar3.i;
                dxxk dxxkVar = dydmVar3.c;
                if (dyixVar.e()) {
                    ejwi ejwiVar = dyafVarB.a;
                    if (ejwiVar.g()) {
                        dyag dyagVar = new dyag(dyafVarB);
                        dyak dyakVar = (dyak) ejwiVar.c();
                        selectedAccountView = selectedAccountView2;
                        dyagVar.b(dyah.a(dyakVar.a, ejud.a, dyakVar.c));
                        dyafVarB = dyagVar.a();
                    }
                } else {
                    selectedAccountView = selectedAccountView2;
                }
                selectedAccountView.j(dxyjVar, dxxkVar, dyafVarB, new dyac() { // from class: dyow
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.dyac
                    public final String a(String str) {
                        return dypfVar2.getContext().getString(R.string.og_signed_in_as_account, str);
                    }
                }, string, string2);
                accountParticleDisc.g(dyybVar2);
                int i = ekgb.d;
                ekfw ekfwVar = new ekfw();
                dypfVar2.q = dyiiVar.h;
                if (dypfVar2.q.g()) {
                    ekfwVar.h(new dykh(dypfVar2.getContext(), lvjVarQ, (dyaj) dypfVar2.q.c()));
                }
                ejwi ejwiVar2 = dyiiVar.d;
                if (ejwiVar2.g()) {
                    ejwiVar2.c();
                    if (dcdt.a.h(dypfVar2.getContext(), 223900000) == 0) {
                        dydhVar2 = dydhVar3;
                        dypf dypfVar3 = dypfVar2;
                        dydmVar2 = dydmVar3;
                        final dynb dynbVar = new dynb(dydiVar, dyybVar2, ejwiVar2.c(), accountParticleDisc, dypfVar2.getResources().getDimensionPixelSize(R.dimen.account_menu_header_signed_in_disc_size), dyqdVar, dxxkVar, ejud.a);
                        View.OnAttachStateChangeListener dynaVar = new dyna(dynbVar, new dxye() { // from class: dymy
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.dxye
                            public final void a() {
                                final dynb dynbVar2 = dynbVar;
                                dyrf.a(new Runnable() { // from class: dymz
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        dxza dxzaVar = dxza.OBAKE;
                                        final dynb dynbVar3 = dynbVar2;
                                        AccountParticleDisc accountParticleDisc2 = dynbVar3.a;
                                        Drawable drawable = null;
                                        if (!dxzaVar.equals(accountParticleDisc2.c())) {
                                            accountParticleDisc2.setOnClickListener(null);
                                            accountParticleDisc2.setClickable(false);
                                            accountParticleDisc2.setContentDescription(null);
                                            int[] iArr = ley.a;
                                            accountParticleDisc2.setImportantForAccessibility(4);
                                            accountParticleDisc2.setBackground(null);
                                            return;
                                        }
                                        dyqs dyqsVar2 = new dyqs(new View.OnClickListener() { // from class: dymx
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // android.view.View.OnClickListener
                                            public final void onClick(View view) {
                                                dsve dsveVar = new dsve(5);
                                                dynb dynbVar4 = dynbVar3;
                                                dynbVar4.b.f(dsveVar, view);
                                                Object objA = dynbVar4.e.a();
                                                dynd dyndVar = (dynd) dynbVar4.c;
                                                dxxk dxxkVar2 = dynbVar4.g;
                                                ejwl.l(dyndVar.a(objA, dxxkVar2));
                                                etzr etzrVar = (etzr) etzt.a.createBuilder();
                                                int i2 = etzq.PRIVACY_PROFILE_PICTURE_SCREEN.rz;
                                                etzrVar.copyOnWrite();
                                                etzt etztVar = (etzt) etzrVar.instance;
                                                etztVar.b |= 1;
                                                etztVar.c = i2;
                                                etzrVar.copyOnWrite();
                                                ((etzt) etzrVar.instance).a().put("hostId", "ogb");
                                                dyat.b(view, dxxkVar2.c(objA), (etzt) etzrVar.build());
                                            }
                                        });
                                        dyqd dyqdVar2 = dynbVar3.d;
                                        dyqsVar2.d = dyqdVar2.b();
                                        dyqsVar2.e = dyqdVar2.a();
                                        accountParticleDisc2.setOnClickListener(new dyqq(dyqsVar2));
                                        accountParticleDisc2.setContentDescription(accountParticleDisc2.getResources().getString(R.string.og_obake_feature_a11y));
                                        int[] iArr2 = ley.a;
                                        accountParticleDisc2.setImportantForAccessibility(1);
                                        int iB = dyqw.b(accountParticleDisc2.getContext());
                                        if (iB != 0) {
                                            drawable = accountParticleDisc2.getContext().getDrawable(iB);
                                            if (drawable instanceof RippleDrawable) {
                                                ((RippleDrawable) drawable).setRadius(dynbVar3.f / 2);
                                            }
                                        }
                                        accountParticleDisc2.setBackground(drawable);
                                    }
                                });
                            }
                        });
                        AccountParticleDisc accountParticleDisc2 = dynbVar.a;
                        int[] iArr = ley.a;
                        if (accountParticleDisc2.isAttachedToWindow()) {
                            dynaVar.onViewAttachedToWindow(accountParticleDisc2);
                        }
                        accountParticleDisc2.addOnAttachStateChangeListener(dynaVar);
                        ?? C = ejwiVar2.c();
                        Context context3 = dypfVar3.getContext();
                        ejwiVar2.c();
                        Context context4 = dypfVar3.getContext();
                        recyclerView = recyclerView2;
                        TypedArray typedArrayObtainStyledAttributes = context4.obtainStyledAttributes(null, dyno.a, R.attr.ogAccountMenuStyle, R.style.OneGoogle_AccountMenu_DayNight);
                        try {
                            typedArrayObtainStyledAttributes.getColor(4, dynn.a(context4, R.color.og_background_light));
                            int color = typedArrayObtainStyledAttributes.getColor(10, dynn.a(context4, R.color.og_default_icon_color_light));
                            typedArrayObtainStyledAttributes.getColor(11, dynn.a(context4, R.color.og_incognito_top_tight_icon_color_light));
                            typedArrayObtainStyledAttributes.getColor(8, dynn.a(context4, R.color.og_menu_title_color_light));
                            typedArrayObtainStyledAttributes.getColor(9, dynn.a(context4, R.color.google_white));
                            ku.a(context4, typedArrayObtainStyledAttributes.getResourceId(2, R.drawable.googlelogo_standard_color_74x24_vd));
                            typedArrayObtainStyledAttributes.recycle();
                            ekfwVar.h(new dync(C, dxxkVar, dyqw.a(context3, R.drawable.ic_camera_18px_obake_icon_14px, color)));
                            dypfVar = dypfVar3;
                        } catch (Throwable th) {
                            typedArrayObtainStyledAttributes.recycle();
                            throw th;
                        }
                    } else {
                        recyclerView = recyclerView2;
                        dydhVar2 = dydhVar3;
                        dypfVar = dypfVar2;
                        dydmVar2 = dydmVar3;
                    }
                }
                ekgb ekgbVarG = ekfwVar.g();
                if (!ekgbVarG.isEmpty()) {
                    accountParticleDisc.n(new dxzr(ekgbVarG, lvjVarQ));
                }
                dypfVar.c(dypfVar.n.e());
                dymv dymvVar = ((dyii) dydmVar2.e).o;
                dyfx dyfxVar = new dyfx(dypfVar.getContext(), ((dydm) dypfVar.o).b, dypfVar.f, dypfVar.l, dypfVar.i, iC);
                RecyclerView recyclerView3 = dypfVar.d;
                dypf.d(recyclerView3, dyfxVar);
                dypfVar.g(dydhVar2, dybwVar, dyfxVar);
                dyom dyomVar = new dyom(dydhVar2, dypfVar.getContext(), lvjVarQ);
                dyomVar.b();
                dyomVar.c();
                dyomVar.d = new dydq(dydhVar2).a();
                dyoi dyoiVar = (dyoi) dyomVar.a();
                dypf.d((RecyclerView) dypfVar.findViewById(R.id.cards_and_actions), dypfVar.a(dyoiVar.a, dymvVar, iC));
                dypf.d((RecyclerView) dypfVar.findViewById(R.id.common_actions), dypfVar.a(dyoiVar.b, dymvVar, dypw.c(dypfVar.getContext(), R.attr.ogContainerExternalHorizontalSpacing) + iC));
                dyom dyomVar2 = new dyom(dydhVar2, dypfVar.getContext(), lvjVarQ);
                dyomVar2.f = true;
                dyol dyolVarA = dyomVar2.a();
                RecyclerView recyclerView4 = (RecyclerView) dypfVar.findViewById(R.id.og_top_cards);
                dyfx dyfxVarA = dypfVar.a(((dyoi) dyolVarA).a, dymvVar, iC);
                dypf.d(recyclerView4, dyfxVarA);
                recyclerView.v(dypf.h(recyclerView));
                dydi dydiVar2 = dydmVar2.b;
                dyoz dyozVar = new dyoz(dybwVar, recyclerView3, dypf.h(recyclerView3));
                dypa dypaVar = new dypa(dypfVar, dybwVar, dyfxVar);
                dypb dypbVar = new dypb(dypfVar, dyfxVarA, recyclerView4);
                recyclerView4.setFocusable(false);
                View.OnAttachStateChangeListener dypcVar = new dypc(dypfVar, dydiVar2, dybwVar, dyozVar, dypaVar, dyfxVar, dyfxVarA, dypbVar);
                dypfVar.addOnAttachStateChangeListener(dypcVar);
                int[] iArr2 = ley.a;
                if (dypfVar.isAttachedToWindow()) {
                    dypcVar.onViewAttachedToWindow(dypfVar);
                }
                dypfVar.setId(R.id.og_has_selected_content);
                return dypfVar;
            }
        };
        this.j = new dzcx() { // from class: dynz
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.dzcx
            public final View a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
                dypj dypjVar = new dypj(layoutInflater.getContext());
                lvj lvjVarQ = dzdbVar.Q();
                ejwl.a(false);
                MaterialButton materialButton = (MaterialButton) dypjVar.findViewById(R.id.turn_off_incognito_button);
                final dydh dydhVar2 = dydhVar;
                dydm dydmVar2 = (dydm) dydhVar2;
                dyiy dyiyVar = (dyiy) ((dyii) dydmVar2.e).b.c();
                materialButton.setText(dyiyVar.b());
                dypjVar.getContext();
                materialButton.d(dyiyVar.c());
                final exbg exbgVar2 = exbgVar;
                dyqs dyqsVar = new dyqs(new View.OnClickListener() { // from class: dypi
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        dydm dydmVar3 = (dydm) dydhVar2;
                        exbf exbfVar = (exbf) exbgVar2.toBuilder();
                        exbfVar.copyOnWrite();
                        exbg exbgVar3 = (exbg) exbfVar.instance;
                        exbgVar3.c = 7;
                        exbgVar3.b |= 1;
                        ((dywa) dydmVar3.f).b(3, null, (exbg) exbfVar.build());
                    }
                });
                dyqd dyqdVar = dyodVar;
                dyqsVar.d = dyqdVar.b();
                dyqsVar.e = dyqdVar.a();
                materialButton.setOnClickListener(new dyqq(dyqsVar));
                dyom dyomVar = new dyom(dydhVar2, dypjVar.getContext(), lvjVarQ);
                dydq dydqVar = new dydq(dydhVar2);
                dydqVar.b();
                dyomVar.d = dydqVar.a();
                lvv lvyVar = ((dyoi) dyomVar.a()).b;
                Context context = dypjVar.getContext();
                if (lvyVar == null) {
                    lvyVar = new lvy();
                }
                dyfx dyfxVar = new dyfx(context, dydmVar2.b, lvyVar, dyqdVar, dydmVar2.k, dypw.c(dypjVar.getContext(), R.attr.ogContainerInternalAdditionalHorizontalSpacing) + dypw.c(dypjVar.getContext(), R.attr.ogContainerExternalHorizontalSpacing));
                RecyclerView recyclerView = dypjVar.a;
                dyra.a(recyclerView, dyfxVar);
                recyclerView.setNestedScrollingEnabled(false);
                dypjVar.getContext();
                recyclerView.ao(new LinearLayoutManager());
                return dypjVar;
            }
        };
        this.k = new dzcx() { // from class: dyoa
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.dzcx
            public final View a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
                FrameLayout frameLayout = (FrameLayout) layoutInflater.inflate(R.layout.og_loading_indicator, viewGroup, false);
                frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, viewGroup.getContext().getResources().getDimensionPixelSize(R.dimen.og_account_menu_loading_height)));
                frameLayout.setPadding(0, 0, 0, viewGroup.getContext().getResources().getDimensionPixelOffset(R.dimen.og_dialog_header_close_button_size));
                return frameLayout;
            }
        };
        this.b = new dyoe(this);
        dyof dyofVar = new dyof(this, dydhVar);
        dyof dyofVar2 = dzdbVar.ap;
        if (dyofVar2 != null && dzdbVar.aj) {
            dyofVar2.b();
        }
        dzdbVar.ap = dyofVar;
        if (dzdbVar.aj) {
            dyofVar.a();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final dyaf b(dydh dydhVar, lvj lvjVar) {
        ejud ejudVar = ejud.a;
        ejwi ejwiVar = ((dyii) ((dydm) dydhVar).e).h;
        if (ejwiVar == null) {
            throw new NullPointerException("Null criticalAlertFeature");
        }
        dyag dyagVarA = dyaf.a();
        dyagVarA.b(dyah.a(lvjVar, ejudVar, ejwiVar));
        return dyagVarA.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static /* synthetic */ View c(LayoutInflater layoutInflater) {
        View view = new View(layoutInflater.getContext());
        view.setVisibility(8);
        return view;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a() {
        int i;
        ExpandableDialogView expandableDialogView;
        dydm dydmVar = (dydm) this.a;
        dydi dydiVar = dydmVar.b;
        if (dydiVar.e()) {
            ejwi ejwiVar = dydmVar.h;
            i = dydiVar.b().isEmpty() ? 3 : dydiVar.a() != null ? 5 : 4;
        } else {
            i = 1;
        }
        int i2 = this.m;
        if (i != i2) {
            this.m = i;
            ejwl.l(true);
            int i3 = i - 1;
            dzcx dzcxVar = i3 != 0 ? i3 != 3 ? this.e : this.f : this.l;
            if (dzcxVar == null) {
                throw new NullPointerException("Null headerViewProvider");
            }
            dzcx dzcxVar2 = i3 != 0 ? i3 != 1 ? i3 != 2 ? i3 != 3 ? this.i : this.h : this.g : this.j : this.k;
            if (dzcxVar2 == null) {
                throw new NullPointerException("Null contentViewProvider");
            }
            dzcx dzcxVar3 = i == 1 ? this.l : this.d;
            if (dzcxVar3 == null) {
                throw new NullPointerException("Null footerViewProvider");
            }
            int iA = i3 != 1 ? i3 != 2 ? i3 != 3 ? R.string.og_account_and_settings : R.string.og_choose_an_account_title : R.string.og_sign_in_ : ((dyiy) ((dyii) dydmVar.e).b.c()).a();
            dzdb dzdbVar = this.c;
            dzbt dzbtVar = new dzbt(dzcxVar, dzcxVar2, dzcxVar3, iA);
            ecem.c();
            dzdbVar.al = dzbtVar;
            ExpandableDialogView expandableDialogView2 = dzdbVar.am;
            if (expandableDialogView2 != null) {
                dzdbVar.aV(dzbtVar, expandableDialogView2);
            }
            Dialog dialog = dzdbVar.d;
            if (dialog != null) {
                dialog.setTitle(dzbtVar.d);
            }
        }
        if (i2 == 0) {
            dzdb dzdbVar2 = this.c;
            ecem.c();
            SparseArray sparseArray = dzdbVar2.ak;
            if (sparseArray == null || (expandableDialogView = dzdbVar2.am) == null) {
                return;
            }
            expandableDialogView.restoreHierarchyState(sparseArray);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(int i) {
        dydm dydmVar = (dydm) this.a;
        Object objA = dydmVar.b.a();
        exbf exbfVar = (exbf) exbg.a.createBuilder();
        exbfVar.copyOnWrite();
        exbg exbgVar = (exbg) exbfVar.instance;
        exbgVar.d = 1;
        exbgVar.b |= 2;
        exbfVar.copyOnWrite();
        exbg exbgVar2 = (exbg) exbfVar.instance;
        exbgVar2.f = 8;
        exbgVar2.b |= 32;
        exbfVar.copyOnWrite();
        exbg exbgVar3 = (exbg) exbfVar.instance;
        exbgVar3.e = 3;
        exbgVar3.b = 8 | exbgVar3.b;
        exbfVar.copyOnWrite();
        exbg exbgVar4 = (exbg) exbfVar.instance;
        exbgVar4.c = i - 1;
        exbgVar4.b |= 1;
        dydmVar.f.a(objA, (exbg) exbfVar.build());
    }
}
