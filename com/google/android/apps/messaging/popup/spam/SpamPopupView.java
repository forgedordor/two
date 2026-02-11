package com.google.android.apps.messaging.popup.spam;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.popup.spam.SpamPopupView;
import defpackage.ahal;
import defpackage.ahar;
import defpackage.cczi;
import defpackage.cdag;
import defpackage.cpef;
import defpackage.dajs;
import defpackage.eebt;
import defpackage.fcsu;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class SpamPopupView extends ahal {
    public static final cczi a = cdag.g(cdag.b, "spam_promo_popup_learn_more_url", "https://support.google.com/messages?p=spamdetection");
    static final cczi b = cdag.g(cdag.b, "spam_promo_popup_learn_more_help_and_feedback_topic", "spamdetection");
    public fcsu c;
    public fcsu d;
    public ahar e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public SpamPopupView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0045  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onFinishInflate() throws Resources.NotFoundException {
        CharSequence charSequenceE;
        super.onFinishInflate();
        Resources resources = getContext().getResources();
        TextView textView = (TextView) findViewById(R.id.spam_popup_text_paragraph);
        String strA = cpef.a(getContext());
        String string = resources.getString(R.string.spam_protection_consent_string, strA);
        final String str = (String) b.e();
        final String str2 = (String) a.e();
        if (TextUtils.isEmpty(str)) {
            charSequenceE = string;
            if (!TextUtils.isEmpty(str2)) {
                charSequenceE = dajs.e(getContext(), string, strA, new View.OnClickListener() { // from class: ahao
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        SpamPopupView spamPopupView = this.a;
                        ahar aharVar = spamPopupView.e;
                        if (aharVar != null && !((Boolean) crtr.c.e()).booleanValue()) {
                            ((aise) ((ahan) aharVar).d.b()).c(2, 2);
                        }
                        String str3 = str;
                        if (!TextUtils.isEmpty(str3)) {
                            ((achu) spamPopupView.d.b()).d(spamPopupView.getContext(), str3);
                        } else {
                            ((aijh) spamPopupView.c.b()).t(spamPopupView.getContext(), str2);
                        }
                    }
                });
            }
        }
        textView.setText(charSequenceE);
        eebt.b(textView);
        eebt.c(textView);
        findViewById(R.id.conversation_list_spam_popup_positive_button).setOnClickListener(new View.OnClickListener() { // from class: ahap
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ahar aharVar = this.a.e;
                if (aharVar != null) {
                    ahan ahanVar = (ahan) aharVar;
                    csel cselVar = (csel) ahanVar.b.b();
                    if (crxi.a()) {
                        cselVar.b();
                    } else {
                        cselVar.a(((crre) cselVar.e.b()).a("spam_protection_feature_consent"));
                    }
                    cselVar.c();
                    if (crtr.d()) {
                        ((aise) ahanVar.d.b()).e(2, 2);
                        ahanVar.d();
                    }
                }
            }
        });
        findViewById(R.id.conversation_list_spam_popup_negative_button).setOnClickListener(new View.OnClickListener() { // from class: ahaq
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SpamPopupView spamPopupView = this.a;
                ahar aharVar = spamPopupView.e;
                if (aharVar != null) {
                    Context context = spamPopupView.getContext();
                    ahan ahanVar = (ahan) aharVar;
                    ((csel) ahanVar.b.b()).c();
                    if (crtr.d()) {
                        ((aise) ahanVar.d.b()).b(2);
                    }
                    ahanVar.d();
                    ((aijh) ahanVar.c.b()).y(context);
                }
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.View
    protected final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i2), (int) (getResources().getDisplayMetrics().heightPixels * 0.5d)), Integer.MIN_VALUE));
    }
}
