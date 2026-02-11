package defpackage;

import android.content.Context;
import android.util.AttributeSet;
import com.google.android.apps.messaging.shared.ui.AsyncImageView;
import com.google.android.apps.messaging.shared.ui.ContactIconView;

/* compiled from: PG */
/* loaded from: classes8.dex */
public class cpas extends AsyncImageView {
    private boolean h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cpas(Context context) {
        super(context);
        if (isInEditMode()) {
            return;
        }
        l();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cpar
    protected final void l() {
        if (this.h) {
            return;
        }
        this.h = true;
        ((cpaq) bb()).s((ContactIconView) this);
    }

    public cpas(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        if (isInEditMode()) {
            return;
        }
        l();
    }
}
