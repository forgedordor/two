package com.google.android.apps.messaging.ui.search.homeview;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ScrollView;
import com.google.android.apps.messaging.R;
import defpackage.cpdw;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class ZeroStateSearchHomeView extends ScrollView {
    public ZeroStateContentGroupsView a;
    public cpdw b;
    public ZeroStateContentGridLayout c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ZeroStateSearchHomeView(Context context) {
        super(context);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    protected final void onFinishInflate() {
        super.onFinishInflate();
        this.a = (ZeroStateContentGroupsView) findViewById(R.id.zero_state_content_groups);
        this.b = new cpdw(this, R.id.zero_state_content_grid_layout, R.id.zero_state_content_grid_layout);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public ZeroStateSearchHomeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public ZeroStateSearchHomeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
