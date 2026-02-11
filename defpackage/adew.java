package defpackage;

import android.view.View;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class adew implements View.OnClickListener {
    final /* synthetic */ adel a;
    final /* synthetic */ adfc b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public adew(adel adelVar, adfc adfcVar) {
        this.a = adelVar;
        this.b = adfcVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ((adek) this.a).e();
        adfc adfcVar = this.b;
        auvw.k(lvk.a(adfcVar.c), null, null, new adev(adfcVar, null), 3);
    }
}
