package com.google.android.apps.messaging.popup.federatedlearning;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.popup.federatedlearning.FederatedLearningPopupView;
import defpackage.achu;
import defpackage.ahai;
import defpackage.ahak;
import defpackage.aijh;
import defpackage.cpef;
import defpackage.crbf;
import defpackage.dajs;
import defpackage.eebt;
import defpackage.eifs;
import defpackage.eigp;
import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class FederatedLearningPopupView extends ahak {
    public aijh a;
    public achu b;
    public eigp c;
    public ahai d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public FederatedLearningPopupView(Context context, AttributeSet attributeSet) {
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
        TextView textView = (TextView) findViewById(R.id.federated_learning_popup_text_paragraph);
        String strA = cpef.a(getContext());
        String string = resources.getString(R.string.federated_learning_popup_paragraph, strA);
        final String str = (String) crbf.F.e();
        final String str2 = (String) crbf.E.e();
        if (TextUtils.isEmpty(str)) {
            charSequenceE = string;
            if (!TextUtils.isEmpty(str2)) {
                charSequenceE = dajs.e(getContext(), string, strA, new View.OnClickListener() { // from class: ahaf
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        FederatedLearningPopupView federatedLearningPopupView = this.a;
                        ahai ahaiVar = federatedLearningPopupView.d;
                        if (ahaiVar != null) {
                            ((aise) ((ahae) ahaiVar).d.b()).c(3, 2);
                        }
                        String str3 = str;
                        if (!TextUtils.isEmpty(str3)) {
                            federatedLearningPopupView.b.d(federatedLearningPopupView.getContext(), str3);
                        } else {
                            federatedLearningPopupView.a.t(federatedLearningPopupView.getContext(), str2);
                        }
                    }
                });
            }
        }
        textView.setText(charSequenceE);
        eebt.b(textView);
        eebt.c(textView);
        findViewById(R.id.federated_learning_popup_positive_button).setOnClickListener(new eifs(this.c, "com/google/android/apps/messaging/popup/federatedlearning/FederatedLearningPopupView", "onFinishInflate", 72, "FederatedLearningPopupView#positiveButton.onClick", new View.OnClickListener() { // from class: ahag
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX WARN: Type inference failed for: r0v1, types: [fcsu, java.lang.Object] */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ahai ahaiVar = this.a.d;
                if (ahaiVar != null) {
                    ahae ahaeVar = (ahae) ahaiVar;
                    Optional optional = ahaeVar.b;
                    if (optional.isEmpty()) {
                        return;
                    }
                    ((craw) optional.get().b()).c();
                    ((aise) ahaeVar.d.b()).e(3, 2);
                    ahaeVar.d();
                }
            }
        }));
        findViewById(R.id.federated_learning_popup_negative_button).setOnClickListener(new eifs(this.c, "com/google/android/apps/messaging/popup/federatedlearning/FederatedLearningPopupView", "onFinishInflate", 82, "FederatedLearningPopupView#negativeButton.onClick", new View.OnClickListener() { // from class: ahah
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX WARN: Type inference failed for: r1v1, types: [fcsu, java.lang.Object] */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FederatedLearningPopupView federatedLearningPopupView = this.a;
                ahai ahaiVar = federatedLearningPopupView.d;
                if (ahaiVar != null) {
                    Context context = federatedLearningPopupView.getContext();
                    ahae ahaeVar = (ahae) ahaiVar;
                    Optional optional = ahaeVar.b;
                    if (optional.isEmpty()) {
                        return;
                    }
                    ((craw) optional.get().b()).b();
                    ((aise) ahaeVar.d.b()).b(3);
                    ahaeVar.d();
                    ((aijh) ahaeVar.c.b()).g(context);
                }
            }
        }));
    }
}
