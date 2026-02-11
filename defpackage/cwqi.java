package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.net.Uri;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.shared.datamodel.data.suggestions.SmartSuggestionData;
import com.google.android.apps.messaging.shared.datamodel.data.suggestions.SuggestionData;
import com.google.android.apps.messaging.shared.datamodel.data.suggestions.impl.RbmSuggestionData;
import com.google.android.apps.messaging.shared.datamodel.data.suggestions.impl.SmartSuggestionItemSuggestionData;
import com.google.android.apps.messaging.ui.conversation.suggestions.common.ConversationSuggestionContainerView;
import com.google.android.apps.messaging.ui.conversation.suggestions.common.ConversationSuggestionStickerView;
import j$.util.Optional;
import java.util.ArrayList;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes3.dex */
public abstract class cwqi {
    public static final cqce k = cqce.g("Bugle", "ConversationSuggestionsController");
    private final cqmb a;
    private final acgu b;
    private final ajhd c;
    private final cogw d;
    private final cwtz e;
    private final aykm f;
    public cvuk l;
    public final Context m;
    public craz n;
    public final List o = new ArrayList();
    public final crba p;
    public final crqv q;
    public final fcsu r;
    public final eygg s;
    public final eigp t;
    public final fcsu u;
    public final fcsu v;
    public LinearLayout w;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cwqi(Context context, cqmb cqmbVar, acgu acguVar, crba crbaVar, crqv crqvVar, ajhd ajhdVar, cogw cogwVar, fcsu fcsuVar, aykm aykmVar, cwtz cwtzVar, eygg eyggVar, eigp eigpVar, fcsu fcsuVar2, fcsu fcsuVar3) {
        this.m = context;
        this.a = cqmbVar;
        this.b = acguVar;
        this.p = crbaVar;
        this.q = crqvVar;
        this.c = ajhdVar;
        this.d = cogwVar;
        this.r = fcsuVar;
        this.f = aykmVar;
        this.e = cwtzVar;
        this.s = eyggVar;
        this.t = eigpVar;
        this.u = fcsuVar2;
        this.v = fcsuVar3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void k(View view, cwtb cwtbVar) {
        Handler handler = view.getHandler();
        if (handler != null) {
            handler.postDelayed(new Runnable() { // from class: cwqb
                @Override // java.lang.Runnable
                public final void run() {
                }
            }, 500L);
        }
    }

    public abstract int a();

    protected abstract int b();

    protected abstract int c();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:83:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void d(cwty cwtyVar, cwtb cwtbVar) {
        boolean z;
        float fG;
        int dimensionPixelSize;
        int dimensionPixelSize2;
        int i;
        boolean z2;
        GradientDrawable gradientDrawable;
        ezan ezanVarB;
        ConversationSuggestionContainerView conversationSuggestionContainerViewE = cwtyVar.e();
        SuggestionData suggestionData = cwtyVar.b;
        boolean z3 = suggestionData instanceof SmartSuggestionData;
        if (!z3) {
            z = false;
        } else {
            if (bbfa.b(suggestionData) == ezan.EMOTION) {
                SmartSuggestionData smartSuggestionData = (SmartSuggestionData) suggestionData;
                conversationSuggestionContainerViewE.a.setVisibility(8);
                if (TextUtils.isEmpty(smartSuggestionData.u())) {
                    conversationSuggestionContainerViewE.b.setVisibility(8);
                } else {
                    conversationSuggestionContainerViewE.b(conversationSuggestionContainerViewE.getResources().getDimensionPixelSize(R.dimen.sticker_container_margin_top));
                    conversationSuggestionContainerViewE.b.setVisibility(0);
                    ConversationSuggestionStickerView conversationSuggestionStickerView = conversationSuggestionContainerViewE.b;
                    Uri uri = Uri.parse(smartSuggestionData.u());
                    if (conversationSuggestionStickerView.e == null) {
                        conversationSuggestionStickerView.e = ehqs.a(conversationSuggestionStickerView.b).c().q(rtj.e()).f(new cwsx(conversationSuggestionStickerView)).p(rqi.b());
                    }
                    conversationSuggestionStickerView.e.i(uri).v(conversationSuggestionStickerView.c);
                    if (cqbe.d()) {
                        if (((Boolean) crbf.r.e()).booleanValue()) {
                            ((TextView) conversationSuggestionStickerView.d.b()).setText(smartSuggestionData.o());
                        } else {
                            conversationSuggestionStickerView.d.g(8);
                        }
                    }
                }
                conversationSuggestionContainerViewE.setContentDescription(cwtyVar.b());
                if (conversationSuggestionContainerViewE.isAccessibilityFocused()) {
                    return;
                }
                k(conversationSuggestionContainerViewE, cwtbVar);
                return;
            }
            z = true;
        }
        conversationSuggestionContainerViewE.b(0);
        conversationSuggestionContainerViewE.b.setVisibility(8);
        conversationSuggestionContainerViewE.a.setVisibility(0);
        TextView textViewD = cwtyVar.d(c());
        textViewD.setText(cwtyVar.c());
        TextView textViewD2 = cwtyVar.d(c());
        CharSequence text = textViewD2.getText();
        Context context = this.m;
        float dimensionPixelSize3 = context.getResources().getDimensionPixelSize(R.dimen.conversation_suggestion_text_size);
        if (z3) {
            cqmb cqmbVar = this.a;
            if (cqmbVar.f() && ((ezanVarB = bbfa.b(suggestionData)) == ezan.EMOJI || (ezanVarB == ezan.FULL_MESSAGE && text != null && cqmbVar.g(text)))) {
                k.q("Setting emoji suggestion text size");
                if (context.getResources().getDimensionPixelSize(R.dimen.conversation_suggestion_emoji_only_text_size) < context.getResources().getDimensionPixelSize(R.dimen.conversation_suggestion_bubble_height)) {
                    dimensionPixelSize3 = context.getResources().getDimensionPixelSize(R.dimen.conversation_suggestion_emoji_only_text_size);
                }
            }
        }
        eygg eyggVar = this.s;
        if (((Optional) eyggVar.b()).isPresent()) {
            fG = ((cvul) ((Optional) eyggVar.b()).get()).g();
            cczi ccziVar = cvul.a;
            float fFloatValue = ((fG - ((Float) ccziVar.e()).floatValue()) / 2.0f) + ((Float) ccziVar.e()).floatValue();
            ViewGroup viewGroup = cwtyVar.e().a;
            LayerDrawable layerDrawable = (LayerDrawable) viewGroup.getBackground();
            if (layerDrawable != null && (gradientDrawable = (GradientDrawable) layerDrawable.findDrawableByLayerId(R.id.conversation_suggestion_bubble)) != null) {
                gradientDrawable.setCornerRadius(context.getResources().getDimensionPixelSize(R.dimen.conversation_suggestion_bubble_corner_radius_m2) * fFloatValue);
                viewGroup.setBackground(layerDrawable);
            }
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            layoutParams.height = (int) (context.getResources().getDimensionPixelSize(R.dimen.min_touch_target_size) * fFloatValue);
            viewGroup.setLayoutParams(layoutParams);
            viewGroup.setMinimumWidth((int) (context.getResources().getDimensionPixelOffset(R.dimen.conversation_suggestion_bubble_min_width) * fFloatValue));
        } else {
            fG = 1.0f;
        }
        textViewD2.setTextSize(0, dimensionPixelSize3 * fG);
        int iF = f();
        int iE = e();
        textViewD.setTextColor(iF);
        int iB = b();
        ImageView imageView = cwtyVar.c;
        if (imageView == null) {
            cwtyVar.c = (ImageView) cwtyVar.a.findViewById(iB);
            imageView = cwtyVar.c;
        }
        Optional optionalA = cwtyVar.a(iE);
        ezan ezanVarB2 = bbfa.b(suggestionData);
        boolean z4 = ezanVarB2 == ezan.CONTACT;
        boolean z5 = z4 && z && !TextUtils.isEmpty(((SmartSuggestionData) suggestionData).n());
        Resources resources = context.getResources();
        LinearLayout linearLayout = (LinearLayout) imageView.getParent();
        if (z4) {
            dimensionPixelSize = resources.getDimensionPixelSize(true != z5 ? R.dimen.conversation_suggestion_view_contact_share_bubble_container_start_padding : R.dimen.conversation_suggestion_contact_share_bubble_container_start_padding);
            dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.conversation_suggestion_contact_share_bubble_container_end_padding);
        } else {
            dimensionPixelSize = resources.getDimensionPixelSize(a());
            dimensionPixelSize2 = dimensionPixelSize;
        }
        linearLayout.setPadding(dimensionPixelSize, linearLayout.getPaddingTop(), dimensionPixelSize2, linearLayout.getPaddingBottom());
        if (optionalA.isEmpty()) {
            imageView.setVisibility(8);
        } else {
            if (z5) {
                i = R.dimen.conversation_suggestion_contact_icon_size;
                z2 = true;
            } else {
                i = R.dimen.conversation_suggestion_icon_size;
                z2 = false;
            }
            int dimensionPixelSize4 = resources.getDimensionPixelSize(i);
            int dimensionPixelSize5 = resources.getDimensionPixelSize(true != z2 ? R.dimen.conversation_suggestion_icon_right_margin : R.dimen.conversation_suggestion_view_contact_share_icon_end_margin);
            imageView.setAdjustViewBounds(false);
            if (ezanVarB2 == ezan.ASSISTANT_QUERY || ezanVarB2 == ezan.EMOTION) {
                imageView.setAdjustViewBounds(true);
            }
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(dimensionPixelSize4, dimensionPixelSize4);
            layoutParams2.setMarginEnd(dimensionPixelSize5);
            imageView.setLayoutParams(layoutParams2);
            ((rbr) optionalA.get()).w(new cwqh(imageView, suggestionData, imageView));
            imageView.setVisibility(0);
        }
        conversationSuggestionContainerViewE.setContentDescription(cwtyVar.b());
        if (conversationSuggestionContainerViewE.isAccessibilityFocused()) {
        }
    }

    protected abstract int e();

    protected abstract int f();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected void i(SuggestionData suggestionData, cwtb cwtbVar, View view) {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected void j(View view, final SuggestionData suggestionData, final cwtb cwtbVar) {
        view.setOnClickListener(new eifs(this.t, "com/google/android/apps/messaging/ui/conversation/suggestions/ConversationSuggestionsController", "setOnClickListener", 684, "ConversationSuggestionsController#onClick", new View.OnClickListener() { // from class: cwqc
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.a.l(suggestionData, cwtbVar);
            }
        }));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void l(SuggestionData suggestionData, cwtb cwtbVar) {
        if (suggestionData instanceof SmartSuggestionData) {
            ((crif) this.r.b()).n(suggestionData, ezai.CLICKED);
        }
        cwtbVar.b(suggestionData);
        if (suggestionData.f()) {
            return;
        }
        this.f.a(cwtbVar.a(), this.d.f().toEpochMilli()).s();
        boolean z = suggestionData instanceof RbmSuggestionData;
        ajhd ajhdVar = this.c;
        ajhdVar.V(z);
        if (z) {
            ajhdVar.W();
            ajhdVar.X();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void m() {
        craz crazVar = this.n;
        if (crazVar != null) {
            this.p.c(crazVar);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void n(ConversationSuggestionContainerView conversationSuggestionContainerView, SuggestionData suggestionData, cwtb cwtbVar) {
        cwty cwtxVar;
        boolean z = suggestionData instanceof SmartSuggestionData;
        cwtz cwtzVar = this.e;
        if (z) {
            ejwl.l(suggestionData instanceof SmartSuggestionItemSuggestionData);
            cwts cwtsVar = cwtzVar.a;
            SmartSuggestionItemSuggestionData smartSuggestionItemSuggestionData = (SmartSuggestionItemSuggestionData) suggestionData;
            ezan ezanVarL = smartSuggestionItemSuggestionData.l();
            int iOrdinal = ezanVarL.ordinal();
            if (iOrdinal != 0 && iOrdinal != 1 && iOrdinal != 2 && iOrdinal != 3 && iOrdinal != 30 && iOrdinal != 40) {
                switch (iOrdinal) {
                    default:
                        switch (iOrdinal) {
                            case 21:
                            case 23:
                                break;
                            case 22:
                                cwtxVar = new cwtr(cwtsVar.a, smartSuggestionItemSuggestionData, conversationSuggestionContainerView);
                                break;
                            default:
                                throw new IllegalStateException("Unexpected value: " + ezanVarL.a());
                        }
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                    case 14:
                    case 15:
                    case 16:
                    case 17:
                    case 18:
                    case 19:
                        throw new IllegalArgumentException("Unhandled suggestion type: " + ezanVarL.a());
                }
            }
            throw new IllegalArgumentException("Unhandled suggestion type: " + ezanVarL.a());
        }
        cwtw cwtwVar = cwtzVar.b;
        RbmSuggestionData rbmSuggestionData = (RbmSuggestionData) suggestionData;
        int suggestionType = rbmSuggestionData.b.getSuggestionType();
        if (suggestionType == 0) {
            cwtxVar = new cwtx(cwtwVar.a, rbmSuggestionData, conversationSuggestionContainerView);
        } else if (suggestionType == 1) {
            cwub cwubVar = cwtwVar.b;
            Context context = cwtwVar.a;
            cpbz cpbzVar = (cpbz) cwubVar.a.b();
            cpbzVar.getClass();
            context.getClass();
            rbmSuggestionData.getClass();
            conversationSuggestionContainerView.getClass();
            cwtxVar = new cwua(cpbzVar, context, rbmSuggestionData, conversationSuggestionContainerView);
        } else if (suggestionType == 2) {
            cwtxVar = new cwtt(cwtwVar.a, rbmSuggestionData, conversationSuggestionContainerView);
        } else if (suggestionType == 3) {
            cwtxVar = new cwtq(cwtwVar.a, rbmSuggestionData, conversationSuggestionContainerView);
        } else if (suggestionType == 4) {
            cwtxVar = new cwtu(cwtwVar.a, rbmSuggestionData, conversationSuggestionContainerView);
        } else {
            if (suggestionType != 5) {
                throw new IllegalArgumentException(a.g(suggestionType, "Unhandled suggestion type: "));
            }
            cwtxVar = new cwtv(cwtwVar.a, rbmSuggestionData, conversationSuggestionContainerView);
        }
        this.o.add(cwtxVar);
        d(cwtxVar, cwtbVar);
        if (cwtbVar.c()) {
            j(conversationSuggestionContainerView, suggestionData, cwtbVar);
        }
        conversationSuggestionContainerView.setVisibility(0);
        conversationSuggestionContainerView.setTag(suggestionData);
        if (bbfa.b(suggestionData) != ezan.ASSISTANT_QUERY) {
            conversationSuggestionContainerView.setTag(R.id.growthkit_view_tag, null);
        } else {
            conversationSuggestionContainerView.setTag(R.id.growthkit_view_tag, "ASSISTANT_SUGGESTION");
            this.b.a(5);
        }
    }
}
