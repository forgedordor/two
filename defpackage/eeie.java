package defpackage;

import android.support.v7.widget.RecyclerView;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class eeie extends wg {
    final /* synthetic */ eeiw a;
    final /* synthetic */ eeih b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eeie(eeih eeihVar, eeiw eeiwVar) {
        this.a = eeiwVar;
        this.b = eeihVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wg
    public final void a(RecyclerView recyclerView, int i, int i2) {
        int iL = i < 0 ? this.b.b().L() : this.b.b().M();
        eeiw eeiwVar = this.a;
        eeih eeihVar = this.b;
        eeis eeisVarF = eeiwVar.F(iL);
        eeihVar.c = eeisVarF;
        eeihVar.ai.setText(eeiwVar.F(iL).f());
        eeihVar.f(eeiwVar.l(eeisVarF));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wg
    public final void b(RecyclerView recyclerView, int i) {
        if (i == 0) {
            recyclerView.announceForAccessibility(this.b.ai.getText());
        }
    }
}
