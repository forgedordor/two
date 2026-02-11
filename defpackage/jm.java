package defpackage;

import android.view.Window;

/* compiled from: PG */
/* loaded from: classes.dex */
final class jm implements oo {
    final /* synthetic */ jz a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public jm(jz jzVar) {
        this.a = jzVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.oo
    public final void a(oc ocVar, boolean z) {
        this.a.B(ocVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.oo
    public final boolean b(oc ocVar) {
        Window.Callback callbackX = this.a.x();
        if (callbackX == null) {
            return true;
        }
        callbackX.onMenuOpened(108, ocVar);
        return true;
    }
}
