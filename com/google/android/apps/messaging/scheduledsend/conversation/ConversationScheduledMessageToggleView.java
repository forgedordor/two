package com.google.android.apps.messaging.scheduledsend.conversation;

import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.apps.messaging.R;
import defpackage.aiet;
import defpackage.cpdu;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class ConversationScheduledMessageToggleView extends aiet {
    public TextView a;
    public ImageView b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ConversationScheduledMessageToggleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.a = (TextView) findViewById(R.id.toggle_text_view);
        ImageView imageView = (ImageView) findViewById(R.id.schedule_send_icon);
        this.b = imageView;
        imageView.getDrawable().setAutoMirrored(true);
        TextView textView = this.a;
        int i = cpdu.a;
        textView.setTypeface(Typeface.create("sans-serif-medium", 0));
    }
}
