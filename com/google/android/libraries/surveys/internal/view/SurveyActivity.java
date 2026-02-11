package com.google.android.libraries.surveys.internal.view;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.google.android.apps.messaging.R;
import com.google.android.libraries.surveys.internal.view.SystemInfoDialogFragment;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import defpackage.abs;
import defpackage.ea;
import defpackage.ecpo;
import defpackage.ecqk;
import defpackage.ecql;
import defpackage.ecqp;
import defpackage.ecqv;
import defpackage.ecrq;
import defpackage.ecrv;
import defpackage.ecrw;
import defpackage.ecrz;
import defpackage.ecse;
import defpackage.ecsh;
import defpackage.ecsi;
import defpackage.ecsj;
import defpackage.ecuw;
import defpackage.ecvk;
import defpackage.ecvq;
import defpackage.ecvr;
import defpackage.ecwe;
import defpackage.expi;
import defpackage.expk;
import defpackage.expq;
import defpackage.exqw;
import defpackage.fbkv;
import defpackage.fble;
import defpackage.fblh;
import defpackage.fcur;
import defpackage.fr;
import defpackage.iy;
import defpackage.kzc;
import defpackage.ldn;
import defpackage.len;
import defpackage.ley;

/* compiled from: PG */
/* loaded from: classes5.dex */
public class SurveyActivity extends iy implements ecvr {
    public ecvq n;
    private final abs o = new ecvk(this);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ecvl
    public final boolean aX() {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ecvl
    public final boolean aY() {
        return this.n.m();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ecta
    public final void aZ() {
        this.n.j(false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ecvl
    public final void e() {
        this.n.e();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ecvl
    public final void f() {
        ImageButton imageButton = (ImageButton) this.n.b(R.id.survey_close_button);
        if (imageButton != null) {
            imageButton.setVisibility(8);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:104:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x03d4  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x03e0  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x03e6  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x03f1  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x02a0  */
    @Override // defpackage.eg, defpackage.abi, defpackage.hl, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected final void onCreate(Bundle bundle) throws Resources.NotFoundException {
        expq expqVar;
        boolean zM;
        String str;
        expk expkVar;
        String str2;
        expk expkVar2;
        String str3;
        SurveyViewPager surveyViewPager;
        expi expiVar;
        super.onCreate(bundle);
        final ecvq ecvqVar = new ecvq(this, a(), this);
        this.n = ecvqVar;
        if (ecrz.b == null) {
            ecvqVar.v.finish();
        } else {
            Activity activity = ecvqVar.v;
            Intent intent = activity.getIntent();
            if (intent.getBooleanExtra("IsDismissing", false)) {
                activity.finish();
            } else {
                activity.setTitle("");
                String stringExtra = intent.getStringExtra("TriggerId");
                ecvqVar.c = null;
                ecvqVar.b = null;
                ecsj ecsjVar = ecrz.c;
                if (ecrz.b(fble.b(ecrz.b))) {
                    byte[] byteArrayExtra = intent.getByteArrayExtra("SurveyPayload");
                    if (byteArrayExtra != null) {
                        ecvqVar.b = (expq) ecse.c(expq.a, byteArrayExtra);
                    }
                    byte[] byteArrayExtra2 = intent.getByteArrayExtra("SurveySession");
                    if (byteArrayExtra2 != null) {
                        ecvqVar.c = (exqw) ecse.c(exqw.a, byteArrayExtra2);
                    }
                } else {
                    ecvqVar.b = (expq) ecse.c(expq.a, intent.getByteArrayExtra("SurveyPayload"));
                    ecvqVar.c = (exqw) ecse.c(exqw.a, intent.getByteArrayExtra("SurveySession"));
                }
                if (bundle != null) {
                    ecvqVar.e = (ecqp) bundle.getParcelable("Answer");
                    ecvqVar.k = bundle.getBoolean("IsSubmitting");
                    ecvqVar.g = bundle.getBundle("SingleSelectOrdinalAnswerMappings");
                    if (ecvqVar.g == null) {
                        ecvqVar.g = new Bundle();
                    }
                } else {
                    ecvqVar.e = (ecqp) intent.getParcelableExtra("Answer");
                    ecvqVar.k = intent.getBooleanExtra("IsSubmitting", false);
                }
                ecvqVar.t = intent.getBooleanExtra("IgnoreFirstQuestion", false);
                ecvqVar.n = intent.getBooleanExtra("keepNextButtonForLastQuestion", false);
                ecvqVar.o = intent.getBooleanExtra("isCarDisplayFullyReachable", true);
                ecvqVar.p = intent.getBooleanExtra("isCarDisplayRightOfUser", true);
                ecvqVar.s = intent.hasExtra("LogoResId") ? Integer.valueOf(intent.getIntExtra("LogoResId", 0)) : null;
                if (stringExtra == null || (expqVar = ecvqVar.b) == null || expqVar.g.size() == 0 || ecvqVar.e == null || ecvqVar.c == null) {
                    Log.e("SurveyActivityImpl", "Required EXTRAS not found in the intent, bailing out.");
                    activity.finish();
                } else {
                    expi expiVar2 = ecvqVar.b.c;
                    if (expiVar2 == null) {
                        expiVar2 = expi.a;
                    }
                    boolean z = expiVar2.b || ecvqVar.t;
                    if (ecrz.d()) {
                        ecqk ecqkVarC = ecvqVar.c();
                        if (ecqkVarC != null) {
                            if (bundle == null) {
                                if (!z) {
                                    z = false;
                                }
                                z = true;
                            }
                            ecql.a.e(ecqkVarC);
                        }
                        long j = ecse.a;
                        ecvqVar.f = new ecqv(activity, stringExtra, ecvqVar.c);
                        activity.setContentView(R.layout.survey_container);
                        ecvqVar.h = (ScrollView) ecvqVar.b(R.id.survey_main_scroll_view);
                        ecvqVar.j = (LinearLayout) ecvqVar.b(R.id.survey_container);
                        ecvqVar.i = (MaterialCardView) ecvqVar.b(R.id.survey_overall_container);
                        if (Build.VERSION.SDK_INT >= 35) {
                            final FrameLayout frameLayout = (FrameLayout) ecvqVar.b(R.id.fl_card_container);
                            ecsh ecshVar = ecsh.d;
                            ecsh[] ecshVarArr = {ecshVar};
                            frameLayout.getClass();
                            final boolean zQ = fcur.Q(ecshVarArr, ecsh.a);
                            final boolean zQ2 = fcur.Q(ecshVarArr, ecsh.c);
                            final boolean zQ3 = fcur.Q(ecshVarArr, ecsh.b);
                            final boolean zQ4 = fcur.Q(ecshVarArr, ecshVar);
                            frameLayout.setFitsSystemWindows(false);
                            frameLayout.setClipToPadding(false);
                            final kzc kzcVarD = kzc.d(frameLayout.getPaddingLeft(), frameLayout.getPaddingTop(), frameLayout.getPaddingRight(), frameLayout.getPaddingBottom());
                            ldn ldnVar = new ldn() { // from class: ecsg
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.ldn
                                public final lgt ez(View view, lgt lgtVar) {
                                    view.getClass();
                                    boolean z2 = zQ;
                                    kzc kzcVarF = lgtVar.f(655);
                                    int i = z2 ? kzcVarF.b : 0;
                                    int i2 = zQ2 ? kzcVarF.c : 0;
                                    int i3 = zQ3 ? kzcVarF.d : 0;
                                    int i4 = zQ4 ? kzcVarF.e : 0;
                                    View view2 = frameLayout;
                                    kzc kzcVar = kzcVarD;
                                    kzc kzcVarD2 = kzc.d(i, i2, i3, i4);
                                    int i5 = kzcVarD2.b;
                                    int i6 = kzcVarD2.c;
                                    int i7 = kzcVarD2.d;
                                    int i8 = kzcVarD2.e;
                                    kzc kzcVarD3 = kzc.d(kzcVar.b + i5, kzcVar.c + i6, kzcVar.d + i7, kzcVar.e + i8);
                                    view2.setPadding(kzcVarD3.b, kzcVarD3.c, kzcVarD3.d, kzcVarD3.e);
                                    return lgtVar.n(i5, i6, i7, i8);
                                }
                            };
                            int[] iArr = ley.a;
                            len.k(frameLayout, ldnVar);
                            if (frameLayout.isAttachedToWindow()) {
                                frameLayout.requestApplyInsets();
                            } else {
                                frameLayout.addOnAttachStateChangeListener(new ecsi());
                            }
                        }
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ecvqVar.h.getLayoutParams();
                        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ecvqVar.i.getLayoutParams();
                        if (ecrq.d(ecvqVar.h.getContext())) {
                            if (!ecvqVar.o) {
                                layoutParams.width = ecvqVar.h.getContext().getResources().getDimensionPixelOffset(R.dimen.survey_container_max_width_wide_screen);
                                layoutParams.gravity = true != ecvqVar.p ? 85 : 83;
                            }
                            layoutParams2.width = -2;
                        } else {
                            layoutParams2.width = ecrq.a(ecvqVar.i.getContext());
                        }
                        ecvqVar.h.setLayoutParams(layoutParams);
                        ecvqVar.i.setLayoutParams(layoutParams2);
                        ecvqVar.h.setFocusable(false);
                        final String str4 = TextUtils.isEmpty(ecvqVar.e.b) ? null : ecvqVar.e.b;
                        ImageButton imageButton = (ImageButton) ecvqVar.b(R.id.survey_close_button);
                        imageButton.setImageDrawable(ecrw.f(activity));
                        imageButton.setOnClickListener(new View.OnClickListener() { // from class: ecvn
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                ecsc ecscVar = new ecsc();
                                ecvq ecvqVar2 = ecvqVar;
                                ecvqVar2.o(6);
                                ecse.h(ecvqVar2.j);
                                Activity activity2 = ecvqVar2.v;
                                activity2.finish();
                                ecsb.d(ecscVar, activity2, str4);
                            }
                        });
                        ecvqVar.m = intent.getIntExtra("StartingQuestionIndex", 1);
                        zM = ecvqVar.m();
                        activity.getLayoutInflater().inflate(R.layout.survey_controls, ecvqVar.j);
                        ecsj ecsjVar2 = ecrz.c;
                        if (ecrz.b(fblh.c(ecrz.b))) {
                            ecvqVar.j(zM);
                        } else if (!zM) {
                            ecvqVar.j(false);
                        }
                        if (z) {
                            ecvqVar.p();
                        } else {
                            ecrv ecrvVar = new ecrv() { // from class: ecvo
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.ecrv
                                public final void a() {
                                    ecsc ecscVar = new ecsc();
                                    SystemInfoDialogFragment systemInfoDialogFragment = new SystemInfoDialogFragment();
                                    Bundle bundle2 = new Bundle(2);
                                    String str5 = str4;
                                    bundle2.putString("EXTRA_ACCOUNT_NAME", str5);
                                    ecvq ecvqVar2 = ecvqVar;
                                    bundle2.putBundle("EXTRA_PSD_BUNDLE", ecse.b(ecvqVar2.e.c));
                                    systemInfoDialogFragment.at(bundle2);
                                    fr frVar = ecvqVar2.x;
                                    systemInfoDialogFragment.s(frVar, "com.google.android.libraries.surveys.internal.view.SystemInfoDialogFragment");
                                    frVar.al();
                                    ecsb.c(ecscVar, ecvqVar2.v, str5);
                                }
                            };
                            expk expkVar3 = ecvqVar.b.i;
                            if (expkVar3 == null) {
                                expkVar3 = expk.a;
                            }
                            if ((expkVar3.b & 1) == 0) {
                                str = null;
                                expkVar = ecvqVar.b.i;
                                if (((expkVar != null ? expk.a : expkVar).b & 2) == 0) {
                                    str2 = null;
                                    expkVar2 = ecvqVar.b.i;
                                    if (((expkVar2 != null ? expk.a : expkVar2).b & 4) == 0) {
                                        str3 = null;
                                        ecrw.c(activity, (TextView) ecvqVar.b(R.id.survey_controls_legal_text), str4, str, str2, str3, ecrvVar);
                                    } else {
                                        if (expkVar2 == null) {
                                            expkVar2 = expk.a;
                                        }
                                        if (expkVar2.e.length() > 0) {
                                            expk expkVar4 = ecvqVar.b.i;
                                            if (expkVar4 == null) {
                                                expkVar4 = expk.a;
                                            }
                                            str3 = expkVar4.e;
                                        }
                                        ecrw.c(activity, (TextView) ecvqVar.b(R.id.survey_controls_legal_text), str4, str, str2, str3, ecrvVar);
                                    }
                                } else {
                                    if (expkVar == null) {
                                        expkVar = expk.a;
                                    }
                                    if (expkVar.d.length() > 0) {
                                        expk expkVar5 = ecvqVar.b.i;
                                        if (expkVar5 == null) {
                                            expkVar5 = expk.a;
                                        }
                                        str2 = expkVar5.d;
                                    }
                                    expkVar2 = ecvqVar.b.i;
                                    if (((expkVar2 != null ? expk.a : expkVar2).b & 4) == 0) {
                                    }
                                }
                            } else {
                                expk expkVar6 = ecvqVar.b.i;
                                if (expkVar6 == null) {
                                    expkVar6 = expk.a;
                                }
                                if (expkVar6.c.length() > 0) {
                                    expk expkVar7 = ecvqVar.b.i;
                                    if (expkVar7 == null) {
                                        expkVar7 = expk.a;
                                    }
                                    str = expkVar7.c;
                                }
                                expkVar = ecvqVar.b.i;
                                if (((expkVar != null ? expk.a : expkVar).b & 2) == 0) {
                                }
                            }
                        }
                        ecvqVar.u = (ecpo) intent.getSerializableExtra("SurveyCompletionStyle");
                        ecpo ecpoVar = ecvqVar.u;
                        fr frVar = ecvqVar.x;
                        expq expqVar2 = ecvqVar.b;
                        Integer num = ecvqVar.s;
                        boolean z2 = ecvqVar.t;
                        ecwe ecweVar = new ecwe(frVar, expqVar2, num, z2, ecuw.b(z2, expqVar2, ecvqVar.e), ecpoVar, ecvqVar.m);
                        ecvqVar.d = (SurveyViewPager) ecvqVar.b(R.id.survey_viewpager);
                        SurveyViewPager surveyViewPager2 = ecvqVar.d;
                        surveyViewPager2.l = ecvqVar.w;
                        surveyViewPager2.j(ecweVar);
                        ecvqVar.d.setImportantForAccessibility(2);
                        if (bundle != null) {
                            ecvqVar.d.k(bundle.getInt("CurrentQuestionIndexForViewPager"));
                        }
                        if (zM) {
                            ecvqVar.k();
                        }
                        ecvqVar.j.setVisibility(0);
                        ecvqVar.j.forceLayout();
                        if (ecvqVar.t) {
                            ecvqVar.h();
                            ecvqVar.l();
                            ecvqVar.o(5);
                        }
                        if (zM) {
                            ((MaterialButton) ecvqVar.b(R.id.survey_next)).setOnClickListener(new View.OnClickListener() { // from class: ecvp
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    ecsc ecscVar = new ecsc();
                                    ecvq ecvqVar2 = ecvqVar;
                                    ecvqVar2.f();
                                    ecsb.e(ecscVar, ecvqVar2.v, str4);
                                }
                            });
                        }
                        Window window = activity.getWindow();
                        window.addFlags(2);
                        window.clearFlags(32);
                        window.addFlags(262144);
                        window.setDimAmount(0.4f);
                        ecvqVar.b(R.id.survey_close_button).setVisibility(0);
                        surveyViewPager = ecvqVar.d;
                        if (surveyViewPager != null && surveyViewPager.A()) {
                            expiVar = ecvqVar.b.c;
                            if (expiVar == null) {
                                expiVar = expi.a;
                            }
                            if (!expiVar.b) {
                                ecvqVar.o(2);
                            }
                        }
                        if (intent.hasExtra("IsPausing")) {
                            MaterialButton materialButton = (MaterialButton) ecvqVar.b(R.id.survey_next);
                            if (materialButton != null) {
                                ecvqVar.l = materialButton.isEnabled();
                            }
                            ecvqVar.g(intent.getBooleanExtra("IsPausing", false));
                        }
                    } else {
                        if (bundle == null) {
                            if (!z) {
                                z = false;
                            }
                            z = true;
                            long j2 = ecse.a;
                            ecvqVar.f = new ecqv(activity, stringExtra, ecvqVar.c);
                            activity.setContentView(R.layout.survey_container);
                            ecvqVar.h = (ScrollView) ecvqVar.b(R.id.survey_main_scroll_view);
                            ecvqVar.j = (LinearLayout) ecvqVar.b(R.id.survey_container);
                            ecvqVar.i = (MaterialCardView) ecvqVar.b(R.id.survey_overall_container);
                            if (Build.VERSION.SDK_INT >= 35) {
                            }
                            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) ecvqVar.h.getLayoutParams();
                            FrameLayout.LayoutParams layoutParams22 = (FrameLayout.LayoutParams) ecvqVar.i.getLayoutParams();
                            if (ecrq.d(ecvqVar.h.getContext())) {
                            }
                            ecvqVar.h.setLayoutParams(layoutParams3);
                            ecvqVar.i.setLayoutParams(layoutParams22);
                            ecvqVar.h.setFocusable(false);
                            if (TextUtils.isEmpty(ecvqVar.e.b)) {
                            }
                            ImageButton imageButton2 = (ImageButton) ecvqVar.b(R.id.survey_close_button);
                            imageButton2.setImageDrawable(ecrw.f(activity));
                            imageButton2.setOnClickListener(new View.OnClickListener() { // from class: ecvn
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    ecsc ecscVar = new ecsc();
                                    ecvq ecvqVar2 = ecvqVar;
                                    ecvqVar2.o(6);
                                    ecse.h(ecvqVar2.j);
                                    Activity activity2 = ecvqVar2.v;
                                    activity2.finish();
                                    ecsb.d(ecscVar, activity2, str4);
                                }
                            });
                            ecvqVar.m = intent.getIntExtra("StartingQuestionIndex", 1);
                            zM = ecvqVar.m();
                            activity.getLayoutInflater().inflate(R.layout.survey_controls, ecvqVar.j);
                            ecsj ecsjVar22 = ecrz.c;
                            if (ecrz.b(fblh.c(ecrz.b))) {
                            }
                            if (z) {
                            }
                            ecvqVar.u = (ecpo) intent.getSerializableExtra("SurveyCompletionStyle");
                            ecpo ecpoVar2 = ecvqVar.u;
                            fr frVar2 = ecvqVar.x;
                            expq expqVar22 = ecvqVar.b;
                            Integer num2 = ecvqVar.s;
                            boolean z22 = ecvqVar.t;
                            ecwe ecweVar2 = new ecwe(frVar2, expqVar22, num2, z22, ecuw.b(z22, expqVar22, ecvqVar.e), ecpoVar2, ecvqVar.m);
                            ecvqVar.d = (SurveyViewPager) ecvqVar.b(R.id.survey_viewpager);
                            SurveyViewPager surveyViewPager22 = ecvqVar.d;
                            surveyViewPager22.l = ecvqVar.w;
                            surveyViewPager22.j(ecweVar2);
                            ecvqVar.d.setImportantForAccessibility(2);
                            if (bundle != null) {
                            }
                            if (zM) {
                            }
                            ecvqVar.j.setVisibility(0);
                            ecvqVar.j.forceLayout();
                            if (ecvqVar.t) {
                            }
                            if (zM) {
                            }
                            Window window2 = activity.getWindow();
                            window2.addFlags(2);
                            window2.clearFlags(32);
                            window2.addFlags(262144);
                            window2.setDimAmount(0.4f);
                            ecvqVar.b(R.id.survey_close_button).setVisibility(0);
                            surveyViewPager = ecvqVar.d;
                            if (surveyViewPager != null) {
                                expiVar = ecvqVar.b.c;
                                if (expiVar == null) {
                                }
                                if (!expiVar.b) {
                                }
                            }
                            if (intent.hasExtra("IsPausing")) {
                            }
                        }
                        ecql.a.d();
                        long j22 = ecse.a;
                        ecvqVar.f = new ecqv(activity, stringExtra, ecvqVar.c);
                        activity.setContentView(R.layout.survey_container);
                        ecvqVar.h = (ScrollView) ecvqVar.b(R.id.survey_main_scroll_view);
                        ecvqVar.j = (LinearLayout) ecvqVar.b(R.id.survey_container);
                        ecvqVar.i = (MaterialCardView) ecvqVar.b(R.id.survey_overall_container);
                        if (Build.VERSION.SDK_INT >= 35) {
                        }
                        FrameLayout.LayoutParams layoutParams32 = (FrameLayout.LayoutParams) ecvqVar.h.getLayoutParams();
                        FrameLayout.LayoutParams layoutParams222 = (FrameLayout.LayoutParams) ecvqVar.i.getLayoutParams();
                        if (ecrq.d(ecvqVar.h.getContext())) {
                        }
                        ecvqVar.h.setLayoutParams(layoutParams32);
                        ecvqVar.i.setLayoutParams(layoutParams222);
                        ecvqVar.h.setFocusable(false);
                        if (TextUtils.isEmpty(ecvqVar.e.b)) {
                        }
                        ImageButton imageButton22 = (ImageButton) ecvqVar.b(R.id.survey_close_button);
                        imageButton22.setImageDrawable(ecrw.f(activity));
                        imageButton22.setOnClickListener(new View.OnClickListener() { // from class: ecvn
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                ecsc ecscVar = new ecsc();
                                ecvq ecvqVar2 = ecvqVar;
                                ecvqVar2.o(6);
                                ecse.h(ecvqVar2.j);
                                Activity activity2 = ecvqVar2.v;
                                activity2.finish();
                                ecsb.d(ecscVar, activity2, str4);
                            }
                        });
                        ecvqVar.m = intent.getIntExtra("StartingQuestionIndex", 1);
                        zM = ecvqVar.m();
                        activity.getLayoutInflater().inflate(R.layout.survey_controls, ecvqVar.j);
                        ecsj ecsjVar222 = ecrz.c;
                        if (ecrz.b(fblh.c(ecrz.b))) {
                        }
                        if (z) {
                        }
                        ecvqVar.u = (ecpo) intent.getSerializableExtra("SurveyCompletionStyle");
                        ecpo ecpoVar22 = ecvqVar.u;
                        fr frVar22 = ecvqVar.x;
                        expq expqVar222 = ecvqVar.b;
                        Integer num22 = ecvqVar.s;
                        boolean z222 = ecvqVar.t;
                        ecwe ecweVar22 = new ecwe(frVar22, expqVar222, num22, z222, ecuw.b(z222, expqVar222, ecvqVar.e), ecpoVar22, ecvqVar.m);
                        ecvqVar.d = (SurveyViewPager) ecvqVar.b(R.id.survey_viewpager);
                        SurveyViewPager surveyViewPager222 = ecvqVar.d;
                        surveyViewPager222.l = ecvqVar.w;
                        surveyViewPager222.j(ecweVar22);
                        ecvqVar.d.setImportantForAccessibility(2);
                        if (bundle != null) {
                        }
                        if (zM) {
                        }
                        ecvqVar.j.setVisibility(0);
                        ecvqVar.j.forceLayout();
                        if (ecvqVar.t) {
                        }
                        if (zM) {
                        }
                        Window window22 = activity.getWindow();
                        window22.addFlags(2);
                        window22.clearFlags(32);
                        window22.addFlags(262144);
                        window22.setDimAmount(0.4f);
                        ecvqVar.b(R.id.survey_close_button).setVisibility(0);
                        surveyViewPager = ecvqVar.d;
                        if (surveyViewPager != null) {
                        }
                        if (intent.hasExtra("IsPausing")) {
                        }
                    }
                }
            }
        }
        c().b(this, this.o);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.iy, defpackage.eg, android.app.Activity
    protected final void onDestroy() {
        super.onDestroy();
        ecvq ecvqVar = this.n;
        if (ecrz.b == null) {
            return;
        }
        if (ecrz.d()) {
            ecqk ecqkVarC = ecvqVar.c();
            if (ecvqVar.v.isFinishing() && ecqkVarC != null) {
                ecql.a.c(ecqkVarC);
            }
        } else if (ecvqVar.v.isFinishing()) {
            ecql.a.b();
        }
        ecvqVar.q.removeCallbacks(ecvqVar.r);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.abi, android.app.Activity
    protected final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        ecvq ecvqVar = this.n;
        if (intent.getBooleanExtra("IsDismissing", false)) {
            ecvqVar.v.finish();
        }
        if (intent.hasExtra("IsPausing")) {
            ecvqVar.g(intent.getBooleanExtra("IsPausing", false));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.abi, defpackage.hl, android.app.Activity
    protected final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        ecvq ecvqVar = this.n;
        ecsj ecsjVar = ecrz.c;
        if (ecrz.b(fblh.c(ecrz.b))) {
            SurveyViewPager surveyViewPager = ecvqVar.d;
            bundle.putInt("CurrentQuestionIndexForViewPager", surveyViewPager != null ? surveyViewPager.c : 0);
        } else {
            bundle.putInt("CurrentQuestionIndexForViewPager", ecvqVar.a());
        }
        bundle.putBoolean("IsSubmitting", ecvqVar.k);
        bundle.putParcelable("Answer", ecvqVar.e);
        bundle.putBundle("SingleSelectOrdinalAnswerMappings", ecvqVar.g);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Activity
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ecsj ecsjVar = ecrz.c;
        if (!fbkv.b(this)) {
            return this.n.n(motionEvent);
        }
        if (this.n.n(motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ecta
    public final void p() {
        this.n.f();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ectb
    public final void q(boolean z, ea eaVar) {
        ecvq ecvqVar = this.n;
        if (ecvqVar.k || ecwe.m(eaVar) != ecvqVar.d.c) {
            return;
        }
        ecvqVar.i(z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ecta
    public final void t(boolean z) {
        this.n.i(z);
    }

    @Override // defpackage.ecvr
    public final Activity b() {
        return this;
    }
}
