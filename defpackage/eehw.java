package defpackage;

import android.view.View;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class eehw implements View.OnClickListener {
    final /* synthetic */ eeiw a;
    final /* synthetic */ eeih b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eehw(eeih eeihVar, eeiw eeiwVar) {
        this.a = eeiwVar;
        this.b = eeihVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.b.e(this.a.F(r3.b().M() - 1));
    }
}
