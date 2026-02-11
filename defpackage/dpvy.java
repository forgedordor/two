package defpackage;

import android.view.View;
import android.view.ViewGroup;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dpvy implements ViewGroup.OnHierarchyChangeListener {
    final /* synthetic */ dpvz a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dpvy(dpvz dpvzVar) {
        this.a = dpvzVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public final void onChildViewAdded(View view, View view2) {
        view.getClass();
        view2.getClass();
        dpvz dpvzVar = this.a;
        Object objInvoke = dpvzVar.d.invoke(view2);
        if (objInvoke != null) {
            dpvzVar.b.invoke(objInvoke);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public final void onChildViewRemoved(View view, View view2) {
        view.getClass();
        view2.getClass();
        dpvz dpvzVar = this.a;
        if (dpvzVar.a.h) {
            dpvzVar.a();
        }
        Object objInvoke = dpvzVar.d.invoke(view2);
        if (objInvoke != null) {
            dpvzVar.c.invoke(objInvoke);
        }
    }
}
