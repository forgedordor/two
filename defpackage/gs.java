package defpackage;

import android.widget.ListView;

/* compiled from: PG */
/* loaded from: classes.dex */
final class gs implements Runnable {
    final /* synthetic */ gu a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public gs(gu guVar) {
        this.a = guVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        ListView listView = this.a.b;
        listView.focusableViewAvailable(listView);
    }
}
