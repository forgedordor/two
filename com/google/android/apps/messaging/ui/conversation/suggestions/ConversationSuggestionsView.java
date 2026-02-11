package com.google.android.apps.messaging.ui.conversation.suggestions;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import androidx.compose.ui.platform.ComposeView;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import com.google.android.apps.messaging.shared.datamodel.data.suggestions.SmartSuggestionData;
import com.google.android.apps.messaging.shared.datamodel.data.suggestions.SuggestionData;
import com.google.android.apps.messaging.ui.conversation.suggestions.ConversationSuggestionsView;
import com.google.android.apps.messaging.ui.conversation.suggestions.common.ConversationSuggestionContainerView;
import com.google.android.apps.messaging.ui.conversation.suggestions.tooltip.ConversationSuggestionsBugleTooltipView;
import defpackage.achu;
import defpackage.aijh;
import defpackage.aise;
import defpackage.bary;
import defpackage.cczi;
import defpackage.cpdw;
import defpackage.cqca;
import defpackage.cqec;
import defpackage.cqei;
import defpackage.craz;
import defpackage.crba;
import defpackage.crbf;
import defpackage.crif;
import defpackage.cvuk;
import defpackage.cwpx;
import defpackage.cwqa;
import defpackage.cwqi;
import defpackage.cwqt;
import defpackage.cwtb;
import defpackage.dakl;
import defpackage.dhic;
import defpackage.dlfg;
import defpackage.ekgb;
import defpackage.ekoe;
import defpackage.eygg;
import defpackage.ezai;
import defpackage.fcsu;
import defpackage.fdae;
import defpackage.hxd;
import defpackage.ztw;
import j$.util.Objects;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import java.util.List;
import java.util.function.Consumer;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class ConversationSuggestionsView extends cwqt {
    public aijh a;
    public achu b;
    public fcsu c;
    public cwpx d;
    public Optional e;
    private LinearLayout f;
    private HorizontalScrollView g;
    private cpdw h;
    private MessageIdType i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ConversationSuggestionsView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void f(final craz crazVar) {
        ConversationSuggestionsBugleTooltipView conversationSuggestionsBugleTooltipView = (ConversationSuggestionsBugleTooltipView) this.h.b();
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: cwqj
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                craz crazVar2 = crazVar;
                ConversationSuggestionsView conversationSuggestionsView = this.a;
                if (crazVar2 == craz.c) {
                    aise aiseVar = (aise) conversationSuggestionsView.c.b();
                    eliw eliwVar = (eliw) eliz.a.createBuilder();
                    eliwVar.getClass();
                    elgp.c(2, eliwVar);
                    elgp.b(4, eliwVar);
                    elja eljaVar = (elja) eljb.a.createBuilder();
                    eljaVar.getClass();
                    evsn evsnVarBuild = eljaVar.build();
                    evsnVarBuild.getClass();
                    eliwVar.copyOnWrite();
                    eliz elizVar = (eliz) eliwVar.instance;
                    elizVar.j = (eljb) evsnVarBuild;
                    elizVar.b |= 128;
                    aiseVar.a(elgp.a(eliwVar));
                } else if (crazVar2 == craz.d) {
                    conversationSuggestionsView.e.ifPresent(new Consumer() { // from class: cwqr
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Consumer
                        /* renamed from: accept */
                        public final void z(Object obj) {
                            ((clfb) obj).s(7);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Consumer andThen(Consumer consumer) {
                            return Consumer$CC.$default$andThen(this, consumer);
                        }
                    });
                }
                conversationSuggestionsView.b();
            }
        };
        View view = conversationSuggestionsBugleTooltipView.a;
        if (view != null) {
            view.setOnClickListener(onClickListener);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0123  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(List list, final cwtb cwtbVar) {
        craz crazVar;
        if (!dhic.a(list)) {
            MessageIdType messageIdTypeW = ((SuggestionData) list.get(0)).w();
            if (!Objects.equals(this.i, messageIdTypeW)) {
                this.i = messageIdTypeW;
                this.g.fullScroll(17);
            }
        }
        final cwpx cwpxVar = this.d;
        final LinearLayout linearLayout = this.f;
        eygg eyggVar = cwpxVar.s;
        ((Optional) eyggVar.b()).ifPresent(new Consumer() { // from class: cwqd
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Consumer
            /* renamed from: accept */
            public final void z(Object obj) {
                ((cvul) obj).i(cwpxVar.l);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
        cwpxVar.l = new cvuk() { // from class: cwqe
        };
        ((Optional) eyggVar.b()).ifPresent(new Consumer() { // from class: cwqf
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Consumer
            /* renamed from: accept */
            public final void z(Object obj) {
                ((cvul) obj).h(cwpxVar.l);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
        cwpxVar.o.clear();
        cwpxVar.w = linearLayout;
        if (linearLayout != null) {
            int i = 0;
            while (true) {
                if (i >= linearLayout.getChildCount()) {
                    break;
                }
                if (linearLayout.getChildAt(i).isAccessibilityFocused()) {
                    cwqi.k(linearLayout, cwtbVar);
                    break;
                }
                i++;
            }
        }
        if (dhic.a(list)) {
            cwpxVar.w.setVisibility(8);
            setVisibility(8);
            cqca.n("Bugle", "ConversationSuggestionsView (Chip List) rendering was unsuccessful.");
            return;
        }
        cwpxVar.w.setVisibility(0);
        if (list.get(0) instanceof SmartSuggestionData) {
            ((crif) cwpxVar.r.b()).o(list, ezai.SHOWN);
            if (((Boolean) ((cczi) crbf.ag.get()).e()).booleanValue()) {
                fcsu fcsuVar = cwpxVar.u;
                if (((Optional) fcsuVar.b()).isPresent()) {
                    linearLayout.removeAllViews();
                    for (int i2 = 0; i2 < ((ekoe) list).c; i2++) {
                        final SuggestionData suggestionData = (SuggestionData) list.get(i2);
                        dlfg dlfgVarA = ((ztw) ((Optional) fcsuVar.b()).get()).a(suggestionData);
                        if (dlfgVarA != null) {
                            fcsu fcsuVar2 = cwpxVar.v;
                            fdae fdaeVar = new fdae() { // from class: cwqg
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdae
                                public final Object invoke() {
                                    cwqi cwqiVar = cwpxVar;
                                    SuggestionData suggestionData2 = suggestionData;
                                    eigp eigpVar = cwqiVar.t;
                                    cwtb cwtbVar2 = cwtbVar;
                                    LinearLayout linearLayout2 = linearLayout;
                                    eieh eiehVarC = eigpVar.c("ConversationSuggestionsController#onClick", "com/google/android/apps/messaging/ui/conversation/suggestions/ConversationSuggestionsController", "bindSuggestions", 413);
                                    try {
                                        cwqiVar.i(suggestionData2, cwtbVar2, linearLayout2);
                                        eiehVarC.close();
                                        return fctx.a;
                                    } catch (Throwable th) {
                                        try {
                                            eiehVarC.close();
                                        } catch (Throwable th2) {
                                            th.addSuppressed(th2);
                                        }
                                        throw th;
                                    }
                                }
                            };
                            fcsuVar2.getClass();
                            linearLayout.getClass();
                            Context context = linearLayout.getContext();
                            context.getClass();
                            ComposeView composeView = new ComposeView(context, null, 0, 6, null);
                            composeView.a(new hxd(1231917205, true, new cwqa(fcsuVar2, dlfgVarA, fdaeVar)));
                            linearLayout.addView(composeView);
                        }
                    }
                } else {
                    int childCount = cwpxVar.w.getChildCount();
                    int i3 = ((ekoe) list).c;
                    int iMin = Math.min(childCount, i3);
                    for (int i4 = 0; i4 < iMin; i4++) {
                        SuggestionData suggestionData2 = (SuggestionData) list.get(i4);
                        ConversationSuggestionContainerView conversationSuggestionContainerView = (ConversationSuggestionContainerView) cwpxVar.w.getChildAt(i4);
                        conversationSuggestionContainerView.setHapticFeedbackEnabled(false);
                        cwpxVar.n(conversationSuggestionContainerView, suggestionData2, cwtbVar);
                    }
                    LayoutInflater layoutInflaterFrom = LayoutInflater.from(cwpxVar.m);
                    while (iMin < i3) {
                        SuggestionData suggestionData3 = (SuggestionData) list.get(iMin);
                        ConversationSuggestionContainerView conversationSuggestionContainerView2 = (ConversationSuggestionContainerView) layoutInflaterFrom.inflate(R.layout.conversation_suggestion_container_view, (ViewGroup) linearLayout, false);
                        conversationSuggestionContainerView2.a = (ViewGroup) LayoutInflater.from(conversationSuggestionContainerView2.getContext()).inflate(R.layout.conversation_suggestion_button, (ViewGroup) conversationSuggestionContainerView2, false);
                        conversationSuggestionContainerView2.addView(conversationSuggestionContainerView2.a);
                        linearLayout.addView(conversationSuggestionContainerView2);
                        cwpxVar.n(conversationSuggestionContainerView2, suggestionData3, cwtbVar);
                        iMin++;
                    }
                    while (i3 < childCount) {
                        cwpxVar.w.getChildAt(i3).setVisibility(8);
                        i3++;
                    }
                }
            }
        }
        if (cwtbVar.d()) {
            cwpx cwpxVar2 = this.d;
            craz crazVar2 = craz.a;
            cwpxVar2.n = crazVar2;
            if (list == null || list.isEmpty() || !(list.get(0) instanceof SmartSuggestionData) || ((Boolean) ((cczi) crbf.aY.get()).e()).booleanValue()) {
                crazVar = cwpxVar2.n;
            } else {
                crba crbaVar = cwpxVar2.p;
                craz crazVarA = crbaVar.a((SuggestionData) list.get(0));
                if (true == crbaVar.d(crazVarA)) {
                    crazVar2 = crazVarA;
                }
                cwpxVar2.n = crazVar2;
                if (craz.c.equals(cwpxVar2.n)) {
                    cwpxVar2.q.h("has_shown_assistant_tooltip", true);
                }
                crazVar = cwpxVar2.n;
            }
            int iOrdinal = crazVar.ordinal();
            if (iOrdinal == 1) {
                this.h.g(0);
                ((ConversationSuggestionsBugleTooltipView) this.h.b()).b(getResources().getString(R.string.p2p_conversation_suggestions_tooltip_title_text));
                ((ConversationSuggestionsBugleTooltipView) this.h.b()).a(getResources().getText(R.string.p2p_conversation_suggestions_tooltip_text), ekgb.r(new View.OnClickListener() { // from class: cwql
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.a.c();
                    }
                }));
                f(craz.b);
                return;
            }
            if (iOrdinal == 2) {
                this.h.g(0);
                ((ConversationSuggestionsBugleTooltipView) this.h.b()).b(getResources().getString(R.string.assistant_suggestions_tooltip_title_text));
                ((ConversationSuggestionsBugleTooltipView) this.h.b()).a(getResources().getText(R.string.assistant_suggestions_tooltip_text), ekgb.s(new View.OnClickListener() { // from class: cwqn
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ConversationSuggestionsView conversationSuggestionsView = this.a;
                        Activity activityE = dakl.e(conversationSuggestionsView);
                        if (activityE != null) {
                            ((aise) conversationSuggestionsView.c.b()).c(4, 2);
                            conversationSuggestionsView.b.e(activityE, (String) crbf.w.e());
                            conversationSuggestionsView.b();
                        }
                    }
                }, new View.OnClickListener() { // from class: cwqo
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ConversationSuggestionsView conversationSuggestionsView = this.a;
                        ((aise) conversationSuggestionsView.c.b()).b(4);
                        conversationSuggestionsView.c();
                    }
                }));
                ((aise) this.c.b()).d(4);
                f(craz.c);
                return;
            }
            if (iOrdinal == 3) {
                this.h.g(0);
                ((ConversationSuggestionsBugleTooltipView) this.h.b()).b(getResources().getString(R.string.reminder_suggestions_tooltip_title_text));
                ((ConversationSuggestionsBugleTooltipView) this.h.b()).a(getResources().getText(R.string.reminder_suggestions_tooltip_text), ekgb.r(new View.OnClickListener() { // from class: cwqp
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ConversationSuggestionsView conversationSuggestionsView = this.a;
                        conversationSuggestionsView.e.ifPresent(new Consumer() { // from class: cwqk
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Consumer
                            /* renamed from: accept */
                            public final void z(Object obj) {
                                ((clfb) obj).s(8);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                return Consumer$CC.$default$andThen(this, consumer);
                            }
                        });
                        conversationSuggestionsView.c();
                    }
                }));
                this.e.ifPresent(new Consumer() { // from class: cwqq
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Consumer
                    /* renamed from: accept */
                    public final void z(Object obj) {
                        ((clfb) obj).r(6);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                        return Consumer$CC.$default$andThen(this, consumer);
                    }
                });
                f(craz.d);
                return;
            }
            if (iOrdinal == 4) {
                this.h.g(0);
                ((ConversationSuggestionsBugleTooltipView) this.h.b()).b(getResources().getString(R.string.emotion_suggestions_tooltip_title_text));
                ((ConversationSuggestionsBugleTooltipView) this.h.b()).a(getResources().getText(R.string.emotion_suggestions_tooltip_text), ekgb.r(new View.OnClickListener() { // from class: cwqm
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.a.c();
                    }
                }));
                f(craz.e);
                return;
            }
            if (iOrdinal != 5) {
                this.h.g(8);
                return;
            }
            this.h.g(0);
            ((ConversationSuggestionsBugleTooltipView) this.h.b()).b(getResources().getString(R.string.calendar_suggestions_tooltip_title_text));
            ((ConversationSuggestionsBugleTooltipView) this.h.b()).a(getResources().getText(R.string.calendar_suggestions_tooltip_text), ekoe.a);
            f(craz.f);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b() {
        this.d.m();
        final View viewB = this.h.b();
        long jA = cqei.a(viewB.getContext());
        ObjectAnimator duration = ObjectAnimator.ofFloat(viewB, "alpha", 0.0f).setDuration(jA);
        viewB.getClass();
        ValueAnimator duration2 = ValueAnimator.ofInt(viewB.getMeasuredHeight(), 0).setDuration(jA);
        duration2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: cqea
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                valueAnimator.getClass();
                View view = viewB;
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                Object animatedValue = valueAnimator.getAnimatedValue();
                animatedValue.getClass();
                layoutParams.height = ((Integer) animatedValue).intValue();
                view.setLayoutParams(layoutParams);
            }
        });
        duration2.getClass();
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(duration, duration2);
        animatorSet.setInterpolator(cqei.b);
        animatorSet.addListener(new cqec(viewB));
        viewB.clearAnimation();
        animatorSet.start();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c() {
        this.a.h(getContext());
        b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup, android.view.View
    protected final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (((Boolean) ((cczi) crbf.ag.get()).e()).booleanValue()) {
            dakl.g(this);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup, android.view.View
    protected final void onDetachedFromWindow() {
        this.d.b = bary.a;
        super.onDetachedFromWindow();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    protected final void onFinishInflate() {
        super.onFinishInflate();
        this.f = (LinearLayout) findViewById(R.id.suggestion_list_container);
        cpdw cpdwVar = new cpdw(this, R.id.p2p_conversation_suggestions_tooltip_view_stub, R.id.p2p_conversation_suggestions_tooltip);
        this.h = cpdwVar;
        cpdwVar.f(R.layout.bugle_tooltip_view_gm3);
        this.g = (HorizontalScrollView) findViewById(R.id.suggestion_list_scroll_view);
    }
}
