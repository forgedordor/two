package defpackage;

import android.widget.ListAdapter;
import com.google.android.apps.messaging.ui.generic.spannedautocomplete.SpannedMultiAutoCompleteTextView;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class cyub implements Runnable {
    final /* synthetic */ cyuc a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cyub(cyuc cyucVar) {
        this.a = cyucVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        ListAdapter listAdapter;
        SpannedMultiAutoCompleteTextView spannedMultiAutoCompleteTextView = (SpannedMultiAutoCompleteTextView) this.a.a.get();
        if (spannedMultiAutoCompleteTextView == null || (listAdapter = spannedMultiAutoCompleteTextView.j) == null) {
            return;
        }
        spannedMultiAutoCompleteTextView.m(listAdapter.getCount());
    }
}
