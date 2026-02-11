package defpackage;

import android.support.v7.widget.Toolbar;
import android.view.MenuItem;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class zc implements oa {
    final /* synthetic */ Toolbar a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public zc(Toolbar toolbar) {
        this.a = toolbar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.oa
    public final void H(oc ocVar) {
        Toolbar toolbar = this.a;
        if (!toolbar.a.j()) {
            toolbar.v.b(ocVar);
        }
        oa oaVar = toolbar.B;
        if (oaVar != null) {
            oaVar.H(ocVar);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.oa
    public final boolean L(oc ocVar, MenuItem menuItem) {
        return false;
    }
}
