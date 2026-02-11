package defpackage;

import android.support.v7.widget.RecyclerView;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class vh implements Runnable {
    final /* synthetic */ RecyclerView a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public vh(RecyclerView recyclerView) {
        this.a = recyclerView;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        RecyclerView recyclerView = this.a;
        if (!recyclerView.t || recyclerView.isLayoutRequested()) {
            return;
        }
        if (!recyclerView.r) {
            recyclerView.requestLayout();
        } else if (recyclerView.v) {
            recyclerView.u = true;
        } else {
            recyclerView.E();
        }
    }
}
