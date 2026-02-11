package com.google.android.setupdesign;

import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.PersistableBundle;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.ViewTreeObserver;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.TextView;
import com.google.android.apps.messaging.R;
import com.google.android.setupcompat.internal.TemplateLayout;
import com.google.android.setupcompat.logging.CustomEvent;
import com.google.android.setupcompat.logging.MetricKey;
import com.google.android.setupdesign.GlifLayout;
import com.google.android.setupdesign.view.BottomScrollView;
import defpackage.efrl;
import defpackage.efsf;
import defpackage.efsh;
import defpackage.efsj;
import defpackage.efss;
import defpackage.efsz;
import defpackage.efta;
import defpackage.eftc;
import defpackage.efte;
import defpackage.eftj;
import defpackage.eftm;
import defpackage.eftn;
import defpackage.efto;
import defpackage.eftq;
import defpackage.efua;
import defpackage.efuc;
import defpackage.efue;
import defpackage.efuf;
import defpackage.efuh;
import defpackage.efui;
import defpackage.efuj;
import defpackage.efuk;
import defpackage.eful;
import defpackage.efum;
import defpackage.efun;
import defpackage.efuo;
import defpackage.efup;
import defpackage.efuq;
import defpackage.pru;

/* compiled from: PG */
/* loaded from: classes5.dex */
public class GlifLayout extends efrl {
    public static final /* synthetic */ int g = 0;
    private static final efte h = new efte(GlifLayout.class);
    private ColorStateList i;
    private boolean j;
    private boolean k;
    private ViewTreeObserver.OnScrollChangedListener l;
    private ColorStateList m;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public GlifLayout(Context context) {
        this(context, 0, 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean s(ScrollView scrollView) {
        return scrollView != null && scrollView.canScrollVertically(1);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean t(ScrollView scrollView) {
        View childAt;
        return (scrollView == null || (childAt = scrollView.getChildAt(0)) == null || childAt.getHeight() <= scrollView.getHeight()) ? false : true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void u(AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        int iA;
        int iA2;
        int iA3;
        if (isInEditMode()) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, eftq.h, i, 0);
        this.k = e() && typedArrayObtainStyledAttributes.getBoolean(4, false);
        k(efue.class, new efue(this, attributeSet, i));
        k(efua.class, new efua(this, attributeSet, i));
        k(efuf.class, new efuf(this, attributeSet, i));
        k(efui.class, new efui(this));
        k(efuj.class, new efuj(this, attributeSet, i));
        k(efuh.class, new efuh(this));
        k(efuc.class, new efuc(this));
        k(efuk.class, new efuk());
        ScrollView scrollViewN = n();
        if (scrollViewN != null) {
            if (scrollViewN instanceof BottomScrollView) {
            } else {
                Log.w("ScrollViewDelegate", "Cannot set non-BottomScrollView. Found=".concat(scrollViewN.toString()));
            }
        }
        ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(2);
        if (colorStateList != null) {
            this.i = colorStateList;
            v();
            ProgressBar progressBarA = ((efuj) i(efuj.class)).a();
            if (progressBarA != null) {
                progressBarA.setIndeterminateTintList(colorStateList);
                progressBarA.setProgressBackgroundTintList(colorStateList);
            }
        }
        if (r() && !f()) {
            getRootView().setBackgroundColor(efsj.h(getContext()).c(getContext(), efsh.CONFIG_LAYOUT_BACKGROUND_COLOR));
        }
        View viewG = g(R.id.sud_layout_content);
        if (viewG != null) {
            if (e()) {
                efun.a(viewG);
            }
            if (!(this instanceof efto)) {
                Context context = viewG.getContext();
                efsj efsjVarH = efsj.h(context);
                efsh efshVar = efsh.CONFIG_CONTENT_PADDING_TOP;
                boolean zT = efsjVarH.t(efshVar);
                if (e() && zT && (iA3 = (int) efsj.h(context).a(context, efshVar)) != viewG.getPaddingTop()) {
                    viewG.setPadding(viewG.getPaddingStart(), iA3, viewG.getPaddingEnd(), viewG.getPaddingBottom());
                }
            }
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.sud_glif_land_middle_horizontal_spacing);
        if (e()) {
            efsj efsjVarH2 = efsj.h(getContext());
            efsh efshVar2 = efsh.CONFIG_LAND_MIDDLE_HORIZONTAL_SPACING;
            if (efsjVarH2.t(efshVar2)) {
                dimensionPixelSize = (int) efsj.h(getContext()).a(getContext(), efshVar2);
            }
        }
        View viewG2 = g(R.id.sud_landscape_header_area);
        if (viewG2 != null) {
            if (e()) {
                efsj efsjVarH3 = efsj.h(getContext());
                efsh efshVar3 = efsh.CONFIG_LAYOUT_MARGIN_END;
                if (efsjVarH3.t(efshVar3)) {
                    iA2 = (int) efsj.h(getContext()).a(getContext(), efshVar3);
                } else {
                    TypedArray typedArrayObtainStyledAttributes2 = getContext().obtainStyledAttributes(new int[]{R.attr.sudMarginEnd});
                    int dimensionPixelSize2 = typedArrayObtainStyledAttributes2.getDimensionPixelSize(0, 0);
                    typedArrayObtainStyledAttributes2.recycle();
                    iA2 = dimensionPixelSize2;
                }
                viewG2.setPadding(viewG2.getPaddingStart(), viewG2.getPaddingTop(), (dimensionPixelSize / 2) - iA2, viewG2.getPaddingBottom());
            }
        }
        View viewG3 = g(R.id.sud_landscape_content_area);
        if (viewG3 != null) {
            if (e()) {
                efsj efsjVarH4 = efsj.h(getContext());
                efsh efshVar4 = efsh.CONFIG_LAYOUT_MARGIN_START;
                if (efsjVarH4.t(efshVar4)) {
                    iA = (int) efsj.h(getContext()).a(getContext(), efshVar4);
                } else {
                    TypedArray typedArrayObtainStyledAttributes3 = getContext().obtainStyledAttributes(new int[]{R.attr.sudMarginStart});
                    int dimensionPixelSize3 = typedArrayObtainStyledAttributes3.getDimensionPixelSize(0, 0);
                    typedArrayObtainStyledAttributes3.recycle();
                    iA = dimensionPixelSize3;
                }
                viewG3.setPadding(viewG2 != null ? (dimensionPixelSize / 2) - iA : 0, viewG3.getPaddingTop(), viewG3.getPaddingEnd(), viewG3.getPaddingBottom());
            }
        }
        if (efsj.s(getContext())) {
            View viewG4 = g(R.id.sud_header_scroll_view);
            if (viewG4 != null) {
                viewG4.setFocusable(false);
            }
            View viewG5 = g(R.id.sud_scroll_view);
            if (viewG5 != null) {
                viewG5.setFocusable(false);
            }
        }
        this.m = typedArrayObtainStyledAttributes.getColorStateList(0);
        v();
        this.j = typedArrayObtainStyledAttributes.getBoolean(1, true);
        v();
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(3, 0);
        if (resourceId != 0) {
            ViewStub viewStub = (ViewStub) g(R.id.sud_layout_sticky_header);
            viewStub.setLayoutResource(resourceId);
            viewStub.inflate();
        }
        if (efsj.r(getContext())) {
            o();
        }
        if (efsj.r(getContext())) {
            final Activity activityE = efsj.e(getContext());
            final efuc efucVar = (efuc) i(efuc.class);
            if (efucVar != null) {
                Button buttonA = efucVar.a();
                if (buttonA != null) {
                    buttonA.setVisibility(0);
                    efucVar.b().setVisibility(0);
                }
                final View.OnClickListener onClickListener = new View.OnClickListener() { // from class: eftl
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i2 = GlifLayout.g;
                        activityE.onBackPressed();
                    }
                };
                Button buttonA2 = efucVar.a();
                if (buttonA2 != null) {
                    buttonA2.setOnClickListener(new View.OnClickListener() { // from class: efub
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            onClickListener.onClick(view);
                            efucVar.c++;
                        }
                    });
                }
            } else {
                h.f("FloatingBackButtonMixin button is null");
            }
        } else {
            h.a("isGlifExpressiveEnabled is false");
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void v() {
        int defaultColor;
        if (g(R.id.suc_layout_status) != null) {
            ColorStateList colorStateList = this.m;
            if (colorStateList != null) {
                defaultColor = colorStateList.getDefaultColor();
            } else {
                ColorStateList colorStateList2 = this.i;
                defaultColor = colorStateList2 != null ? colorStateList2.getDefaultColor() : 0;
            }
            ((efsz) i(efsz.class)).a(this.j ? new eftn(defaultColor) : new ColorDrawable(defaultColor));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.efrl, com.google.android.setupcompat.internal.TemplateLayout
    protected View a(LayoutInflater layoutInflater, int i) {
        if (i == 0) {
            Context context = getContext();
            boolean zN = efsj.n(context);
            boolean zB = pru.a(context).b(efsj.e(context));
            h.c("isEmbeddedActivityOnePaneEnabled = " + zN + "; isActivityEmbedded = " + zB);
            if (zN && zB) {
                i = q() ? R.layout.sud_glif_expressive_embedded_template : R.layout.sud_glif_embedded_template;
            } else if (q()) {
                i = R.layout.sud_glif_expressive_template;
            } else {
                Context context2 = getContext();
                int i2 = eftc.a;
                i = (Build.VERSION.SDK_INT < 34 || !efsj.q(context2)) ? R.layout.sud_glif_template : R.layout.sud_glif_template_two_pane;
            }
        }
        return h(layoutInflater, R.style.SudThemeGlif_Light, i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.efrl, com.google.android.setupcompat.internal.TemplateLayout
    protected ViewGroup b(int i) {
        if (i == 0) {
            i = R.id.sud_layout_content;
        }
        return super.b(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int l() {
        TypedValue typedValue = new TypedValue();
        getContext().getTheme().resolveAttribute(R.attr.sudFooterBackgroundColor, typedValue, true);
        return typedValue.data;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ScrollView m() {
        View viewG = g(R.id.sud_header_scroll_view);
        if (viewG instanceof ScrollView) {
            return (ScrollView) viewG;
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ScrollView n() {
        View viewG = g(R.id.sud_scroll_view);
        if (viewG instanceof ScrollView) {
            return (ScrollView) viewG;
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected void o() {
        final ScrollView scrollViewN = n();
        if (scrollViewN != null) {
            scrollViewN.getViewTreeObserver().addOnScrollChangedListener(this.l);
        }
        final ScrollView scrollViewM = m();
        if (scrollViewM != null) {
            scrollViewM.getViewTreeObserver().addOnScrollChangedListener(this.l);
        }
        if (scrollViewN == null && scrollViewM == null) {
            return;
        }
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: eftk
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                if (GlifLayout.t(scrollViewN) || GlifLayout.t(scrollViewM)) {
                    this.a.p(false);
                }
            }
        }, 100L);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.efrl, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        PersistableBundle persistableBundle;
        super.onDetachedFromWindow();
        if (Build.VERSION.SDK_INT >= 29 && eftj.a(this.b.getIntent()) && efsj.r(getContext())) {
            efuc efucVar = (efuc) i(efuc.class);
            if (efucVar != null) {
                persistableBundle = new PersistableBundle();
                persistableBundle.putInt("BackButton_onClickCount", efucVar.c);
            } else {
                persistableBundle = PersistableBundle.EMPTY;
            }
            CustomEvent customEventB = CustomEvent.b(MetricKey.b("SetupDesignMetrics", this.b), persistableBundle);
            efsf.a(getContext(), customEventB);
            h.c("SetupDesignMetrics=".concat(CustomEvent.a(customEventB).toString()));
        }
        ScrollView scrollViewN = n();
        if (scrollViewN != null) {
            scrollViewN.getViewTreeObserver().removeOnScrollChangedListener(this.l);
        }
        ScrollView scrollViewM = m();
        if (scrollViewM != null) {
            scrollViewM.getViewTreeObserver().removeOnScrollChangedListener(this.l);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:24:0x009d  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected final void onFinishInflate() {
        FrameLayout frameLayoutB;
        int i;
        int dimension;
        super.onFinishInflate();
        efuf efufVar = (efuf) i(efuf.class);
        if (efuo.c(efufVar.a)) {
            ImageView imageViewB = efufVar.b();
            FrameLayout frameLayoutA = efufVar.a();
            if (imageViewB != null && frameLayoutA != null) {
                Context context = imageViewB.getContext();
                int iA = efuo.a(context);
                if (iA != 0 && !efsj.r(context) && (imageViewB.getLayoutParams() instanceof FrameLayout.LayoutParams)) {
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageViewB.getLayoutParams();
                    layoutParams.gravity = iA;
                    imageViewB.setLayoutParams(layoutParams);
                }
                efsj efsjVarH = efsj.h(context);
                efsh efshVar = efsh.CONFIG_ICON_SIZE;
                if (efsjVarH.t(efshVar)) {
                    imageViewB.getViewTreeObserver().addOnPreDrawListener(new eful(imageViewB));
                    ViewGroup.LayoutParams layoutParams2 = imageViewB.getLayoutParams();
                    layoutParams2.height = (int) efsj.h(context).a(context, efshVar);
                    layoutParams2.width = -2;
                    imageViewB.setScaleType(ImageView.ScaleType.FIT_CENTER);
                    Drawable drawable = imageViewB.getDrawable();
                    if (drawable != null) {
                        int intrinsicWidth = drawable.getIntrinsicWidth();
                        int intrinsicHeight = drawable.getIntrinsicHeight();
                        if (intrinsicWidth <= intrinsicHeight + intrinsicHeight || layoutParams2.height <= (dimension = (int) context.getResources().getDimension(R.dimen.sud_horizontal_icon_height))) {
                            i = 0;
                        } else {
                            i = layoutParams2.height - dimension;
                            layoutParams2.height = dimension;
                        }
                        ViewGroup.LayoutParams layoutParams3 = frameLayoutA.getLayoutParams();
                        efsj efsjVarH2 = efsj.h(context);
                        efsh efshVar2 = efsh.CONFIG_ICON_MARGIN_TOP;
                        if (efsjVarH2.t(efshVar2) && (layoutParams3 instanceof ViewGroup.MarginLayoutParams)) {
                            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3;
                            int iA2 = (int) efsj.h(context).a(context, efshVar2);
                            if (efsj.r(context)) {
                                i /= 2;
                            }
                            marginLayoutParams.setMargins(marginLayoutParams.leftMargin, iA2 + i, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
                        }
                    }
                }
            }
        }
        efue efueVar = (efue) i(efue.class);
        TemplateLayout templateLayout = efueVar.a;
        TextView textView = (TextView) templateLayout.g(R.id.suc_layout_title);
        if (efuo.c(templateLayout)) {
            View viewG = templateLayout.g(R.id.sud_layout_header);
            efun.a(viewG);
            if (textView != null) {
                efuq.a(textView, new efup(efsh.CONFIG_HEADER_TEXT_COLOR, efsh.CONFIG_HEADER_TEXT_SIZE, efsh.CONFIG_HEADER_FONT_FAMILY, efsh.CONFIG_HEADER_FONT_WEIGHT, efsh.CONFIG_HEADER_TEXT_MARGIN_TOP, efsh.CONFIG_HEADER_TEXT_MARGIN_BOTTOM, efsh.CONFIG_HEADER_FONT_VARIATION_SETTINGS, efuo.a(textView.getContext())));
            }
            ViewGroup viewGroup = (ViewGroup) viewG;
            if (viewGroup != null) {
                Context context2 = viewGroup.getContext();
                viewGroup.setBackgroundColor(efsj.h(context2).c(context2, efsh.CONFIG_HEADER_AREA_BACKGROUND_COLOR));
                efsj efsjVarH3 = efsj.h(context2);
                efsh efshVar3 = efsh.CONFIG_HEADER_CONTAINER_MARGIN_BOTTOM;
                if (efsjVarH3.t(efshVar3)) {
                    ViewGroup.LayoutParams layoutParams4 = viewGroup.getLayoutParams();
                    if (layoutParams4 instanceof ViewGroup.MarginLayoutParams) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams4;
                        marginLayoutParams2.setMargins(marginLayoutParams2.leftMargin, marginLayoutParams2.topMargin, marginLayoutParams2.rightMargin, (int) efsj.h(context2).a(context2, efshVar3));
                        viewGroup.setLayoutParams(layoutParams4);
                    }
                }
            }
        }
        efueVar.c();
        if (efueVar.b) {
            efueVar.b(textView);
        }
        TemplateLayout templateLayout2 = ((efua) i(efua.class)).a;
        TextView textView2 = (TextView) templateLayout2.g(R.id.sud_layout_subtitle);
        if (textView2 != null && efuo.c(templateLayout2)) {
            efuq.a(textView2, new efup(efsh.CONFIG_DESCRIPTION_TEXT_COLOR, efsh.CONFIG_DESCRIPTION_LINK_TEXT_COLOR, efsh.CONFIG_DESCRIPTION_TEXT_SIZE, efsh.CONFIG_DESCRIPTION_FONT_FAMILY, efsh.CONFIG_DESCRIPTION_FONT_WEIGHT, efsh.CONFIG_DESCRIPTION_LINK_FONT_FAMILY, efsh.CONFIG_DESCRIPTION_TEXT_MARGIN_TOP, efsh.CONFIG_DESCRIPTION_TEXT_MARGIN_BOTTOM, efuo.a(textView2.getContext())));
        }
        efuj efujVar = (efuj) i(efuj.class);
        ProgressBar progressBarA = efujVar.a();
        if (efujVar.b && progressBarA != null) {
            if (((GlifLayout) efujVar.a).r()) {
                Context context3 = progressBarA.getContext();
                ViewGroup.LayoutParams layoutParams5 = progressBarA.getLayoutParams();
                if (layoutParams5 instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams5;
                    int iB = marginLayoutParams3.topMargin;
                    efsj efsjVarH4 = efsj.h(context3);
                    efsh efshVar4 = efsh.CONFIG_PROGRESS_BAR_MARGIN_TOP;
                    if (efsjVarH4.t(efshVar4)) {
                        iB = (int) efsj.h(context3).b(context3, efshVar4, context3.getResources().getDimension(R.dimen.sud_progress_bar_margin_top));
                    }
                    int iB2 = marginLayoutParams3.bottomMargin;
                    efsj efsjVarH5 = efsj.h(context3);
                    efsh efshVar5 = efsh.CONFIG_PROGRESS_BAR_MARGIN_BOTTOM;
                    if (efsjVarH5.t(efshVar5)) {
                        iB2 = (int) efsj.h(context3).b(context3, efshVar5, context3.getResources().getDimension(R.dimen.sud_progress_bar_margin_bottom));
                    }
                    if (iB != marginLayoutParams3.topMargin || iB2 != marginLayoutParams3.bottomMargin) {
                        marginLayoutParams3.setMargins(marginLayoutParams3.leftMargin, iB, marginLayoutParams3.rightMargin, iB2);
                    }
                }
            } else {
                Context context4 = progressBarA.getContext();
                ViewGroup.LayoutParams layoutParams6 = progressBarA.getLayoutParams();
                if (layoutParams6 instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams6;
                    marginLayoutParams4.setMargins(marginLayoutParams4.leftMargin, (int) context4.getResources().getDimension(R.dimen.sud_progress_bar_margin_top), marginLayoutParams4.rightMargin, (int) context4.getResources().getDimension(R.dimen.sud_progress_bar_margin_bottom));
                }
            }
        }
        TemplateLayout templateLayout3 = ((efui) i(efui.class)).a;
        if (efuo.c(templateLayout3)) {
            ImageView imageView = (ImageView) templateLayout3.g(R.id.sud_account_avatar);
            TextView textView3 = (TextView) templateLayout3.g(R.id.sud_account_name);
            LinearLayout linearLayout = (LinearLayout) templateLayout3.g(R.id.sud_layout_profile);
            efun.a(templateLayout3.g(R.id.sud_layout_header));
            if (imageView != null && textView3 != null) {
                Context context5 = imageView.getContext();
                ViewGroup.LayoutParams layoutParams7 = imageView.getLayoutParams();
                if (layoutParams7 instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams5 = (ViewGroup.MarginLayoutParams) layoutParams7;
                    marginLayoutParams5.setMargins(marginLayoutParams5.leftMargin, marginLayoutParams5.topMargin, (int) efsj.h(context5).a(context5, efsh.CONFIG_ACCOUNT_AVATAR_MARGIN_END), marginLayoutParams5.bottomMargin);
                }
                imageView.setMaxHeight((int) efsj.h(context5).b(context5, efsh.CONFIG_ACCOUNT_AVATAR_SIZE, context5.getResources().getDimension(R.dimen.sud_account_avatar_max_height)));
                textView3.setTextSize(0, (int) efsj.h(context5).b(context5, efsh.CONFIG_ACCOUNT_NAME_TEXT_SIZE, context5.getResources().getDimension(R.dimen.sud_account_name_text_size)));
                Typeface typefaceCreate = Typeface.create(efsj.h(context5).j(context5, efsh.CONFIG_ACCOUNT_NAME_FONT_FAMILY), 0);
                if (typefaceCreate != null) {
                    textView3.setTypeface(typefaceCreate);
                }
                linearLayout.setGravity(efuo.a(linearLayout.getContext()));
            }
        }
        efuc efucVar = (efuc) i(efuc.class);
        if (efuo.c(efucVar.a) && efucVar.b() != null && (frameLayoutB = efucVar.b()) != null) {
            Context context6 = frameLayoutB.getContext();
            ViewGroup.LayoutParams layoutParams8 = frameLayoutB.getLayoutParams();
            int dimension2 = (int) context6.getResources().getDimension(R.dimen.sud_glif_expressive_back_button_height);
            int iA3 = efum.a(context6, efsh.CONFIG_ICON_SIZE, 0);
            int i2 = iA3 > dimension2 ? iA3 - dimension2 : 0;
            ViewGroup.MarginLayoutParams marginLayoutParams6 = (ViewGroup.MarginLayoutParams) layoutParams8;
            int iA4 = efum.a(context6, efsh.CONFIG_ICON_MARGIN_TOP, marginLayoutParams6.topMargin);
            if (i2 != 0) {
                iA4 += i2 / 2;
            }
            int iA5 = marginLayoutParams6.leftMargin;
            efsj efsjVarH6 = efsj.h(context6);
            efsh efshVar6 = efsh.CONFIG_LAYOUT_MARGIN_START;
            if (efsjVarH6.t(efshVar6)) {
                iA5 = efum.a(context6, efshVar6, marginLayoutParams6.leftMargin) - ((int) context6.getResources().getDimension(R.dimen.sud_glif_expressive_back_button_padding_start));
            }
            if (iA4 != marginLayoutParams6.topMargin || iA5 != marginLayoutParams6.leftMargin) {
                FrameLayout.LayoutParams layoutParams9 = new FrameLayout.LayoutParams(-2, -2);
                layoutParams9.setMargins(iA5, iA4, marginLayoutParams6.rightMargin, marginLayoutParams6.bottomMargin);
                frameLayoutB.setLayoutParams(layoutParams9);
            }
        }
        TextView textView4 = (TextView) g(R.id.sud_layout_description);
        if (textView4 != null) {
            if (this.k) {
                efuq.a(textView4, new efup(efsh.CONFIG_DESCRIPTION_TEXT_COLOR, efsh.CONFIG_DESCRIPTION_LINK_TEXT_COLOR, efsh.CONFIG_DESCRIPTION_TEXT_SIZE, efsh.CONFIG_DESCRIPTION_FONT_FAMILY, efsh.CONFIG_DESCRIPTION_FONT_WEIGHT, efsh.CONFIG_DESCRIPTION_LINK_FONT_FAMILY, null, null, efuo.a(textView4.getContext())));
            } else if (e()) {
                efup efupVar = new efup(null, null, null, null, null, null, null, null, efuo.a(textView4.getContext()));
                efuq.b(textView4, efupVar);
                textView4.setGravity(efupVar.j);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void p(boolean z) {
        LinearLayout linearLayout;
        efss efssVar = (efss) i(efss.class);
        efta eftaVar = (efta) i(efta.class);
        if (efssVar == null || (linearLayout = efssVar.g) == null) {
            return;
        }
        if (z) {
            linearLayout.setBackgroundColor(0);
            if (eftaVar != null) {
                eftaVar.a(0);
                return;
            }
            return;
        }
        linearLayout.setBackgroundColor(l());
        if (eftaVar != null) {
            eftaVar.a(l());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected final boolean q() {
        return efsj.r(getContext()) && Build.VERSION.SDK_INT >= 35;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean r() {
        if (this.k) {
            return true;
        }
        return e() && efsj.w(getContext());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public GlifLayout(Context context, int i) {
        this(context, i, 0);
    }

    public GlifLayout(Context context, int i, int i2) throws Resources.NotFoundException {
        super(context, i, i2);
        this.j = true;
        this.k = false;
        this.l = new eftm(this);
        u(null, R.attr.sudLayoutTheme);
    }

    public GlifLayout(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        this.j = true;
        this.k = false;
        this.l = new eftm(this);
        u(attributeSet, R.attr.sudLayoutTheme);
    }

    public GlifLayout(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        super(context, attributeSet, i);
        this.j = true;
        this.k = false;
        this.l = new eftm(this);
        u(attributeSet, i);
    }
}
