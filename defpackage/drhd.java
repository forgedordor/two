package defpackage;

import android.view.View;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class drhd implements View.OnClickListener {
    final /* synthetic */ drhg a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public drhd(drhg drhgVar) {
        this.a = drhgVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        drhg drhgVar = this.a;
        drhgVar.b();
        drhgVar.a.dismissAllowingStateLoss();
    }
}
