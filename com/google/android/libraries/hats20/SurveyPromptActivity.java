package com.google.android.libraries.hats20;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.method.LinkMovementMethod;
import android.util.Log;
import android.util.Patterns;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.webkit.URLUtil;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.apps.messaging.R;
import com.google.android.libraries.hats20.view.SurveyViewPager;
import defpackage.drhj;
import defpackage.drhk;
import defpackage.drhl;
import defpackage.drhm;
import defpackage.drhn;
import defpackage.drho;
import defpackage.drhq;
import defpackage.drhs;
import defpackage.drht;
import defpackage.drhw;
import defpackage.drhy;
import defpackage.drig;
import defpackage.drih;
import defpackage.drij;
import defpackage.drin;
import defpackage.driv;
import defpackage.driw;
import defpackage.drix;
import defpackage.drjg;
import defpackage.ea;
import defpackage.erwr;
import defpackage.erwu;
import defpackage.erww;
import defpackage.erwy;
import defpackage.erxa;
import defpackage.erxc;
import defpackage.erxe;
import defpackage.etdh;
import defpackage.etdi;
import defpackage.etdj;
import defpackage.etdk;
import defpackage.etdl;
import defpackage.evpz;
import defpackage.evsn;
import defpackage.evsx;
import defpackage.evtg;
import defpackage.iy;
import j$.net.URLEncoder;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: PG */
/* loaded from: classes4.dex */
public class SurveyPromptActivity extends iy implements drin, driw, driv {
    private drhs A;
    private LinearLayout B;
    private TextView C;
    private TextView D;
    private int E;
    private drjg F;
    private boolean G;
    private int I;
    private boolean J;
    public FrameLayout n;
    public LinearLayout o;
    public boolean q;
    private drih s;
    private RectF t;
    private etdh u;
    private erxe v;
    private String w;
    private SurveyViewPager y;
    private drhq z;
    private final Point r = new Point(0, 0);
    private int x = 0;
    public String p = "";
    private final Handler H = new Handler();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void H(Activity activity, String str, etdh etdhVar, erxe erxeVar, drhq drhqVar, Integer num, boolean z, boolean z2, int i) {
        Intent intent = new Intent();
        intent.setClassName(activity, "com.google.android.libraries.hats20.SurveyPromptActivity");
        intent.putExtra("SiteId", str);
        intent.putExtra("Survey", etdhVar.toByteArray());
        intent.putExtra("SurveyPayload", erxeVar.toByteArray());
        intent.putExtra("AnswerBeacon", drhqVar);
        intent.putExtra("IsFullWidth", z);
        intent.putExtra("IgnoreFirstQuestion", z2);
        intent.putExtra("PromplessRatingLogo", i);
        Log.d("HatsLibSurveyActivity", String.format("Starting survey for client activity: %s", activity.getClass().getCanonicalName()));
        if (num == null) {
            activity.startActivity(intent);
        } else {
            activity.startActivityForResult(intent, num.intValue());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final int I() {
        SurveyViewPager surveyViewPager = this.y;
        if (surveyViewPager == null) {
            return 0;
        }
        int i = surveyViewPager.c;
        return this.J ? i + 1 : i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final String J() {
        etdh etdhVar = this.u;
        if ((etdhVar.b & 256) != 0) {
            if (Patterns.WEB_URL.matcher(etdhVar.j.toLowerCase()).matches() && (URLUtil.isHttpUrl(this.u.j) || URLUtil.isHttpsUrl(this.u.j))) {
                Uri uri = Uri.parse(this.u.j);
                try {
                    return new URI(uri.getScheme(), uri.getAuthority(), uri.getPath(), uri.getQuery() != null ? URLEncoder.encode(uri.getQuery(), "utf-8") : "").toString();
                } catch (UnsupportedEncodingException | URISyntaxException e) {
                    Log.e("HatsLibSurveyActivity", e.getMessage());
                }
            }
        }
        return "";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void K() {
        this.y.v().Q.sendAccessibilityEvent(32);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void L(boolean z) {
        Button button = (Button) findViewById(R.id.hats_lib_next);
        if (button == null || button.isEnabled() == z) {
            return;
        }
        button.setAlpha(true != z ? 0.3f : 1.0f);
        button.setEnabled(z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void M(boolean z) {
        TextView textView = this.C;
        textView.announceForAccessibility(textView.getContentDescription());
        ViewPropertyAnimator duration = this.C.animate().alpha(1.0f).setDuration(350L);
        long j = true != z ? 0 : 700;
        duration.setStartDelay(j);
        this.C.setVisibility(0);
        if (this.p.isEmpty()) {
            drhw.c().b().a = true;
            this.H.postDelayed(new drho(this), 2400L);
        } else {
            this.D.animate().alpha(1.0f).setDuration(350L).setStartDelay(j);
            this.D.setVisibility(0);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void N() {
        Button button = (Button) findViewById(R.id.hats_lib_next);
        if (button == null || !this.y.x()) {
            return;
        }
        button.setText(R.string.hats_lib_submit);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void O() throws Resources.NotFoundException {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.n.getLayoutParams();
        int iB = drij.a(this).x;
        int i = drij.a(this).y;
        Resources resources = getResources();
        int identifier = resources.getIdentifier("status_bar_height", "dimen", "android");
        int dimensionPixelSize = (i - (identifier > 0 ? resources.getDimensionPixelSize(identifier) : 0)) - Math.round(this.t.top + this.t.bottom);
        if (!this.G) {
            iB = this.s.b();
        }
        Point point = new Point(iB, Math.min(dimensionPixelSize, this.r.y));
        layoutParams.width = point.x - Math.round(this.t.left + this.t.right);
        layoutParams.height = point.y > 0 ? point.y : this.E;
        this.n.setAlpha(1.0f);
        layoutParams.setMargins(Math.round(this.t.left), Math.round(this.t.top), Math.round(this.t.right), Math.round(this.t.bottom));
        this.n.setLayoutParams(layoutParams);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v5, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r3v11, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    private final boolean Q(int i) {
        if (i >= this.v.b.size()) {
            return false;
        }
        erwu erwuVar = (erwu) this.v.b.get(i);
        ArrayList<String> arrayList = new ArrayList();
        int iB = erxc.b(erwuVar.d);
        if (iB == 0) {
            iB = 1;
        }
        int i2 = iB - 2;
        if (i2 == 1 || i2 == 2) {
            for (erwr erwrVar : erwuVar.e) {
                if (erwrVar.c == 0) {
                    arrayList.add(erwrVar.b);
                }
            }
        } else if (i2 == 4) {
            erwy erwyVar = erwuVar.f;
            if (erwyVar == null) {
                erwyVar = erwy.a;
            }
            evsx evsxVar = erwyVar.d;
            int i3 = 0;
            while (i3 < evsxVar.size()) {
                int i4 = i3 + 1;
                if (((Integer) evsxVar.get(i3)).intValue() == 0) {
                    arrayList.add(String.valueOf(i4));
                }
                i3 = i4;
            }
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        evtg evtgVar = ((etdj) this.z.b.get(i)).d;
        for (String str : arrayList) {
            Iterator<E> it = evtgVar.iterator();
            while (it.hasNext()) {
                if (str.equals((String) it.next())) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.drin
    public final Point B() {
        Point pointA = drij.a(this);
        pointA.x = Math.min(pointA.x, this.s.b() - Math.round(this.t.left + this.t.right));
        return new Point(View.MeasureSpec.makeMeasureSpec(pointA.x, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(pointA.y, Integer.MIN_VALUE));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void C() {
        SurveyViewPager surveyViewPager = this.y;
        if (surveyViewPager == null || !(surveyViewPager.v() instanceof drix)) {
            return;
        }
        drix drixVar = (drix) this.y.v();
        ((InputMethodManager) drixVar.G().getSystemService("input_method")).hideSoftInputFromWindow(drixVar.d.getWindowToken(), 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r10v12, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r7v14, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01bf A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x017d A[SYNTHETIC] */
    @Override // defpackage.driv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D() {
        String str;
        C();
        SurveyViewPager surveyViewPager = this.y;
        erxa erxaVarB = surveyViewPager.v() == null ? null : surveyViewPager.v().b();
        if (erxaVarB != null) {
            etdj etdjVar = etdj.a;
            etdi etdiVar = (etdi) etdjVar.createBuilder();
            long j = erxaVarB.d;
            etdiVar.copyOnWrite();
            etdj etdjVar2 = (etdj) etdiVar.instance;
            etdjVar2.b |= 2;
            etdjVar2.e = j;
            Iterator<E> it = erxaVarB.g.iterator();
            while (true) {
                char c = 5;
                if (!it.hasNext()) {
                    break;
                }
                erww erwwVar = (erww) it.next();
                etdiVar.copyOnWrite();
                etdj etdjVar3 = (etdj) etdiVar.instance;
                etdjVar3.b |= 1;
                etdjVar3.c = true;
                int i = erxaVarB.c;
                int iB = erxc.b(i);
                if (iB != 0 && iB == 5) {
                    etdiVar.a(erwwVar.f);
                    etdiVar.copyOnWrite();
                    etdj etdjVar4 = (etdj) etdiVar.instance;
                    etdjVar4.b |= 4;
                    etdjVar4.f = true;
                } else {
                    int iB2 = erxc.b(i);
                    if (iB2 != 0 && iB2 == 4) {
                        int i2 = ((erww) erxaVarB.g.get(0)).d;
                        if (i2 == 0) {
                            c = 2;
                        } else if (i2 == 1) {
                            c = 3;
                        } else if (i2 == 2) {
                            c = 4;
                        } else if (i2 != 3) {
                            c = 0;
                        }
                        if (c == 0 || c != 4) {
                        }
                    }
                    etdiVar.a(erwwVar.e);
                    if (erwwVar.g) {
                        String str2 = erwwVar.e;
                        etdiVar.copyOnWrite();
                        etdj etdjVar5 = (etdj) etdiVar.instance;
                        str2.getClass();
                        etdjVar5.b |= 16;
                        etdjVar5.g = str2;
                    }
                }
            }
            etdj etdjVar6 = (etdj) etdiVar.build();
            int I = I();
            erwu erwuVar = (erwu) this.v.b.get(I);
            this.z.d(I, etdjVar6, erwuVar);
            List list = this.z.b;
            while (I < list.size()) {
                list.add(etdjVar);
            }
            if (I == list.size()) {
                int iB3 = erxc.b(erwuVar.d);
                if (iB3 != 0 && iB3 == 5) {
                    etdi etdiVar2 = (etdi) etdjVar6.toBuilder();
                    etdiVar2.copyOnWrite();
                    ((etdj) etdiVar2.instance).d = evsn.emptyProtobufList();
                    etdiVar2.a("");
                    etdjVar6 = (etdj) etdiVar2.build();
                }
                if (drhq.b(I, etdjVar6.e)) {
                    etdi etdiVar3 = (etdi) etdjVar6.toBuilder();
                    etdiVar3.copyOnWrite();
                    etdj.a((etdj) etdiVar3.instance);
                    etdjVar6 = (etdj) etdiVar3.build();
                }
                list.add(etdjVar6);
            }
        }
        if (this.y.x() || Q(I())) {
            Log.d("HatsLibSurveyActivity", "Survey completed, submitting.");
            G("a");
            this.q = true;
            L(false);
            AnimatorSet animatorSet = new AnimatorSet();
            ObjectAnimator duration = ObjectAnimator.ofFloat(this.o, "alpha", 0.0f).setDuration(350L);
            duration.addListener(new drhm(this));
            ValueAnimator duration2 = ValueAnimator.ofInt(this.n.getHeight(), this.E).setDuration(350L);
            duration2.setStartDelay(350L);
            duration2.addUpdateListener(new drhn(this));
            animatorSet.playTogether(duration, duration2);
            animatorSet.start();
            M(true);
            return;
        }
        G("pa");
        SurveyViewPager surveyViewPager2 = this.y;
        surveyViewPager2.l(surveyViewPager2.c + 1, true);
        surveyViewPager2.v().f();
        String strE = this.y.v().e();
        Pattern pattern = drig.a;
        Pattern pattern2 = drig.a;
        if (pattern2.matcher(strE).find()) {
            List list2 = this.z.b;
            Matcher matcher = pattern2.matcher(strE);
            while (matcher.find()) {
                String strGroup = matcher.group();
                int i3 = Integer.parseInt(matcher.group(1));
                int i4 = i3 - 1;
                if (i4 < 0 || i4 >= list2.size()) {
                    Log.e("AnswerPiping", "Failed to find a piped answer for question" + i3);
                } else {
                    etdj etdjVar7 = (etdj) list2.get(i4);
                    if ((etdjVar7.b & 16) != 0) {
                        str = etdjVar7.g;
                    }
                    if (str == null) {
                        strE = strE.replace(strGroup, str);
                    }
                }
                str = null;
                if (str == null) {
                }
            }
            this.y.v().q(strE);
        }
        this.z.e(I());
        N();
        K();
        Log.d("HatsLibSurveyActivity", String.format("Showing question: %d", Integer.valueOf(this.y.c + 1)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.drin
    public final void E(int i, int i2) throws Resources.NotFoundException {
        this.x++;
        Point point = this.r;
        point.x = Math.max(point.x, i);
        point.y = Math.max(point.y, i2);
        if (this.x == this.F.j()) {
            this.x = 0;
            FrameLayout frameLayout = (FrameLayout) findViewById(R.id.hats_lib_survey_controls_container);
            if (frameLayout != null) {
                point.y += frameLayout.getMeasuredHeight();
            }
            this.y.w();
            if (this.z.a.getString("t") == null) {
                G("sv");
            }
            O();
            Window window = getWindow();
            window.addFlags(2);
            window.clearFlags(32);
            window.addFlags(262144);
            window.setDimAmount(0.4f);
            if (this.s.a.getResources().getBoolean(R.bool.hats_lib_survey_should_display_close_button)) {
                findViewById(R.id.hats_lib_close_button).setVisibility(0);
            }
            K();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.driw
    public final void F(boolean z, ea eaVar) {
        if (drjg.m(eaVar) == this.y.c) {
            L(z);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void G(String str) {
        this.z.c(str);
        this.A.a(this.z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Activity
    public final void finish() {
        if (getCallingActivity() != null) {
            etdk etdkVar = (etdk) etdl.a.createBuilder();
            etdh etdhVar = this.u;
            etdkVar.copyOnWrite();
            etdl etdlVar = (etdl) etdkVar.instance;
            etdhVar.getClass();
            etdlVar.d = etdhVar;
            etdlVar.b |= 2;
            List list = this.z.b;
            etdkVar.copyOnWrite();
            etdl etdlVar2 = (etdl) etdkVar.instance;
            evtg evtgVar = etdlVar2.e;
            if (!evtgVar.c()) {
                etdlVar2.e = evsn.mutableCopy(evtgVar);
            }
            evpz.addAll(list, etdlVar2.e);
            int i = true == "a".equals(this.z.a.getString("t")) ? 1 : 2;
            etdkVar.copyOnWrite();
            etdl etdlVar3 = (etdl) etdkVar.instance;
            etdlVar3.c = i;
            etdlVar3.b = 1 | etdlVar3.b;
            setResult(-1, new Intent().putExtra("ExtraResultSurveyResponse", ((etdl) etdkVar.build()).toByteArray()).putExtra("ExtraResultAnswerBeaconString", this.z.a(false).getQuery()));
        }
        super.finish();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.abi, android.app.Activity
    public final void onBackPressed() {
        G("o");
        super.onBackPressed();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v50, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r0v56, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01db  */
    @Override // defpackage.eg, defpackage.abi, defpackage.hl, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected final void onCreate(Bundle bundle) throws Resources.NotFoundException {
        boolean z;
        int iB;
        super.onCreate(bundle);
        setTitle("");
        this.s = new drih(this);
        Intent intent = getIntent();
        this.w = intent.getStringExtra("SiteId");
        this.u = (etdh) drhy.a(etdh.a, intent.getByteArrayExtra("Survey"));
        this.v = (erxe) drhy.a(erxe.a, intent.getByteArrayExtra("SurveyPayload"));
        this.z = bundle == null ? (drhq) intent.getParcelableExtra("AnswerBeacon") : (drhq) bundle.getParcelable("AnswerBeacon");
        this.q = bundle != null && bundle.getBoolean("IsSubmitting");
        this.G = intent.getBooleanExtra("IsFullWidth", false);
        this.J = intent.getBooleanExtra("IgnoreFirstQuestion", false);
        this.I = intent.getIntExtra("PromplessRatingLogo", 0);
        if (this.w == null || this.u == null || this.z == null) {
            Log.e("HatsLibSurveyActivity", "Required EXTRAS not found in the intent, bailing out.");
            finish();
            return;
        }
        this.t = this.s.c(this.G);
        drhw.c().a().b();
        Log.d("HatsLibSurveyActivity", String.format("Activity %s with site ID: %s", bundle != null ? "created with savedInstanceState" : "created anew", this.w));
        this.A = new drhs(this.u.h, drht.a(this));
        setContentView(R.layout.hats_container);
        this.o = (LinearLayout) findViewById(R.id.hats_lib_survey_container);
        this.n = (FrameLayout) findViewById(R.id.hats_lib_overall_container);
        findViewById(R.id.hats_lib_close_button).setOnClickListener(new drhk(this));
        drij.c(findViewById(R.id.hats_lib_close_button_layout), findViewById(R.id.hats_lib_close_button), R.dimen.hats_lib_close_button_top_right_padding, R.dimen.hats_lib_close_button_top_right_padding);
        this.B = (LinearLayout) this.n.findViewById(R.id.hats_lib_thank_you);
        TextView textView = (TextView) this.n.findViewById(R.id.hats_lib_thank_you_text);
        this.C = textView;
        textView.setText(this.u.f);
        this.C.setContentDescription(this.u.f);
        this.E = getResources().getDimensionPixelSize(R.dimen.hats_lib_thank_you_height);
        String strJ = J();
        this.p = strJ;
        if (!strJ.isEmpty()) {
            this.E = getResources().getDimensionPixelSize(R.dimen.hats_lib_thank_you_with_followup_url_height);
            etdh etdhVar = this.u;
            String string = (etdhVar.b & 128) != 0 ? etdhVar.i : getResources().getString(R.string.hats_lib_thank_you_followup_message);
            TextView textView2 = (TextView) this.n.findViewById(R.id.hats_lib_follow_up_url);
            this.D = textView2;
            textView2.setClickable(true);
            this.D.setMovementMethod(LinkMovementMethod.getInstance());
            this.D.setText(string);
            this.D.setContentDescription(string);
            this.D.setOnClickListener(new drhl(this));
        }
        drij.b((ImageView) this.B.findViewById(R.id.hats_lib_thank_you_logo), this.I);
        if (this.v.b.size() > 1 || (iB = erxc.b(((erwu) this.v.b.get(0)).d)) == 0 || iB != 6) {
            z = true;
        } else {
            erwy erwyVar = ((erwu) this.v.b.get(0)).f;
            if (erwyVar == null) {
                erwyVar = erwy.a;
            }
            if (erwyVar.b == 5) {
                z = false;
            }
        }
        if (z) {
            getLayoutInflater().inflate(R.layout.hats_survey_controls, this.o);
        }
        if (this.J && (this.v.b.size() == 1 || Q(0))) {
            G("a");
            O();
            this.o.setVisibility(8);
            M(false);
            return;
        }
        if (this.J) {
            G("pa");
        }
        evtg evtgVar = this.v.b;
        if (this.J) {
            ArrayList arrayList = new ArrayList(evtgVar);
            arrayList.remove(0);
            this.F = new drjg(a(), arrayList, this.I);
        } else {
            this.F = new drjg(a(), evtgVar, this.I);
        }
        SurveyViewPager surveyViewPager = (SurveyViewPager) findViewById(R.id.hats_lib_survey_viewpager);
        this.y = surveyViewPager;
        surveyViewPager.j(this.F);
        this.y.setImportantForAccessibility(2);
        if (bundle != null) {
            this.y.k(bundle.getInt("CurrentQuestionIndex"));
        }
        if (z) {
            N();
        }
        this.z.e(I());
        this.o.setVisibility(0);
        this.o.forceLayout();
        if (z) {
            Button button = (Button) findViewById(R.id.hats_lib_next);
            button.setOnClickListener(new drhj(this));
            drij.c(findViewById(R.id.hats_lib_survey_controls_container), button, R.dimen.hats_lib_button_accessibility_padding, R.dimen.hats_lib_button_accessibility_padding);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.iy, defpackage.eg, android.app.Activity
    protected final void onDestroy() {
        super.onDestroy();
        if (isFinishing()) {
            drhw.c().a().a();
        }
        this.H.removeCallbacks(null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.iy, defpackage.eg, android.app.Activity
    protected final void onPostResume() {
        super.onPostResume();
        if (this.q && this.p.isEmpty()) {
            finish();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.abi, defpackage.hl, android.app.Activity
    protected final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("CurrentQuestionIndex", I());
        bundle.putBoolean("IsSubmitting", this.q);
        bundle.putParcelable("AnswerBeacon", this.z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Activity
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            Rect rect = new Rect();
            this.n.getGlobalVisibleRect(rect);
            if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY()) && this.q) {
                Log.d("HatsLibSurveyActivity", "User clicked outside of survey root container when showing thank-you page. Closing.");
                finish();
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }
}
