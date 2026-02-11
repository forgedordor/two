package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;

/* compiled from: PG */
/* loaded from: classes.dex */
final class rrs implements Runnable {
    final /* synthetic */ View a;
    final /* synthetic */ ViewTreeObserver.OnDrawListener b;
    final /* synthetic */ rrt c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public rrs(rrt rrtVar, View view, ViewTreeObserver.OnDrawListener onDrawListener) {
        this.a = view;
        this.b = onDrawListener;
        this.c = rrtVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        rox roxVarA = rox.a();
        rvk.j();
        roxVarA.c.set(true);
        rru rruVar = this.c.b;
        rruVar.b = true;
        this.a.getViewTreeObserver().removeOnDrawListener(this.b);
        rruVar.a.clear();
    }
}
