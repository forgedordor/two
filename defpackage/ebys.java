package defpackage;

import android.view.ViewTreeObserver;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ebys implements ViewTreeObserver.OnGlobalLayoutListener {
    final /* synthetic */ ebyv a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ebys(ebyv ebyvVar) {
        this.a = ebyvVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        ebyv ebyvVar = this.a;
        ebyvVar.c();
        if (ebyvVar.l == null) {
            ebyvVar.l = new ebyr(ebyvVar);
            ebyvVar.j.y(ebyvVar.l);
        }
        ebyvVar.j.getViewTreeObserver().removeOnGlobalLayoutListener(this);
    }
}
