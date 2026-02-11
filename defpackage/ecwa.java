package defpackage;

import android.app.Activity;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.apps.messaging.R;
import com.google.android.libraries.surveys.internal.view.SurveyViewPager;
import com.google.android.libraries.surveys.internal.view.SystemInfoDialogFragment;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ecwa extends ecqb implements ecvu {
    public final expq c;
    public final LayoutInflater d;
    public SurveyViewPager e;
    public final ecqp f;
    public final Bundle g;
    public final MaterialCardView h;
    public final LinearLayout i;
    public boolean j;
    public final ecvw k;
    public final ecvr l;
    public final fr m;
    private final ecqv n;
    private ekgp o;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ecwa(LayoutInflater layoutInflater, fr frVar, ecvr ecvrVar, ecvw ecvwVar) {
        this.a = layoutInflater.inflate(R.layout.survey_container, (ViewGroup) null, false);
        this.d = layoutInflater;
        this.m = frVar;
        ecsl ecslVar = (ecsl) ecvwVar;
        expq expqVar = ecslVar.a;
        this.c = expqVar;
        this.f = ecslVar.b;
        this.j = ecslVar.c;
        this.k = ecvwVar;
        this.l = ecvrVar;
        this.g = ecslVar.m;
        HashMap map = new HashMap();
        for (exqd exqdVar : expqVar.g) {
            if ((exqdVar.b & 1) != 0) {
                exqb exqbVar = exqdVar.k;
                if (!map.containsKey((exqbVar == null ? exqb.a : exqbVar).c)) {
                    exqb exqbVar2 = exqdVar.k;
                    map.put((exqbVar2 == null ? exqb.a : exqbVar2).c, Integer.valueOf(exqdVar.e - 1));
                }
            }
        }
        this.o = ekgp.j(map);
        this.n = new ecqv(o(), ecslVar.e, ecslVar.f);
        this.i = (LinearLayout) p(R.id.survey_container);
        this.h = (MaterialCardView) p(R.id.survey_overall_container);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void l() {
        if (this.e.B() || !ecuw.a(e(), this.c, this.f)) {
            n();
        } else {
            m(this.e.c + 1);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r11v5, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r6v1, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    private final void m(int i) {
        ecsj ecsjVar = ecrz.c;
        if (ecrz.b(fblh.c(ecrz.b))) {
            c(d());
        }
        int iA = exom.a(g().b);
        if (iA == 0) {
            throw null;
        }
        if (iA == 1) {
            Bundle bundle = this.g;
            String strValueOf = String.valueOf(g().d);
            exoz exozVarG = g();
            exow exowVar = (exozVarG.b == 2 ? (exoy) exozVarG.c : exoy.a).c;
            if (exowVar == null) {
                exowVar = exow.a;
            }
            bundle.putString(strValueOf, exowVar.d);
        }
        j(5);
        this.e.y(i);
        SurveyViewPager surveyViewPager = this.e;
        if (surveyViewPager == null || !surveyViewPager.C()) {
            exqd exqdVar = (exqd) this.c.g.get(e());
            String str = exqdVar.g.isEmpty() ? exqdVar.f : exqdVar.g;
            int size = exqdVar.h.size();
            String[] strArr = new String[size];
            String[] strArr2 = new String[size];
            for (int i2 = 0; i2 < size; i2++) {
                exre exreVar = (exre) exqdVar.h.get(i2);
                int i3 = exreVar.b;
                if (exrd.a(i3) == 3) {
                    exrb exrbVar = i3 == 2 ? (exrb) exreVar.c : exrb.a;
                    Bundle bundle2 = this.g;
                    int i4 = exrbVar.b;
                    String string = bundle2.getString(String.valueOf(i4));
                    if (string != null) {
                        strArr[i2] = exreVar.d;
                        strArr2[i2] = string;
                    } else {
                        Log.e("SurveyContainer", a.e(i4, "No single-select question with ordinal ", " was found."));
                    }
                }
            }
            this.e.z(TextUtils.replace(str, strArr, strArr2).toString());
        }
        i();
        this.e.v().Q.sendAccessibilityEvent(32);
        long j = ecse.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void n() {
        long j = ecse.a;
        j(5);
        this.j = true;
        b(false);
        Iterator it = q().iterator();
        while (it.hasNext()) {
            ((ecvt) it.next()).s();
        }
        ecsj ecsjVar = ecrz.c;
        if (!ecrz.c(fblk.b(ecrz.b))) {
            this.e.x();
            return;
        }
        ecvw ecvwVar = this.k;
        if (((ecsl) ecvwVar).i == ecpo.CARD) {
            this.e.x();
            return;
        }
        p(R.id.survey_main_scroll_view).setVisibility(8);
        for (ecvt ecvtVar : q()) {
            exoc exocVar = this.c.d;
            if (exocVar == null) {
                exocVar = exoc.b;
            }
            ecvtVar.aV(exocVar.c);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v35, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r3v1, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.ecvu
    public final void a() {
        int iA;
        int iA2;
        int iA3;
        SurveyViewPager surveyViewPager = this.e;
        if (surveyViewPager != null && surveyViewPager.A()) {
            expi expiVar = this.c.c;
            if (expiVar == null) {
                expiVar = expi.a;
            }
            if (!expiVar.b) {
                j(3);
            }
        }
        ecse.h(this.i);
        k();
        ecqk ecqkVarF = f();
        expq expqVar = this.c;
        int iA4 = exqc.a(((exqd) expqVar.g.get(e())).i);
        if (iA4 == 0) {
            iA4 = 1;
        }
        int i = iA4 - 2;
        if (i == 1) {
            exoz exozVarW = this.e.w();
            exow exowVar = (exozVarW.b == 2 ? (exoy) exozVarW.c : exoy.a).c;
            if (exowVar == null) {
                exowVar = exow.a;
            }
            int i2 = exowVar.c;
            ecql.a.h(ecqkVarF);
        } else if (i == 2) {
            ArrayList arrayList = new ArrayList();
            exoz exozVarW2 = this.e.w();
            Iterator<E> it = (exozVarW2.b == 3 ? (exop) exozVarW2.c : exop.a).b.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(((exow) it.next()).c - 1));
            }
            ecqd ecqdVar = ecql.a;
            ekgb.n(arrayList);
            ecqdVar.f(ecqkVarF);
        } else if (i == 3) {
            exoz exozVarW3 = this.e.w();
            exow exowVar2 = (exozVarW3.b == 4 ? (exot) exozVarW3.c : exot.a).c;
            if (exowVar2 == null) {
                exowVar2 = exow.a;
            }
            int i3 = exowVar2.c;
            ecql.a.g(ecqkVarF);
        } else if (i == 4) {
            ecql.a.a(ecqkVarF);
        }
        ecsj ecsjVar = ecrz.c;
        if (!ecrz.b(fblh.c(ecrz.b))) {
            exqd exqdVar = (exqd) expqVar.g.get(e());
            if (d() && (iA3 = exqc.a(exqdVar.i)) != 0 && iA3 == 5) {
                c(true);
            }
        }
        exoz exozVarW4 = this.e.w();
        if (exozVarW4 != null) {
            this.f.a = exozVarW4;
        }
        if (!ecrz.a()) {
            l();
            return;
        }
        SurveyViewPager surveyViewPager2 = this.e;
        if (surveyViewPager2 == null) {
            l();
            return;
        }
        exqd exqdVar2 = surveyViewPager2.v().a;
        exqb exqbVar = exqdVar2.k;
        if (exqbVar == null) {
            exqbVar = exqb.a;
        }
        if ((exqbVar.b & 1) != 0) {
            exqb exqbVar2 = exqdVar2.k;
            if (exqbVar2 == null) {
                exqbVar2 = exqb.a;
            }
            exno exnoVar = exqbVar2.d;
            if (exnoVar == null) {
                exnoVar = exno.a;
            }
            int iA5 = exnn.a(exnoVar.b);
            if (iA5 != 0 && iA5 == 5) {
                n();
                return;
            }
        }
        ecsj ecsjVar2 = ecrz.c;
        if (ecrz.c(fbkj.c(ecrz.b)) && (iA2 = exqc.a(exqdVar2.i)) != 0 && iA2 == 5) {
            exoz exozVarW5 = this.e.w();
            exow exowVar3 = (exozVarW5.b == 4 ? (exot) exozVarW5.c : exot.a).c;
            if (exowVar3 == null) {
                exowVar3 = exow.a;
            }
            int iA6 = new ecqa().a(this.o, expqVar.g.size(), exowVar3.c, exqdVar2);
            if (iA6 == -1) {
                l();
                return;
            } else if (iA6 - 1 == expqVar.g.size()) {
                n();
                return;
            } else {
                ecwe ecweVar = (ecwe) this.e.b;
                m(ecweVar != null ? ecweVar.n(iA6) : 0);
                return;
            }
        }
        ecsj ecsjVar3 = ecrz.c;
        if (!ecrz.c(fbkj.b(ecrz.b)) || (iA = exqc.a(exqdVar2.i)) == 0 || iA != 3) {
            l();
            return;
        }
        exnj exnjVar = exnj.a;
        exnl exnlVar = (exqdVar2.c == 4 ? (exqz) exqdVar2.d : exqz.a).c;
        if (exnlVar == null) {
            exnlVar = exnl.a;
        }
        Iterator<E> it2 = exnlVar.b.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            exnj exnjVar2 = (exnj) it2.next();
            int i4 = exnjVar2.d;
            exoz exozVarW6 = this.e.w();
            exow exowVar4 = (exozVarW6.b == 2 ? (exoy) exozVarW6.c : exoy.a).c;
            if (exowVar4 == null) {
                exowVar4 = exow.a;
            }
            if (i4 == exowVar4.c) {
                exnjVar = exnjVar2;
                break;
            }
        }
        if (((exqdVar2.c == 4 ? (exqz) exqdVar2.d : exqz.a).b & 1) == 0 || (exnjVar.b & 1) == 0) {
            l();
            return;
        }
        exno exnoVar2 = exnjVar.g;
        if (exnoVar2 == null) {
            exnoVar2 = exno.a;
        }
        int iA7 = exnn.a(exnoVar2.b);
        int i5 = (iA7 != 0 ? iA7 : 1) - 2;
        if (i5 != 2) {
            if (i5 != 3) {
                l();
                return;
            } else {
                n();
                return;
            }
        }
        exno exnoVar3 = exnjVar.g;
        if (exnoVar3 == null) {
            exnoVar3 = exno.a;
        }
        String str = exnoVar3.c;
        ecwe ecweVar2 = (ecwe) this.e.b;
        if (ecweVar2 != null && this.o.containsKey(str)) {
            iN = ecweVar2.n(((Integer) this.o.get(str)).intValue());
        }
        m(iN);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ecvu
    public final void b(boolean z) {
        MaterialButton materialButton = (MaterialButton) p(R.id.survey_next);
        if (materialButton == null || materialButton.isEnabled() == z) {
            return;
        }
        materialButton.setEnabled(z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ecvu
    public final void c(boolean z) {
        MaterialButton materialButton = (MaterialButton) p(R.id.survey_next);
        if (materialButton != null) {
            materialButton.setVisibility(true != z ? 8 : 0);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ecvu
    public final boolean d() {
        return ecse.m(this.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int e() {
        SurveyViewPager surveyViewPager = this.e;
        if (surveyViewPager == null) {
            return 0;
        }
        int i = surveyViewPager.c;
        return ecrz.a() ? i + ((ecsl) this.k).g : i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ecqk f() {
        ecqh ecqhVar = new ecqh();
        ecsl ecslVar = (ecsl) this.k;
        ecqhVar.b(ecslVar.f.b);
        ecqhVar.d(ecslVar.e);
        ecqhVar.c(ecslVar.l);
        return ecqhVar.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final exoz g() {
        return this.f.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(final String str) throws Resources.NotFoundException {
        String str2;
        String str3;
        ecrv ecrvVar = new ecrv() { // from class: ecvz
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ecrv
            public final void a() {
                ecsc ecscVar = new ecsc();
                SystemInfoDialogFragment systemInfoDialogFragment = new SystemInfoDialogFragment();
                Bundle bundle = new Bundle(2);
                String str4 = str;
                bundle.putString("EXTRA_ACCOUNT_NAME", str4);
                ecwa ecwaVar = this.a;
                bundle.putBundle("EXTRA_PSD_BUNDLE", ecse.b(ecwaVar.f.c));
                systemInfoDialogFragment.at(bundle);
                fr frVar = ecwaVar.m;
                systemInfoDialogFragment.s(frVar, "com.google.android.libraries.surveys.internal.view.SystemInfoDialogFragment");
                frVar.al();
                ecsb.c(ecscVar, ecwaVar.o(), str4);
            }
        };
        expq expqVar = this.c;
        expk expkVar = expqVar.i;
        if (expkVar == null) {
            expkVar = expk.a;
        }
        String str4 = null;
        if ((expkVar.b & 1) == 0) {
            str2 = null;
        } else {
            expk expkVar2 = expqVar.i;
            if (expkVar2 == null) {
                expkVar2 = expk.a;
            }
            if (expkVar2.c.length() > 0) {
                expk expkVar3 = expqVar.i;
                if (expkVar3 == null) {
                    expkVar3 = expk.a;
                }
                str2 = expkVar3.c;
            }
        }
        expk expkVar4 = expqVar.i;
        if (((expkVar4 == null ? expk.a : expkVar4).b & 2) == 0) {
            str3 = null;
        } else {
            if (expkVar4 == null) {
                expkVar4 = expk.a;
            }
            if (expkVar4.d.length() > 0) {
                expk expkVar5 = expqVar.i;
                if (expkVar5 == null) {
                    expkVar5 = expk.a;
                }
                str3 = expkVar5.d;
            }
        }
        expk expkVar6 = expqVar.i;
        if (((expkVar6 == null ? expk.a : expkVar6).b & 4) != 0) {
            if (expkVar6 == null) {
                expkVar6 = expk.a;
            }
            if (expkVar6.e.length() > 0) {
                expk expkVar7 = expqVar.i;
                if (expkVar7 == null) {
                    expkVar7 = expk.a;
                }
                str4 = expkVar7.e;
            }
        }
        ecrw.c((Activity) o(), (TextView) p(R.id.survey_controls_legal_text), str, str2, str3, str4, ecrvVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void i() {
        MaterialButton materialButton = (MaterialButton) p(R.id.survey_next);
        if (materialButton == null || !this.e.B()) {
            return;
        }
        materialButton.setText(R.string.survey_submit);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void j(int i) {
        ecqp ecqpVar = this.f;
        ecqpVar.g = i;
        this.n.a(ecqpVar, ecse.k(this.c));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void k() {
        p(R.id.survey_controls_divider).setVisibility(8);
        p(R.id.survey_controls_legal_text).setVisibility(8);
    }
}
