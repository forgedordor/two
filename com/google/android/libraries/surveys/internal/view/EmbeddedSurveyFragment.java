package com.google.android.libraries.surveys.internal.view;

import android.app.Activity;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import com.google.android.apps.messaging.R;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.snackbar.Snackbar;
import defpackage.ea;
import defpackage.ecpo;
import defpackage.ecqb;
import defpackage.ecqk;
import defpackage.ecql;
import defpackage.ecqp;
import defpackage.ecqu;
import defpackage.ecrq;
import defpackage.ecrw;
import defpackage.ecrz;
import defpackage.ecse;
import defpackage.ecsj;
import defpackage.ecsk;
import defpackage.ecsl;
import defpackage.ecuw;
import defpackage.ecvr;
import defpackage.ecvt;
import defpackage.ecvu;
import defpackage.ecwa;
import defpackage.ecwe;
import defpackage.expi;
import defpackage.expq;
import defpackage.exqw;
import defpackage.fblh;
import defpackage.fr;
import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes5.dex */
public class EmbeddedSurveyFragment extends ea implements ecvr, ecvt {
    private ecvu a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r9v11, resolved type: java.lang.String */
    /* JADX DEBUG: Multi-variable search result rejected for r9v21, resolved type: java.lang.String */
    /* JADX DEBUG: Multi-variable search result rejected for r9v7, resolved type: java.lang.String */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0236  */
    @Override // defpackage.ea
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View M(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws Resources.NotFoundException {
        boolean z;
        int i;
        View view;
        ecsl ecslVar;
        ecpo ecpoVar;
        expq expqVar;
        ecqp ecqpVar;
        String str;
        exqw exqwVar;
        ecpo ecpoVar2;
        ecqu ecquVar;
        Bundle bundle2;
        Bundle bundle3 = this.m;
        ecqp ecqpVar2 = bundle != null ? (ecqp) bundle.getParcelable("Answer") : (ecqp) bundle3.getParcelable("Answer");
        String string = bundle3.getString("TriggerId");
        byte[] byteArray = bundle3.getByteArray("SurveyPayload");
        expq expqVar2 = byteArray != null ? (expq) ecse.c(expq.a, byteArray) : null;
        byte[] byteArray2 = bundle3.getByteArray("SurveySession");
        exqw exqwVar2 = byteArray2 != null ? (exqw) ecse.c(exqw.a, byteArray2) : null;
        if (string == null || expqVar2 == null || expqVar2.g.size() == 0 || ecqpVar2 == null) {
            z = true;
            i = 2;
            view = null;
            ecslVar = null;
        } else if (exqwVar2 == null) {
            z = true;
            i = 2;
            view = null;
            ecslVar = null;
        } else {
            ecsk ecskVar = new ecsk();
            ecskVar.n = (byte) (ecskVar.n | 2);
            ecskVar.a(false);
            ecskVar.b(false);
            ecskVar.d(0);
            ecskVar.c(false);
            ecskVar.m = new Bundle();
            ecskVar.a = expqVar2;
            ecskVar.b = ecqpVar2;
            ecskVar.f = exqwVar2;
            ecskVar.e = string;
            ecskVar.b(bundle != null ? bundle.getBoolean("IsSubmitting") : bundle3.getBoolean("IsSubmitting", false));
            if (bundle3.containsKey("LogoResId")) {
                ecskVar.d = Integer.valueOf(bundle3.getInt("LogoResId", 0));
            }
            if (bundle3.containsKey("keepNextButtonForLastQuestion")) {
                ecskVar.c(bundle3.getBoolean("keepNextButtonForLastQuestion", false));
            }
            ecskVar.h = bundle != null ? Integer.valueOf(bundle.getInt("CurrentQuestionIndexForViewPager")) : null;
            if (bundle != null) {
                Bundle bundle4 = bundle.getBundle("SingleSelectOrdinalAnswerMappings");
                if (bundle4 == null) {
                    bundle4 = new Bundle();
                }
                ecskVar.m = bundle4;
            }
            ecpo ecpoVar3 = (ecpo) bundle3.getSerializable("SurveyCompletionCode");
            if (ecpoVar3 == null) {
                throw new NullPointerException("Null surveyCompletionStyle");
            }
            ecskVar.i = ecpoVar3;
            ecskVar.a(true);
            ecqu ecquVar2 = ecqu.EMBEDDED;
            if (ecquVar2 == null) {
                throw new NullPointerException("Null surveyStyle");
            }
            ecskVar.l = ecquVar2;
            ecskVar.d(bundle3.getInt("StartingQuestionIndex"));
            if (ecskVar.n != 31 || (expqVar = ecskVar.a) == null || (ecqpVar = ecskVar.b) == null || (str = ecskVar.e) == null || (exqwVar = ecskVar.f) == null || (ecpoVar2 = ecskVar.i) == null || (ecquVar = ecskVar.l) == null || (bundle2 = ecskVar.m) == null) {
                StringBuilder sb = new StringBuilder();
                if (ecskVar.a == null) {
                    sb.append(" surveyPayload");
                }
                if (ecskVar.b == null) {
                    sb.append(" answer");
                }
                if ((ecskVar.n & 1) == 0) {
                    sb.append(" isSubmitting");
                }
                if ((ecskVar.n & 2) == 0) {
                    sb.append(" ignoreFirstQuestion");
                }
                if (ecskVar.e == null) {
                    sb.append(" triggerId");
                }
                if (ecskVar.f == null) {
                    sb.append(" surveySession");
                }
                if ((ecskVar.n & 4) == 0) {
                    sb.append(" startingQuestionIndex");
                }
                if (ecskVar.i == null) {
                    sb.append(" surveyCompletionStyle");
                }
                if ((ecskVar.n & 8) == 0) {
                    sb.append(" hideCloseButton");
                }
                if ((ecskVar.n & 16) == 0) {
                    sb.append(" keepNextButtonForLastQuestion");
                }
                if (ecskVar.l == null) {
                    sb.append(" surveyStyle");
                }
                if (ecskVar.m == null) {
                    sb.append(" singleSelectOrdinalAnswerMappings");
                }
                throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
            }
            view = null;
            z = true;
            i = 2;
            ecslVar = new ecsl(expqVar, ecqpVar, ecskVar.c, ecskVar.d, str, exqwVar, ecskVar.g, ecskVar.h, ecpoVar2, ecskVar.j, ecskVar.k, ecquVar, bundle2);
        }
        if (ecslVar == null) {
            Log.e("EmbeddedSurveyFragment", "Required EXTRAS not found in the intent, bailing out.");
            return view;
        }
        ecwa ecwaVar = new ecwa(layoutInflater, I(), this, ecslVar);
        this.a = ecwaVar;
        ecwaVar.b.add(this);
        Object obj = this.a;
        final ecwa ecwaVar2 = (ecwa) obj;
        if (ecwaVar2.j) {
            ecsl ecslVar2 = (ecsl) ecwaVar2.k;
            if (ecslVar2.l == ecqu.EMBEDDED && ((ecpoVar = ecslVar2.i) == ecpo.TOAST || ecpoVar == ecpo.SILENT)) {
                ((ecqb) obj).p(R.id.survey_main_scroll_view).setVisibility(8);
            } else {
                ecsl ecslVar3 = (ecsl) ecwaVar2.k;
                ecqu ecquVar3 = ecslVar3.l;
                ecqu ecquVar4 = ecqu.EMBEDDED;
                boolean z2 = (ecquVar3 == ecquVar4 && ecslVar3.h == null) ? z : false;
                expq expqVar3 = ecwaVar2.c;
                expi expiVar = expqVar3.c;
                if (expiVar == null) {
                    expiVar = expi.a;
                }
                boolean z3 = expiVar.b;
                ecqk ecqkVarF = ecwaVar2.f();
                if (!z3 || z2) {
                    ecql.a.e(ecqkVarF);
                }
                if (ecquVar3 == ecquVar4) {
                    ecqb ecqbVar = (ecqb) obj;
                    FrameLayout frameLayout = (FrameLayout) ecqbVar.p(R.id.fl_card_container);
                    frameLayout.setClipToPadding(false);
                    frameLayout.setClipChildren(false);
                    frameLayout.setPadding(0, ecqbVar.a.getResources().getDimensionPixelOffset(R.dimen.card_container_top_padding), 0, 0);
                    MaterialCardView materialCardView = ecwaVar2.h;
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) materialCardView.getLayoutParams();
                    layoutParams.width = -1;
                    layoutParams.gravity = 8388659;
                    materialCardView.setLayoutParams(layoutParams);
                }
                if (ecquVar3 != ecquVar4) {
                    MaterialCardView materialCardView2 = ecwaVar2.h;
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) materialCardView2.getLayoutParams();
                    if (ecrq.d(materialCardView2.getContext())) {
                        layoutParams2.width = -2;
                    } else {
                        layoutParams2.width = ecrq.a(materialCardView2.getContext());
                    }
                    materialCardView2.setLayoutParams(layoutParams2);
                }
                ecqp ecqpVar3 = ecwaVar2.f;
                final String str2 = TextUtils.isEmpty(ecqpVar3.b) ? view : ecqpVar3.b;
                ecqb ecqbVar2 = (ecqb) obj;
                ImageButton imageButton = (ImageButton) ecqbVar2.p(R.id.survey_close_button);
                imageButton.setImageDrawable(ecrw.f(ecqbVar2.o()));
                imageButton.setOnClickListener(new View.OnClickListener() { // from class: ecvx
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        ecsc ecscVar = new ecsc();
                        ecwa ecwaVar3 = ecwaVar2;
                        ecwaVar3.j(6);
                        ecse.h(ecwaVar3.i);
                        Iterator it = ecwaVar3.q().iterator();
                        while (it.hasNext()) {
                            ((ecvt) it.next()).r();
                        }
                        ecsb.d(ecscVar, ecwaVar3.o(), str2);
                    }
                });
                ecqbVar2.p(R.id.survey_main_scroll_view).setFocusable(false);
                boolean zD = ecwaVar2.d();
                LayoutInflater layoutInflater2 = ecwaVar2.d;
                LinearLayout linearLayout = ecwaVar2.i;
                layoutInflater2.inflate(R.layout.survey_controls, linearLayout);
                ecsj ecsjVar = ecrz.c;
                if (ecrz.b(fblh.c(ecrz.b))) {
                    ecwaVar2.c(zD);
                } else if (!zD) {
                    ecwaVar2.c(false);
                }
                if (ecquVar3 == ecquVar4) {
                    Integer num = ecslVar3.h;
                    if (num == null || num.intValue() == 0) {
                        ecwaVar2.h(str2);
                    } else {
                        ecwaVar2.k();
                    }
                } else {
                    expi expiVar2 = expqVar3.c;
                    if (expiVar2 == null) {
                        expiVar2 = expi.a;
                    }
                    if (expiVar2.b) {
                        ecwaVar2.k();
                    } else {
                        ecwaVar2.h(str2);
                    }
                }
                Integer num2 = ecslVar3.h;
                final String str3 = str2;
                ecwe ecweVar = new ecwe(ecwaVar2.m, expqVar3, ecslVar3.d, false, ecuw.b(false, expqVar3, ecqpVar3), ecslVar3.i, ecslVar3.g);
                ecwaVar2.e = (SurveyViewPager) ecqbVar2.p(R.id.survey_viewpager);
                SurveyViewPager surveyViewPager = ecwaVar2.e;
                surveyViewPager.l = ecwaVar2.l;
                surveyViewPager.j(ecweVar);
                ecwaVar2.e.setImportantForAccessibility(i);
                if (num2 != null) {
                    ecwaVar2.e.k(num2.intValue());
                }
                if (zD) {
                    ecwaVar2.i();
                }
                linearLayout.setVisibility(0);
                linearLayout.forceLayout();
                if (zD) {
                    ((MaterialButton) ecqbVar2.p(R.id.survey_next)).setOnClickListener(new View.OnClickListener() { // from class: ecvy
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            ecsc ecscVar = new ecsc();
                            ecwa ecwaVar3 = ecwaVar2;
                            ecwaVar3.a();
                            ecsb.e(ecscVar, ecwaVar3.o(), str3);
                        }
                    });
                }
                Iterator it = ecqbVar2.q().iterator();
                while (it.hasNext()) {
                    ((ecvt) it.next()).aW();
                }
                ecqbVar2.p(R.id.survey_close_button).setVisibility(z != ecslVar3.j ? 0 : 8);
                SurveyViewPager surveyViewPager2 = ecwaVar2.e;
                if (surveyViewPager2 != null && surveyViewPager2.A()) {
                    expi expiVar3 = expqVar3.c;
                    if (expiVar3 == null) {
                        expiVar3 = expi.a;
                    }
                    if (!expiVar3.b) {
                        ecwaVar2.j(2);
                    }
                }
            }
        }
        return ((ecqb) this.a).a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ecvl
    public final fr a() {
        return I();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ecvt
    public final void aV(String str) {
        Snackbar.q(fg().getWindow().findViewById(android.R.id.content), str, -1).i();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ecvl
    public final boolean aX() {
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ecvl
    public final boolean aY() {
        return this.a.d();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ecta
    public final void aZ() {
        this.a.c(false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ecvr
    public final /* bridge */ /* synthetic */ Activity b() {
        return super.G();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ecvl
    public final void f() {
        ImageButton imageButton = (ImageButton) ((ecqb) this.a).p(R.id.survey_close_button);
        if (imageButton != null) {
            imageButton.setVisibility(8);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ea
    public final void k(Bundle bundle) {
        SurveyViewPager surveyViewPager = ((ecwa) this.a).e;
        bundle.putInt("CurrentQuestionIndexForViewPager", surveyViewPager != null ? surveyViewPager.c : 0);
        bundle.putBoolean("IsSubmitting", ((ecwa) this.a).j);
        bundle.putParcelable("Answer", ((ecwa) this.a).f);
        bundle.putBundle("SingleSelectOrdinalAnswerMappings", ((ecwa) this.a).g);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ecta
    public final void p() {
        this.a.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ectb
    public final void q(boolean z, ea eaVar) {
        ecwa ecwaVar = (ecwa) this.a;
        if (ecwaVar.j || ecwe.m(eaVar) != ecwaVar.e.c || ((ecsl) ecwaVar.k).k) {
            return;
        }
        ecwaVar.b(z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ecta
    public final void t(boolean z) {
        this.a.b(z);
    }

    @Override // defpackage.ecvt
    public final void aW() {
    }

    @Override // defpackage.ecvl
    public final void e() {
    }

    @Override // defpackage.ecvt
    public final void r() {
    }

    @Override // defpackage.ecvt
    public final void s() {
    }
}
