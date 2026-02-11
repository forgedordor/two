package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.shared.datamodel.data.MessageData;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import j$.util.Collection;
import j$.util.Objects;
import j$.util.function.Consumer$CC;
import java.util.function.Consumer;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class acyh implements adaq {
    public TextView a;
    private final bajh b;
    private final Context c;
    private final cssf d;
    private final fcsu e;
    private final fcsu f;
    private final fcsu g;
    private final fcsu h;
    private final fcsu i;
    private final fcsu j;
    private final fcsu k;
    private final fcsu l;
    private final fcsu m;
    private final fcsu n;
    private boolean o = false;
    private final arpr p;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public acyh(Context context, bajh bajhVar, cssf cssfVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, fcsu fcsuVar7, fcsu fcsuVar8, fcsu fcsuVar9, fcsu fcsuVar10, arpr arprVar) {
        this.c = context;
        this.b = bajhVar;
        this.d = cssfVar;
        this.e = fcsuVar;
        this.f = fcsuVar2;
        this.g = fcsuVar3;
        this.h = fcsuVar4;
        this.i = fcsuVar5;
        this.j = fcsuVar6;
        this.k = fcsuVar7;
        this.m = fcsuVar8;
        this.n = fcsuVar9;
        this.l = fcsuVar10;
        this.p = arprVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static void f(adan adanVar, String str, String str2, String str3) {
        adaj adajVar = (adaj) adanVar;
        adajVar.f = str;
        adajVar.E = str2;
        adajVar.D = str3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static void g(TextView textView, boolean z, int i, int i2) {
        if (true != z) {
            i = i2;
        }
        textView.setTextColor(eehg.b(textView, i));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0100  */
    @Override // defpackage.adaq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(adao adaoVar, boolean z) {
        String string;
        bbew bbewVarN;
        Typeface typefaceH = adaoVar.h();
        String strF = adaoVar.F();
        int i = R.attr.colorOnSurface;
        if (strF != null) {
            this.a.setText(adaoVar.F());
            TextView textView = this.a;
            textView.setTypeface(textView.getTypeface(), 2);
            if (((Boolean) this.n.b()).booleanValue()) {
                g(this.a, adaoVar.ab(), R.attr.colorOnSurfaceVariant, R.attr.colorOnSurface);
            }
        } else if (adaoVar.k().t() != akbl.c && adaoVar.o() != null) {
            ekhx ekhxVarO = adaoVar.o();
            ekhxVarO.getClass();
            if (ekhxVarO.isEmpty()) {
                this.a.setText(adaoVar.K());
                this.a.setTypeface(typefaceH, adaoVar.d());
                if (((Boolean) this.n.b()).booleanValue()) {
                    g(this.a, adaoVar.ab(), R.attr.colorOnSurfaceVariant, R.attr.colorOnSurface);
                }
            } else {
                TextView textView2 = this.a;
                if (adaoVar.k().c() == 1) {
                    string = this.c.getString(R.string.one_to_one_typing_indicator);
                } else {
                    ekhx ekhxVarO2 = adaoVar.o();
                    ekhxVarO2.getClass();
                    string = ekhxVarO2.size() == 1 ? this.c.getString(R.string.single_typing_indicators_in_group, ((bbcc) this.h.b()).a((ParticipantsTable.BindData) Collection.EL.stream(ekhxVarO2).findFirst().get(), false)) : this.c.getResources().getQuantityString(R.plurals.multiple_typing_indicators_in_groups, ekhxVarO2.size(), Integer.valueOf(ekhxVarO2.size()));
                }
                textView2.setText(string);
                TextView textView3 = this.a;
                typefaceH.getClass();
                textView3.setTypeface(typefaceH, true == typefaceH.isBold() ? 3 : 2);
                if (((Boolean) this.n.b()).booleanValue()) {
                    g(this.a, adaoVar.ab(), R.attr.colorSecondaryVariant, R.attr.colorSecondary);
                }
            }
        }
        this.a.setMaxLines(adaoVar.a());
        if (!((Boolean) this.n.b()).booleanValue()) {
            TextView textView4 = this.a;
            if (true == adaoVar.ab()) {
                i = R.attr.colorOnSurfaceVariant;
            }
            textView4.setTextColor(eehg.b(textView4, i));
        }
        if (adaoVar.R() && !this.o) {
            this.o = true;
            Context context = this.c;
            Resources resources = context.getResources();
            TextView textView5 = this.a;
            textView5.setPadding(textView5.getPaddingLeft(), this.a.getPaddingTop(), this.a.getPaddingRight() + resources.getDimensionPixelSize(R.dimen.snippet_rtl_right_padding), this.a.getPaddingBottom());
            this.a.setShadowLayer(kyy.a(resources, R.dimen.snippet_rtl_shadow_radius), 0.0f, 0.0f, context.getColor(R.color.snippet_rtl_shadow_color));
        }
        if (((apwp) this.k.b()).a() && adaoVar.p() != null && this.a.getParent() != null && this.a.getParent().getParent() != null) {
            View view = (View) this.a.getParent().getParent();
            Boolean boolP = adaoVar.p();
            boolP.getClass();
            view.setActivated(boolP.booleanValue());
        }
        if (!crxi.a() ? cmde.a().booleanValue() : ((cmdp) this.i.b()).a()) {
            if (craf.i && (bbewVarN = adaoVar.n()) != null) {
                bbewVarN.b().ifPresent(new Consumer() { // from class: acyg
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Consumer
                    /* renamed from: accept */
                    public final void z(Object obj) {
                        if (((ezds) obj).c == 2) {
                            this.a.a.setContentSensitivity(1);
                        }
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                        return Consumer$CC.$default$andThen(this, consumer);
                    }
                });
            }
        }
        acxr.a(this.a, adaoVar, this.p.a());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.adaq
    public final void c(View view) {
        this.a = (TextView) view.findViewById(R.id.conversation_snippet);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.adaq
    public final void d(adan adanVar, acyx acyxVar) throws Resources.NotFoundException {
        String string;
        boolean z;
        boolean z2;
        Context context = this.c;
        Resources resources = context.getResources();
        String strH = acyxVar.ai() ? acyxVar.H() : acyxVar.i() == 210 ? resources.getString(R.string.conversation_list_snippet_link) : (((arvu) this.m.b()).a() && byed.d(acyxVar.i())) ? resources.getString(R.string.conversation_list_snippet_deleted_message) : acyxVar.V();
        String strG = acyxVar.ai() ? acyxVar.G() : acyxVar.R();
        boolean zC = acxp.c(acyxVar);
        fcsu fcsuVar = this.m;
        adanVar.o((!((arvu) fcsuVar.b()).a() ? acyxVar.ai() : acyxVar.ai() || byed.d(acyxVar.i())) ? 0 : 2);
        adaj adajVar = (adaj) adanVar;
        adajVar.e = zC ? 1 : ((asgt) this.l.b()).a() ? 2 : 3;
        adajVar.L |= 2;
        adajVar.u = acyxVar.ai() && this.d.e();
        adajVar.L |= 2048;
        adajVar.l = zC ? cpdu.e(context) : cpdu.d(context);
        int i = acyxVar.i();
        boolean zA = acxp.a(acyxVar);
        String strA = this.b.a(acyxVar.S(), acyxVar.T(), acyxVar.F());
        boolean zB = bvdi.b(acyxVar.a());
        boolean zG = byed.g(i);
        boolean z3 = ((arvu) fcsuVar.b()).a() && byed.d(i);
        if (acyxVar.t().equals(akbl.c)) {
            String string2 = resources.getString(R.string.ask_parent_for_approval_snippet);
            f(adanVar, string2, string2, "");
            adanVar.o(2);
            adajVar.l = cpdu.e(context);
            return;
        }
        if (!TextUtils.isEmpty(strH)) {
            String strA2 = cssf.a(strH);
            if (((bvur) this.f.b()).k() && MessageData.ck(i)) {
                String string3 = resources.getString(((bwfx) this.e.b()).a());
                f(adanVar, string3, string3, "");
                return;
            }
            if (!zA) {
                z2 = false;
            } else if (!zB || strA == null) {
                z2 = true;
            } else {
                if (!zG) {
                    f(adanVar, resources.getString(R.string.snippet, strA, strA2), strA2, resources.getString(R.string.conversation_list_item_view_sent_from_other_prefix, strA));
                    return;
                }
                z2 = true;
            }
            if ((i == 0 || z2 || z3) && !acyxVar.ai()) {
                f(adanVar, strA2, strA2, "");
                return;
            } else {
                f(adanVar, resources.getString(R.string.snippet_from_you, strA2), strA2, resources.getString(R.string.conversation_list_item_view_sent_from_you_prefix));
                return;
            }
        }
        if (acyxVar.h() == 4) {
            String string4 = resources.getString(R.string.lighter_empty_snippet_v3, acyxVar.K());
            f(adanVar, string4, string4, "");
            return;
        }
        if (strG == null) {
            if (TextUtils.isEmpty(strH)) {
                adanVar.o(2);
                String string5 = bajh.e(acyxVar.i()) ? context.getString(R.string.mms_pending_download_default_snippet) : context.getString(R.string.no_message_preview_default_snippet);
                f(adanVar, string5, string5, "");
                return;
            }
            return;
        }
        if (TextUtils.isEmpty(acyxVar.X()) || acyxVar.u() != aonp.VMT_STATUS_COMPLETE) {
            if (acyxVar.E() != null) {
                strG = acyxVar.E();
            }
            if (acyxVar.ai()) {
                strG = acyxVar.G();
            }
            string = resources.getString(csru.a(strG));
        } else {
            string = acyxVar.X();
            string.getClass();
            ((ains) this.g.b()).c("Bugle.Vmt.TranscriptSnippet.Show.Count");
        }
        if (!zA) {
            z = false;
        } else {
            if (zB && strA != null && !zG) {
                f(adanVar, resources.getString(R.string.snippet, strA, string), string, resources.getString(R.string.conversation_list_item_view_sent_from_other_prefix, strA));
                return;
            }
            z = true;
        }
        if ((i == 0 || z) && !acyxVar.ai()) {
            f(adanVar, string, string, "");
        } else {
            f(adanVar, resources.getString(R.string.snippet_from_you, string), string, resources.getString(R.string.conversation_list_item_view_sent_from_you_prefix));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:24:0x008c  */
    @Override // defpackage.adaq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean e(adao adaoVar, adao adaoVar2) {
        if (TextUtils.equals(adaoVar2.K(), adaoVar.K()) && Objects.equals(adaoVar2.h(), adaoVar.h()) && adaoVar2.d() == adaoVar.d() && Objects.equals(adaoVar2.o(), adaoVar.o()) && (!this.p.a() || adaoVar.b() == adaoVar2.b())) {
            if (Objects.equals(adaoVar2.F(), adaoVar.F())) {
                if (!((apwp) this.k.b()).a()) {
                    if (!crxi.a() ? !(!cmde.a().booleanValue() || !craf.i) : ((cmdp) this.i.b()).a()) {
                        bbew bbewVarN = adaoVar.n();
                        boolean z = bbewVarN != null && bbewVarN.b().isPresent() && ((ezds) bbewVarN.b().get()).c == 2;
                        bbew bbewVarN2 = adaoVar2.n();
                        if (z != (bbewVarN2 != null && bbewVarN2.b().isPresent() && ((ezds) bbewVarN2.b().get()).c == 2)) {
                        }
                    }
                    return false;
                }
                if (Objects.equals(adaoVar2.p(), adaoVar.p())) {
                    if (adaoVar2.p() != null) {
                        Boolean boolP = adaoVar2.p();
                        boolP.getClass();
                        if (!boolP.booleanValue()) {
                        }
                    }
                }
            }
        }
        return true;
    }

    @Override // defpackage.adaq
    public final /* synthetic */ adao a(adao adaoVar) {
        return adaoVar;
    }
}
