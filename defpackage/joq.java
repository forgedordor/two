package defpackage;

import android.view.View;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class joq implements View.OnAttachStateChangeListener {
    final /* synthetic */ jgl a;
    final /* synthetic */ fdci b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public joq(jgl jglVar, fdci fdciVar) {
        this.a = jglVar;
        this.b = fdciVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        jgl jglVar = this.a;
        lvj lvjVarA = lxr.a(jglVar);
        if (lvjVarA == null) {
            itw.b(a.h(jglVar, "View tree for ", " has no ViewTreeLifecycleOwner"));
            throw new fcta();
        }
        this.b.a = jot.a(jglVar, lvjVarA.P());
        jglVar.removeOnAttachStateChangeListener(this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }
}
