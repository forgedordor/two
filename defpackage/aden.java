package defpackage;

import android.view.View;
import android.widget.TextView;
import com.google.android.apps.messaging.R;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class aden extends adeo {
    public final View a;
    public final TextView b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aden(View view) {
        super(view);
        View viewFindViewById = view.findViewById(R.id.gallery_hqms_close_button);
        viewFindViewById.getClass();
        this.a = viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.gallery_hqms_onboarding_next);
        viewFindViewById2.getClass();
        this.b = (TextView) viewFindViewById2;
    }
}
