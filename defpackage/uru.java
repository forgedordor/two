package defpackage;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.conversation.settings.ConversationSettingsOptionItemView;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class uru extends uqz {
    int a = 0;
    private int b;
    private int c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ea
    public final View M(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws Resources.NotFoundException {
        View viewInflate = layoutInflater.inflate(R.layout.info_and_options_page_options_tab_fragment, viewGroup, false);
        this.b = z().getResources().getDimensionPixelSize(R.dimen.info_and_options_setting_item_min_height);
        this.c = z().getResources().getDimensionPixelSize(R.dimen.info_and_options_setting_item_vertical_margin);
        this.a = 0;
        e(viewInflate, false);
        return viewInflate;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r10v8, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r8v1, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(View view, boolean z) throws Resources.NotFoundException {
        url urlVar;
        boolean z2;
        int i;
        ViewGroup viewGroup;
        ConversationSettingsOptionItemView conversationSettingsOptionItemView;
        if (view == null || (urlVar = this.aj) == null || urlVar.a() == null) {
            return;
        }
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.info_and_options_general_settings);
        LinearLayout linearLayout2 = (LinearLayout) view.findViewById(R.id.info_and_options_business_settings);
        uql uqlVarA = this.aj.a();
        ekgb ekgbVarL = uqlVarA.l();
        if (z) {
            int childCount = linearLayout.getChildCount();
            int childCount2 = linearLayout2.getChildCount();
            if (childCount == 0 || childCount2 == 0) {
                z2 = false;
            } else {
                int size = ekgbVarL.size();
                int i2 = 0;
                int i3 = 0;
                for (int i4 = 0; i4 < size; i4++) {
                    if (bagd.b((bagd) ekgbVarL.get(i4))) {
                        i2++;
                    } else {
                        i3++;
                    }
                }
                if (childCount == i2 && childCount2 == i3) {
                    z2 = true;
                }
            }
        }
        if (!z2) {
            linearLayout.removeAllViews();
            linearLayout2.removeAllViews();
        }
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (i5 < ekgbVarL.size()) {
            if (bagd.b((bagd) ekgbVarL.get(i5))) {
                i = i6;
                i6 = i7;
                i7++;
                viewGroup = linearLayout;
            } else {
                i = i6 + 1;
                viewGroup = linearLayout2;
            }
            if (z2) {
                conversationSettingsOptionItemView = (ConversationSettingsOptionItemView) viewGroup.getChildAt(i6);
            } else {
                conversationSettingsOptionItemView = (ConversationSettingsOptionItemView) LayoutInflater.from(G()).inflate(R.layout.conversation_settings_option_item_view, viewGroup, false);
                this.a++;
            }
            uqlVarA.G(conversationSettingsOptionItemView, i5);
            int i8 = this.b;
            conversationSettingsOptionItemView.measure(0, 0);
            int measuredHeight = conversationSettingsOptionItemView.getMeasuredHeight();
            if (measuredHeight > i8) {
                i8 = measuredHeight;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) conversationSettingsOptionItemView.getLayoutParams();
            marginLayoutParams.height = i8;
            int i9 = this.c - ((i8 - measuredHeight) / 2);
            if (i9 > 0) {
                marginLayoutParams.topMargin = i9;
                marginLayoutParams.bottomMargin = i9;
            }
            if (!z2) {
                viewGroup.addView(conversationSettingsOptionItemView);
            }
            i5++;
            i6 = i;
        }
    }
}
