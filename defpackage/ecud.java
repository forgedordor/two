package defpackage;

import android.app.Activity;
import android.app.FragmentTransaction;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import com.google.android.apps.messaging.R;
import com.google.android.libraries.surveys.internal.view.PlatformSystemInfoDialogFragment;
import com.google.android.libraries.surveys.internal.view.SystemInfoDialogFragment;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.snackbar.Snackbar;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ecud {
    public static ekgp a;
    public final ecuc b;
    public ecqp c;
    public Context d;
    public Activity e;
    public ecsx f;
    public expq g;
    public ecqr h;
    public exqw i;
    public ecvi j;
    public ecsn k;
    public boolean l;
    public String m;
    public String n;
    private View p;
    private ViewGroup q;
    private int s;
    private Integer t;
    private ecpo u;
    private String v;
    private boolean r = false;
    private boolean w = false;
    private boolean x = true;
    private boolean y = true;
    public int o = 0;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ecud(ecuc ecucVar) {
        this.b = ecucVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void m(final View.OnClickListener onClickListener, final String str) {
        ((MaterialButton) this.q.findViewById(R.id.survey_next)).setOnClickListener(new View.OnClickListener() { // from class: ectu
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ecsc ecscVar = new ecsc();
                onClickListener.onClick(view);
                ecsb.e(ecscVar, this.a.d, str);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void n() {
        ((LayoutInflater) this.d.getSystemService("layout_inflater")).inflate(R.layout.survey_controls, this.q);
        if (ecse.m(this.g)) {
            f(false);
            MaterialButton materialButton = (MaterialButton) this.q.findViewById(R.id.survey_next);
            if (materialButton != null && this.g.g.size() == 1 && !this.w) {
                materialButton.setText(R.string.survey_submit);
            }
            ecrq.e(this.q.findViewById(R.id.survey_controls_container), this.q.findViewById(R.id.survey_next), R.dimen.survey_button_accessibility_padding, 0);
        } else {
            this.q.findViewById(R.id.survey_next).setVisibility(8);
        }
        this.q.findViewById(R.id.survey_controls_divider).setVisibility(8);
        this.q.findViewById(R.id.survey_controls_legal_text).setVisibility(8);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void o(Context context, String str, exqw exqwVar, boolean z) {
        ecqp ecqpVar = this.c;
        ecqpVar.g = 3;
        new ecqv(context, str, exqwVar).a(ecqpVar, z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean p() {
        Activity activity;
        if (this.r) {
            return false;
        }
        ecsj ecsjVar = ecrz.c;
        return (ecrz.b(fblw.a.get().b(ecrz.b)) && (activity = this.b.getActivity()) != null && activity.isChangingConfigurations()) ? false : true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final void q(View view, String str) {
        TextView textView = (TextView) view.findViewById(R.id.survey_prompt_title_text);
        Spanned spannedFromHtml = Html.fromHtml(str, 0);
        textView.setText(spannedFromHtml);
        textView.announceForAccessibility(spannedFromHtml.toString());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ecqk a() {
        exqw exqwVar = this.i;
        if (exqwVar == null || this.m == null) {
            long j = ecse.a;
            return null;
        }
        ecqh ecqhVar = new ecqh();
        ecqhVar.b(exqwVar.b);
        ecqhVar.d(this.m);
        ecqhVar.c(ecqu.POPUP);
        return ecqhVar.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(exqd exqdVar) {
        if (!ecrz.a()) {
            this.o = 1;
            return;
        }
        exqb exqbVar = exqdVar.k;
        if (exqbVar == null) {
            exqbVar = exqb.a;
        }
        if ((exqbVar.b & 1) == 0) {
            this.o = 1;
            return;
        }
        exqb exqbVar2 = exqdVar.k;
        if (exqbVar2 == null) {
            exqbVar2 = exqb.a;
        }
        exno exnoVar = exqbVar2.d;
        if (exnoVar == null) {
            exnoVar = exno.a;
        }
        int iA = exnn.a(exnoVar.b);
        if (iA == 0) {
            iA = 1;
        }
        if (iA - 2 != 3) {
            this.o = 1;
        } else {
            this.o = this.g.g.size();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c() {
        ecpo ecpoVar;
        ecpo ecpoVar2;
        this.h.a();
        ecsj ecsjVar = ecrz.c;
        if (!ecrz.c(fblk.b(ecrz.b)) || (((ecpoVar = this.u) != (ecpoVar2 = ecpo.TOAST) && ecpoVar != ecpo.SILENT) || (this.g.g.size() != 1 && !ecuw.b(this.l, this.g, this.c) && this.o != this.g.g.size()))) {
            h();
            return;
        }
        ecpo ecpoVar3 = this.u;
        if (ecpoVar3 == ecpoVar2) {
            View view = this.p;
            exoc exocVar = this.g.d;
            if (exocVar == null) {
                exocVar = exoc.b;
            }
            Snackbar.q(view, exocVar.c, -1).i();
        } else if (ecpoVar3 == ecpo.SILENT) {
            Log.v("SurveyPromptDialogDel", "Silent SurveyCompletionStyle, client apps will display their own completion dialog if need");
        }
        Context context = this.d;
        String str = this.m;
        exqw exqwVar = this.i;
        boolean zK = ecse.k(this.g);
        ecqp ecqpVar = this.c;
        ecqpVar.g = 5;
        new ecqv(context, str, exqwVar).a(ecqpVar, zK);
        o(this.d, this.m, this.i, ecse.k(this.g));
        this.b.dismissAllowingStateLoss();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d() {
        if (ecrz.b == null) {
            return;
        }
        if (!ecrz.d()) {
            if (p()) {
                ecql.a.b();
            }
        } else {
            ecqk ecqkVarA = a();
            if (!p() || ecqkVarA == null) {
                return;
            }
            ecql.a.c(ecqkVarA);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e(View view) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) this.d.getSystemService("accessibility");
        View viewFindViewById = view.findViewById(R.id.survey_prompt_title_text);
        ecsj ecsjVar = ecrz.c;
        if (!ecrz.b(fbkm.a.get().a(ecrz.b)) || !accessibilityManager.isTouchExplorationEnabled() || viewFindViewById == null || viewFindViewById.isAccessibilityFocused()) {
            return;
        }
        viewFindViewById.performAccessibilityAction(64, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f(boolean z) {
        MaterialButton materialButton = (MaterialButton) this.q.findViewById(R.id.survey_next);
        if (materialButton == null || materialButton.isEnabled() == z) {
            return;
        }
        materialButton.setEnabled(z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void g(exqd exqdVar) {
        String str;
        ecvi ecviVar = this.j;
        exon exonVar = (exon) exoz.a.createBuilder();
        if (this.h.c() && (str = ecviVar.a) != null) {
            exov exovVar = (exov) exow.a.createBuilder();
            int i = ecviVar.b;
            exovVar.copyOnWrite();
            ((exow) exovVar.instance).c = i;
            int i2 = ecviVar.c;
            exovVar.copyOnWrite();
            ((exow) exovVar.instance).b = exou.a(i2);
            exovVar.copyOnWrite();
            ((exow) exovVar.instance).d = str;
            exow exowVar = (exow) exovVar.build();
            exox exoxVar = (exox) exoy.a.createBuilder();
            exoxVar.copyOnWrite();
            exoy exoyVar = (exoy) exoxVar.instance;
            exowVar.getClass();
            exoyVar.c = exowVar;
            exoyVar.b |= 1;
            exoy exoyVar2 = (exoy) exoxVar.build();
            exonVar.copyOnWrite();
            exoz exozVar = (exoz) exonVar.instance;
            exoyVar2.getClass();
            exozVar.c = exoyVar2;
            exozVar.b = 2;
            int i3 = exqdVar.e;
            exonVar.copyOnWrite();
            ((exoz) exonVar.instance).d = i3;
        }
        exoz exozVar2 = (exoz) exonVar.build();
        if (exozVar2 != null) {
            this.c.a = exozVar2;
        }
        b(exqdVar);
        ecvi ecviVar2 = this.j;
        ecsj ecsjVar = ecrz.c;
        if (ecrz.c(fbkj.b(ecrz.b))) {
            exnj exnjVar = exnj.a;
            exnl exnlVar = (exqdVar.c == 4 ? (exqz) exqdVar.d : exqz.a).c;
            if (exnlVar == null) {
                exnlVar = exnl.a;
            }
            Iterator<E> it = exnlVar.b.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                exnj exnjVar2 = (exnj) it.next();
                if (exnjVar2.d == ecviVar2.b) {
                    exnjVar = exnjVar2;
                    break;
                }
            }
            if ((exnjVar.b & 1) != 0) {
                exno exnoVar = exnjVar.g;
                if (exnoVar == null) {
                    exnoVar = exno.a;
                }
                int iA = exnn.a(exnoVar.b);
                if (iA == 0) {
                    iA = 1;
                }
                int i4 = iA - 2;
                if (i4 == 2) {
                    exno exnoVar2 = exnjVar.g;
                    if (exnoVar2 == null) {
                        exnoVar2 = exno.a;
                    }
                    String str2 = exnoVar2.c;
                    this.o = a.containsKey(str2) ? ((Integer) a.get(str2)).intValue() : 0;
                } else if (i4 != 3) {
                    this.o = 1;
                } else {
                    this.o = this.g.g.size();
                }
            }
        } else {
            this.o = 1;
        }
        c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void h() {
        expq expqVar;
        ecuc ecucVar = this.b;
        Activity activity = ecucVar.getActivity();
        String str = this.m;
        expq expqVar2 = this.g;
        exqw exqwVar = this.i;
        ecqp ecqpVar = this.c;
        int i = this.s;
        Integer numValueOf = Integer.valueOf(i);
        boolean z = this.l;
        Integer num = this.t;
        ecpo ecpoVar = this.u;
        String str2 = this.v;
        int i2 = this.o;
        boolean z2 = this.w;
        boolean z3 = this.x;
        boolean z4 = this.y;
        HashMap map = new HashMap();
        Iterator it = expqVar2.g.iterator();
        while (true) {
            expqVar = expqVar2;
            if (!it.hasNext()) {
                break;
            }
            exqd exqdVar = (exqd) it.next();
            Iterator it2 = it;
            if ((exqdVar.b & 1) != 0) {
                exqb exqbVar = exqdVar.k;
                if (exqbVar == null) {
                    exqbVar = exqb.a;
                }
                if (!map.containsKey(exqbVar.c)) {
                    exqb exqbVar2 = exqdVar.k;
                    if (exqbVar2 == null) {
                        exqbVar2 = exqb.a;
                    }
                    map.put(exqbVar2.c, Integer.valueOf(exqdVar.e - 1));
                }
            }
            it = it2;
            expqVar2 = expqVar;
        }
        ecvq.a = ekgp.j(map);
        Intent intent = new Intent(activity, (Class<?>) ecvq.class);
        intent.setClassName(activity, str2);
        intent.putExtra("TriggerId", str);
        intent.putExtra("SurveyPayload", expqVar.toByteArray());
        intent.putExtra("SurveySession", exqwVar.toByteArray());
        intent.putExtra("Answer", ecqpVar);
        intent.putExtra("IsFullWidth", false);
        intent.putExtra("IgnoreFirstQuestion", z);
        if (num != null) {
            intent.putExtra("LogoResId", num);
        }
        intent.putExtra("IsSubmitting", false);
        intent.putExtra("SurveyCompletionStyle", ecpoVar);
        intent.putExtra("StartingQuestionIndex", i2);
        intent.putExtra("keepNextButtonForLastQuestion", z2);
        intent.putExtra("isCarDisplayFullyReachable", z3);
        intent.putExtra("isCarDisplayRightOfUser", z4);
        long j = ecse.a;
        numValueOf.getClass();
        activity.startActivityForResult(intent, i);
        this.r = true;
        o(this.d, this.m, this.i, ecse.k(this.g));
        ecucVar.dismissAllowingStateLoss();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void i(Context context, String str, exqw exqwVar, boolean z) {
        ecqp ecqpVar = this.c;
        ecqpVar.g = 4;
        new ecqv(context, str, exqwVar).a(ecqpVar, z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void j(Context context, String str, exqw exqwVar, boolean z) {
        ecqp ecqpVar = this.c;
        ecqpVar.g = 6;
        new ecqv(context, str, exqwVar).a(ecqpVar, z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void k() {
        if (ecrz.b == null) {
            this.b.dismissAllowingStateLoss();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r3v34, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r3v43, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r3v51, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r3v59, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r3v70, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:139:0x045f  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0466  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0483  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x048b  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x048e  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0494  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x04ad  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x04b5  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x04b8  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x04be  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x04d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View l(ViewGroup viewGroup) throws Resources.NotFoundException {
        Integer numValueOf;
        String str;
        expk expkVar;
        String str2;
        expk expkVar2;
        String str3;
        expk expkVar3;
        String str4;
        expq expqVar;
        ecuc ecucVar = this.b;
        this.e = ecucVar.getActivity();
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(this.e, R.style.SurveyTheme);
        this.d = contextThemeWrapper;
        LayoutInflater layoutInflater = (LayoutInflater) contextThemeWrapper.getSystemService("layout_inflater");
        Bundle arguments = ecucVar.getArguments();
        this.m = arguments.getString("TriggerId");
        char c = 65535;
        this.s = arguments.getInt("RequestCode", -1);
        this.c = (ecqp) arguments.getParcelable("Answer");
        this.v = arguments.getString("SurveyActivityClassName");
        this.u = (ecpo) arguments.getSerializable("SurveyCompletionCode");
        ecpq ecpqVar = (ecpq) arguments.getSerializable("SurveyPromptCode");
        this.w = arguments.getBoolean("keepNextButtonForLastQuestion");
        this.x = arguments.getBoolean("isCarDisplayFullyReachable");
        this.y = arguments.getBoolean("isCarDisplayRightOfUser");
        ecsj ecsjVar = ecrz.c;
        if (ecrz.b(fble.b(ecrz.b))) {
            this.g = null;
            byte[] byteArray = arguments.getByteArray("SurveyPayload");
            if (byteArray != null) {
                this.g = (expq) ecse.c(expq.a, byteArray);
            }
            this.i = null;
            byte[] byteArray2 = arguments.getByteArray("SurveySession");
            if (byteArray2 != null) {
                this.i = (exqw) ecse.c(exqw.a, byteArray2);
            }
            if (this.m == null || (expqVar = this.g) == null || expqVar.g.size() == 0 || this.c == null || this.i == null) {
                Log.e("SurveyPromptDialogDel", "Required EXTRAS not found in the intent, bailing out.");
                return null;
            }
        } else {
            this.g = (expq) ecse.c(expq.a, arguments.getByteArray("SurveyPayload"));
            this.i = (exqw) ecse.c(exqw.a, arguments.getByteArray("SurveySession"));
        }
        expq expqVar2 = this.g;
        int i = arguments.getInt("LogoResId");
        exoi exoiVar = expqVar2.e;
        if (exoiVar == null) {
            exoiVar = exoi.b;
        }
        int i2 = exoiVar.e;
        int i3 = i2 != 0 ? i2 != 1 ? i2 != 2 ? i2 != 3 ? 0 : 5 : 4 : 3 : 2;
        if (i3 == 0) {
            i3 = 1;
        }
        int i4 = i3 - 2;
        if (i4 == 2) {
            numValueOf = Integer.valueOf(R.drawable.google_g_logo);
        } else if (i4 != 3) {
            numValueOf = null;
        } else {
            if (i == 0) {
                i = R.drawable.google_g_logo;
            }
            numValueOf = Integer.valueOf(i);
        }
        this.t = numValueOf;
        expq expqVar3 = this.g;
        HashMap map = new HashMap();
        for (exqd exqdVar : expqVar3.g) {
            char c2 = c;
            if ((exqdVar.b & 1) != 0) {
                exqb exqbVar = exqdVar.k;
                if (exqbVar == null) {
                    exqbVar = exqb.a;
                }
                if (!map.containsKey(exqbVar.c)) {
                    exqb exqbVar2 = exqdVar.k;
                    if (exqbVar2 == null) {
                        exqbVar2 = exqb.a;
                    }
                    map.put(exqbVar2.c, Integer.valueOf(exqdVar.e - 1));
                }
            }
            c = c2;
        }
        a = ekgp.j(map);
        if (ecucVar.getShowsDialog()) {
            ecucVar.getDialog().requestWindowFeature(1);
        }
        Context context = this.d;
        String str5 = this.m;
        exqw exqwVar = this.i;
        boolean zK = ecse.k(this.g);
        ecqp ecqpVar = this.c;
        ecqpVar.g = 2;
        new ecqv(context, str5, exqwVar).a(ecqpVar, zK);
        View viewInflate = layoutInflater.inflate(R.layout.survey_prompt_banner, viewGroup, false);
        this.p = viewInflate;
        MaterialCardView materialCardView = (MaterialCardView) viewInflate.findViewById(R.id.survey_prompt_container);
        ViewGroup.LayoutParams layoutParams = materialCardView.getLayoutParams();
        layoutParams.width = ecrq.a(materialCardView.getContext());
        materialCardView.setLayoutParams(layoutParams);
        NestedScrollView nestedScrollView = (NestedScrollView) this.p.findViewById(R.id.survey_prompt_container_wrapper);
        if (ecrq.d(nestedScrollView.getContext())) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) nestedScrollView.getLayoutParams();
            layoutParams2.gravity = true != this.y ? 85 : 83;
            nestedScrollView.setLayoutParams(layoutParams2);
        }
        this.q = (ViewGroup) this.p.findViewById(R.id.survey_prompt_banner_container);
        ecrq.c((ImageView) this.p.findViewById(R.id.survey_prompt_banner_logo), this.t);
        ecqp ecqpVar2 = this.c;
        final String str6 = (ecqpVar2 == null || TextUtils.isEmpty(ecqpVar2.b)) ? null : this.c.b;
        ecsj ecsjVar2 = ecrz.c;
        if (ecrz.c(fblk.b(ecrz.b)) && ecpqVar == ecpq.FIRST_CARD_MODAL) {
            h();
            return this.p;
        }
        if (ecrz.d()) {
            ecqk ecqkVarA = a();
            if (ecqkVarA != null) {
                ecql.a.e(ecqkVarA);
            }
        } else {
            ecql.a.d();
        }
        expi expiVar = this.g.c;
        if (expiVar == null) {
            expiVar = expi.a;
        }
        if (!expiVar.b) {
            this.l = true;
            exqd exqdVar2 = (exqd) this.g.g.get(0);
            q(this.p, exqdVar2.g.isEmpty() ? exqdVar2.f : exqdVar2.g);
            int iA = exqc.a(exqdVar2.i);
            if (iA == 0) {
                iA = 1;
            }
            int i5 = iA - 2;
            if (i5 == 1) {
                str = null;
                ecqr ecqrVar = new ecqr();
                this.h = ecqrVar;
                ecqrVar.b();
                final exqd exqdVar3 = (exqd) this.g.g.get(0);
                final ecvj ecvjVar = new ecvj(this.d);
                ecvjVar.a = new ecvh() { // from class: ectm
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ecvh
                    public final void a(ecvi ecviVar) {
                        ecud ecudVar = this.a;
                        ecudVar.j = ecviVar;
                        ecqk ecqkVarA2 = ecudVar.a();
                        if (ecqkVarA2 != null) {
                            ecql.a.h(ecqkVarA2);
                        }
                        if (ecviVar.c == 4) {
                            ecudVar.f(true);
                        } else {
                            ecudVar.g(exqdVar3);
                        }
                    }
                };
                ecvjVar.a(exqdVar3.c == 4 ? (exqz) exqdVar3.d : exqz.a);
                this.q.addView(ecvjVar);
                n();
                m(new View.OnClickListener() { // from class: ectn
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.a.g(exqdVar3);
                    }
                }, str6);
                ImageButton imageButton = (ImageButton) this.p.findViewById(R.id.survey_close_button);
                imageButton.setImageDrawable(ecrw.f(this.d));
                imageButton.setOnClickListener(new View.OnClickListener() { // from class: ecto
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ecsc ecscVar = new ecsc();
                        ecvjVar.a = null;
                        ecud ecudVar = this.a;
                        ecudVar.j(ecudVar.d, ecudVar.m, ecudVar.i, ecse.k(ecudVar.g));
                        ecudVar.b.dismissAllowingStateLoss();
                        ecsb.d(ecscVar, ecudVar.d, str6);
                    }
                });
            } else if (i5 == 2) {
                ecqr ecqrVar2 = new ecqr();
                this.h = ecqrVar2;
                ecqrVar2.b();
                final exqd exqdVar4 = (exqd) this.g.g.get(0);
                final ecsz ecszVar = new ecsz(this.d);
                ecszVar.c = new ecsy() { // from class: ectv
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ecsy
                    public final void a(ecsx ecsxVar) {
                        ecud ecudVar = this.a;
                        if (!ecsxVar.a()) {
                            ecudVar.f(false);
                            return;
                        }
                        ecudVar.f = ecsxVar;
                        ecudVar.h.a();
                        ecudVar.f(true);
                    }
                };
                str = null;
                ecszVar.a(exqdVar4.c == 5 ? (expm) exqdVar4.d : expm.a, null);
                this.q.addView(ecszVar);
                n();
                m(new View.OnClickListener() { // from class: ectw
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    /* JADX DEBUG: Multi-variable search result rejected for r11v0, resolved type: E */
                    /* JADX DEBUG: Multi-variable search result rejected for r7v5, resolved type: E */
                    /* JADX DEBUG: Multi-variable search result rejected for r7v9, resolved type: E */
                    /* JADX DEBUG: Multi-variable search result rejected for r9v4, resolved type: E */
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ecud ecudVar = this.a;
                        ecqk ecqkVarA2 = ecudVar.a();
                        int i6 = 0;
                        if (ecqkVarA2 != null) {
                            ArrayList arrayList = new ArrayList();
                            int i7 = 0;
                            while (true) {
                                boolean[] zArr = ecudVar.f.b;
                                if (i7 >= zArr.length) {
                                    break;
                                }
                                if (zArr[i7]) {
                                    arrayList.add(Integer.valueOf(i7));
                                }
                                i7++;
                            }
                            ecqd ecqdVar = ecql.a;
                            ekgb.n(arrayList);
                            ecqdVar.f(ecqkVarA2);
                        }
                        exqd exqdVar5 = exqdVar4;
                        ecsx ecsxVar = ecudVar.f;
                        exon exonVar = (exon) exoz.a.createBuilder();
                        if (ecudVar.h.c()) {
                            exoo exooVar = (exoo) exop.a.createBuilder();
                            exnl exnlVar = (exqdVar5.c == 5 ? (expm) exqdVar5.d : expm.a).c;
                            if (exnlVar == null) {
                                exnlVar = exnl.a;
                            }
                            evtg evtgVar = exnlVar.b;
                            while (true) {
                                boolean[] zArr2 = ecsxVar.b;
                                if (i6 >= zArr2.length) {
                                    break;
                                }
                                if (zArr2[i6]) {
                                    String str7 = ((exnj) evtgVar.get(i6)).e;
                                    int iA2 = exnh.a(((exnj) evtgVar.get(i6)).c);
                                    int i8 = 4;
                                    if (iA2 != 0 && iA2 == 4) {
                                        String str8 = ecsxVar.a;
                                        if (!TextUtils.isEmpty(str8)) {
                                            str7 = str8;
                                        }
                                    }
                                    exov exovVar = (exov) exow.a.createBuilder();
                                    int i9 = ((exnj) evtgVar.get(i6)).d;
                                    exovVar.copyOnWrite();
                                    ((exow) exovVar.instance).c = i9;
                                    exovVar.copyOnWrite();
                                    exow exowVar = (exow) exovVar.instance;
                                    str7.getClass();
                                    exowVar.d = str7;
                                    int iA3 = exnh.a(((exnj) evtgVar.get(i6)).c);
                                    if (iA3 == 0) {
                                        iA3 = 1;
                                    }
                                    int i10 = iA3 - 2;
                                    if (i10 == 1) {
                                        i8 = 3;
                                    } else if (i10 != 2) {
                                        i8 = i10 != 3 ? 2 : 5;
                                    }
                                    exovVar.copyOnWrite();
                                    ((exow) exovVar.instance).b = exou.a(i8);
                                    exooVar.a((exow) exovVar.build());
                                    ecudVar.h.a();
                                }
                                int i11 = exqdVar5.e;
                                exonVar.copyOnWrite();
                                ((exoz) exonVar.instance).d = i11;
                                exop exopVar = (exop) exooVar.build();
                                exonVar.copyOnWrite();
                                exoz exozVar = (exoz) exonVar.instance;
                                exopVar.getClass();
                                exozVar.c = exopVar;
                                exozVar.b = 3;
                                i6++;
                            }
                        }
                        exoz exozVar2 = (exoz) exonVar.build();
                        if (exozVar2 != null) {
                            ecudVar.c.a = exozVar2;
                        }
                        ecudVar.b(exqdVar5);
                        ecudVar.c();
                    }
                }, str6);
                ImageButton imageButton2 = (ImageButton) this.p.findViewById(R.id.survey_close_button);
                imageButton2.setImageDrawable(ecrw.f(this.d));
                imageButton2.setOnClickListener(new View.OnClickListener() { // from class: ectx
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ecsc ecscVar = new ecsc();
                        ecszVar.c = null;
                        ecud ecudVar = this.a;
                        ecudVar.j(ecudVar.d, ecudVar.m, ecudVar.i, ecse.k(ecudVar.g));
                        ecudVar.b.dismissAllowingStateLoss();
                        ecsb.d(ecscVar, ecudVar.d, str6);
                    }
                });
            } else if (i5 == 3) {
                ecqr ecqrVar3 = new ecqr();
                this.h = ecqrVar3;
                ecqrVar3.b();
                final exqd exqdVar5 = (exqd) this.g.g.get(0);
                final ecuv ecuvVar = new ecuv(this.d);
                ecuvVar.d(exqdVar5.c == 6 ? (exqi) exqdVar5.d : exqi.a);
                ecuvVar.a = new ecuu() { // from class: ectk
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ecuu
                    public final void a(int i6) {
                        ecud ecudVar = this.a;
                        if (ecudVar.b.getActivity() == null) {
                            return;
                        }
                        ecqk ecqkVarA2 = ecudVar.a();
                        if (ecqkVarA2 != null) {
                            ecql.a.g(ecqkVarA2);
                        }
                        exqd exqdVar6 = exqdVar5;
                        exon exonVar = (exon) exoz.a.createBuilder();
                        String string = Integer.toString(i6);
                        if (ecudVar.h.c()) {
                            exov exovVar = (exov) exow.a.createBuilder();
                            exovVar.copyOnWrite();
                            ((exow) exovVar.instance).c = i6;
                            exovVar.copyOnWrite();
                            exow exowVar = (exow) exovVar.instance;
                            string.getClass();
                            exowVar.d = string;
                            exovVar.copyOnWrite();
                            ((exow) exovVar.instance).b = exou.a(3);
                            exow exowVar2 = (exow) exovVar.build();
                            exos exosVar = (exos) exot.a.createBuilder();
                            exosVar.copyOnWrite();
                            exot exotVar = (exot) exosVar.instance;
                            exowVar2.getClass();
                            exotVar.c = exowVar2;
                            exotVar.b |= 1;
                            exot exotVar2 = (exot) exosVar.build();
                            int i7 = exqdVar6.e;
                            exonVar.copyOnWrite();
                            ((exoz) exonVar.instance).d = i7;
                            exonVar.copyOnWrite();
                            exoz exozVar = (exoz) exonVar.instance;
                            exotVar2.getClass();
                            exozVar.c = exotVar2;
                            exozVar.b = 4;
                            if (string != null) {
                                long j = ecse.a;
                            }
                        }
                        exoz exozVar2 = (exoz) exonVar.build();
                        if (exozVar2 != null) {
                            ecudVar.c.a = exozVar2;
                        }
                        ecudVar.b(exqdVar6);
                        ecsj ecsjVar3 = ecrz.c;
                        if (!ecrz.c(fbkj.c(ecrz.b))) {
                            ecudVar.o = 1;
                        } else if (ecudVar.o <= 1) {
                            int iA2 = new ecqa().a(ecud.a, ecudVar.g.g.size(), i6, exqdVar6);
                            if (iA2 == -1) {
                                ecudVar.o = 1;
                            } else {
                                int i8 = iA2 - 1;
                                if (i8 == ecudVar.g.g.size()) {
                                    iA2 = i8;
                                }
                                ecudVar.o = iA2;
                            }
                        }
                        ecudVar.c();
                    }
                };
                this.q.addView(ecuvVar);
                n();
                this.q.findViewById(R.id.survey_next).setVisibility(8);
                ImageButton imageButton3 = (ImageButton) this.p.findViewById(R.id.survey_close_button);
                imageButton3.setImageDrawable(ecrw.f(this.d));
                imageButton3.setOnClickListener(new View.OnClickListener() { // from class: ectt
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ecsc ecscVar = new ecsc();
                        ecuvVar.a = null;
                        ecud ecudVar = this.a;
                        ecudVar.j(ecudVar.d, ecudVar.m, ecudVar.i, ecse.k(ecudVar.g));
                        ecudVar.b.dismissAllowingStateLoss();
                        ecsb.d(ecscVar, ecudVar.d, str6);
                    }
                });
            } else if (i5 != 4) {
                Log.e("SurveyPromptDialogDel", "Error, unknown question type encountered.");
            } else {
                ecqr ecqrVar4 = new ecqr();
                this.h = ecqrVar4;
                ecqrVar4.b();
                final exqd exqdVar6 = (exqd) this.g.g.get(0);
                ecth ecthVar = new ecth(this.d);
                ecthVar.a(exqdVar6.c == 7 ? (expo) exqdVar6.d : expo.a);
                ecthVar.a = new ectg() { // from class: ectq
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ectg
                    public final void a(String str7) {
                        ecud ecudVar = this.a;
                        ecudVar.n = str7;
                        ecqk ecqkVarA2 = ecudVar.a();
                        if (ecqkVarA2 != null) {
                            ecql.a.a(ecqkVarA2);
                        }
                    }
                };
                this.q.addView(ecthVar);
                n();
                f(true);
                m(new View.OnClickListener() { // from class: ectr
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ecud ecudVar = this.a;
                        String str7 = ecudVar.n;
                        exon exonVar = (exon) exoz.a.createBuilder();
                        boolean zC = ecudVar.h.c();
                        exqd exqdVar7 = exqdVar6;
                        if (zC) {
                            String strB = ejwk.b(str7);
                            exoq exoqVar = (exoq) exor.a.createBuilder();
                            exoqVar.copyOnWrite();
                            ((exor) exoqVar.instance).b = strB;
                            exor exorVar = (exor) exoqVar.build();
                            int i6 = exqdVar7.e;
                            exonVar.copyOnWrite();
                            ((exoz) exonVar.instance).d = i6;
                            exonVar.copyOnWrite();
                            exoz exozVar = (exoz) exonVar.instance;
                            exorVar.getClass();
                            exozVar.c = exorVar;
                            exozVar.b = 5;
                        }
                        exoz exozVar2 = (exoz) exonVar.build();
                        if (exozVar2 != null) {
                            ecudVar.c.a = exozVar2;
                        }
                        ecudVar.b(exqdVar7);
                        ecudVar.c();
                    }
                }, str6);
                ImageButton imageButton4 = (ImageButton) this.p.findViewById(R.id.survey_close_button);
                imageButton4.setImageDrawable(ecrw.f(this.d));
                imageButton4.setOnClickListener(new View.OnClickListener() { // from class: ects
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ecsc ecscVar = new ecsc();
                        ecud ecudVar = this.a;
                        ecudVar.j(ecudVar.d, ecudVar.m, ecudVar.i, ecse.k(ecudVar.g));
                        ecudVar.b.dismissAllowingStateLoss();
                        ecsb.d(ecscVar, ecudVar.d, str6);
                    }
                });
            }
            ecrv ecrvVar = new ecrv() { // from class: ectp
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ecrv
                public final void a() {
                    ecsc ecscVar = new ecsc();
                    ecud ecudVar = this.a;
                    Activity activity = ecudVar.e;
                    boolean z = activity instanceof eg;
                    String str7 = str6;
                    if (z) {
                        fr frVarA = ((eg) activity).a();
                        SystemInfoDialogFragment systemInfoDialogFragment = new SystemInfoDialogFragment();
                        Bundle bundle = new Bundle(2);
                        bundle.putString("EXTRA_ACCOUNT_NAME", str7);
                        bundle.putBundle("EXTRA_PSD_BUNDLE", ecse.b(ecudVar.c.c));
                        systemInfoDialogFragment.at(bundle);
                        systemInfoDialogFragment.s(frVarA, "com.google.android.libraries.surveys.internal.view.SystemInfoDialogFragment");
                        frVarA.al();
                    } else {
                        FragmentTransaction fragmentTransactionBeginTransaction = activity.getFragmentManager().beginTransaction();
                        PlatformSystemInfoDialogFragment platformSystemInfoDialogFragment = new PlatformSystemInfoDialogFragment();
                        Bundle bundle2 = new Bundle(2);
                        bundle2.putString("EXTRA_ACCOUNT_NAME", str7);
                        bundle2.putBundle("EXTRA_PSD_BUNDLE", ecse.b(ecudVar.c.c));
                        platformSystemInfoDialogFragment.setArguments(bundle2);
                        fragmentTransactionBeginTransaction.add(platformSystemInfoDialogFragment, "com.google.android.libraries.surveys.internal.view.PlatformSystemInfoDialogFragment");
                        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                    }
                    ecsb.c(ecscVar, ecudVar.d, str7);
                }
            };
            expkVar = this.g.i;
            if (expkVar == null) {
                expkVar = expk.a;
            }
            if ((expkVar.b & 1) == 0) {
                str2 = str;
            } else {
                expk expkVar4 = this.g.i;
                if (expkVar4 == null) {
                    expkVar4 = expk.a;
                }
                if (expkVar4.c.length() > 0) {
                    expk expkVar5 = this.g.i;
                    if (expkVar5 == null) {
                        expkVar5 = expk.a;
                    }
                    str2 = expkVar5.c;
                }
            }
            expkVar2 = this.g.i;
            if (((expkVar2 != null ? expk.a : expkVar2).b & 2) == 0) {
                str3 = str;
            } else {
                if (expkVar2 == null) {
                    expkVar2 = expk.a;
                }
                if (expkVar2.d.length() > 0) {
                    expk expkVar6 = this.g.i;
                    if (expkVar6 == null) {
                        expkVar6 = expk.a;
                    }
                    str3 = expkVar6.d;
                }
            }
            expkVar3 = this.g.i;
            if (((expkVar3 != null ? expk.a : expkVar3).b & 4) == 0) {
                str4 = str;
            } else {
                if (expkVar3 == null) {
                    expkVar3 = expk.a;
                }
                if (expkVar3.e.length() > 0) {
                    expk expkVar7 = this.g.i;
                    if (expkVar7 == null) {
                        expkVar7 = expk.a;
                    }
                    str4 = expkVar7.e;
                }
            }
            ecrw.c(ecucVar.getActivity(), (TextView) this.p.findViewById(R.id.survey_legal_text), str6, str2, str3, str4, ecrvVar);
            this.p.setOnKeyListener(new View.OnKeyListener() { // from class: ecty
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view, int i6, KeyEvent keyEvent) {
                    if (i6 != 4) {
                        return false;
                    }
                    ecud ecudVar = this.a;
                    ecudVar.j(ecudVar.d, ecudVar.m, ecudVar.i, ecse.k(ecudVar.g));
                    ecudVar.b.dismissAllowingStateLoss();
                    return ecudVar.l;
                }
            });
            this.p.setOnTouchListener(new View.OnTouchListener() { // from class: ectz
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    if (motionEvent.getAction() == 1) {
                        view.performClick();
                    }
                    return true;
                }
            });
            return this.p;
        }
        this.l = false;
        View view = this.p;
        expi expiVar2 = this.g.c;
        if (expiVar2 == null) {
            expiVar2 = expi.a;
        }
        q(view, expiVar2.c);
        ecsn ecsnVar = new ecsn(this.d);
        this.k = ecsnVar;
        ecsnVar.a.setOnClickListener(new View.OnClickListener() { // from class: ecua
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ecud ecudVar = this.a;
                ecudVar.c.e = true;
                ecqk ecqkVarA2 = ecudVar.a();
                if (ecqkVarA2 != null) {
                    ecql.a.i(ecqkVarA2);
                }
                ecudVar.i(ecudVar.d, ecudVar.m, ecudVar.i, ecse.k(ecudVar.g));
                ecudVar.h();
            }
        });
        this.k.b.setOnClickListener(new View.OnClickListener() { // from class: ecub
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ecud ecudVar = this.a;
                ecudVar.c.e = false;
                ecqk ecqkVarA2 = ecudVar.a();
                if (ecqkVarA2 != null) {
                    ecql.a.i(ecqkVarA2);
                }
                ecudVar.j(ecudVar.d, ecudVar.m, ecudVar.i, ecse.k(ecudVar.g));
                ecudVar.i(ecudVar.d, ecudVar.m, ecudVar.i, ecse.k(ecudVar.g));
                ecudVar.b.dismissAllowingStateLoss();
            }
        });
        this.q.addView(this.k);
        ImageButton imageButton5 = (ImageButton) this.p.findViewById(R.id.survey_close_button);
        imageButton5.setImageDrawable(ecrw.f(this.d));
        imageButton5.setOnClickListener(new View.OnClickListener() { // from class: ectl
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ecsc ecscVar = new ecsc();
                ecud ecudVar = this.a;
                ecudVar.j(ecudVar.d, ecudVar.m, ecudVar.i, ecse.k(ecudVar.g));
                ecudVar.b.dismissAllowingStateLoss();
                ecsb.d(ecscVar, ecudVar.d, str6);
            }
        });
        str = null;
        ecrv ecrvVar2 = new ecrv() { // from class: ectp
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ecrv
            public final void a() {
                ecsc ecscVar = new ecsc();
                ecud ecudVar = this.a;
                Activity activity = ecudVar.e;
                boolean z = activity instanceof eg;
                String str7 = str6;
                if (z) {
                    fr frVarA = ((eg) activity).a();
                    SystemInfoDialogFragment systemInfoDialogFragment = new SystemInfoDialogFragment();
                    Bundle bundle = new Bundle(2);
                    bundle.putString("EXTRA_ACCOUNT_NAME", str7);
                    bundle.putBundle("EXTRA_PSD_BUNDLE", ecse.b(ecudVar.c.c));
                    systemInfoDialogFragment.at(bundle);
                    systemInfoDialogFragment.s(frVarA, "com.google.android.libraries.surveys.internal.view.SystemInfoDialogFragment");
                    frVarA.al();
                } else {
                    FragmentTransaction fragmentTransactionBeginTransaction = activity.getFragmentManager().beginTransaction();
                    PlatformSystemInfoDialogFragment platformSystemInfoDialogFragment = new PlatformSystemInfoDialogFragment();
                    Bundle bundle2 = new Bundle(2);
                    bundle2.putString("EXTRA_ACCOUNT_NAME", str7);
                    bundle2.putBundle("EXTRA_PSD_BUNDLE", ecse.b(ecudVar.c.c));
                    platformSystemInfoDialogFragment.setArguments(bundle2);
                    fragmentTransactionBeginTransaction.add(platformSystemInfoDialogFragment, "com.google.android.libraries.surveys.internal.view.PlatformSystemInfoDialogFragment");
                    fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                }
                ecsb.c(ecscVar, ecudVar.d, str7);
            }
        };
        expkVar = this.g.i;
        if (expkVar == null) {
        }
        if ((expkVar.b & 1) == 0) {
        }
        expkVar2 = this.g.i;
        if (((expkVar2 != null ? expk.a : expkVar2).b & 2) == 0) {
        }
        expkVar3 = this.g.i;
        if (((expkVar3 != null ? expk.a : expkVar3).b & 4) == 0) {
        }
        ecrw.c(ecucVar.getActivity(), (TextView) this.p.findViewById(R.id.survey_legal_text), str6, str2, str3, str4, ecrvVar2);
        this.p.setOnKeyListener(new View.OnKeyListener() { // from class: ecty
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view2, int i6, KeyEvent keyEvent) {
                if (i6 != 4) {
                    return false;
                }
                ecud ecudVar = this.a;
                ecudVar.j(ecudVar.d, ecudVar.m, ecudVar.i, ecse.k(ecudVar.g));
                ecudVar.b.dismissAllowingStateLoss();
                return ecudVar.l;
            }
        });
        this.p.setOnTouchListener(new View.OnTouchListener() { // from class: ectz
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                if (motionEvent.getAction() == 1) {
                    view2.performClick();
                }
                return true;
            }
        });
        return this.p;
    }
}
