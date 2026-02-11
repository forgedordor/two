package defpackage;

import android.view.View;
import com.google.android.apps.messaging.ui.generic.spannedautocomplete.SpannedMultiAutoCompleteTextView;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cyue implements View.OnClickListener {
    public View.OnClickListener a;
    final /* synthetic */ SpannedMultiAutoCompleteTextView b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cyue(SpannedMultiAutoCompleteTextView spannedMultiAutoCompleteTextView) {
        this.b = spannedMultiAutoCompleteTextView;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SpannedMultiAutoCompleteTextView spannedMultiAutoCompleteTextView = this.b;
        if (spannedMultiAutoCompleteTextView.h != null && spannedMultiAutoCompleteTextView.n()) {
            spannedMultiAutoCompleteTextView.l();
        }
        View.OnClickListener onClickListener = this.a;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }
}
