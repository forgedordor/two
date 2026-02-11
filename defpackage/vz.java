package defpackage;

import android.view.View;

/* compiled from: PG */
/* loaded from: classes.dex */
final class vz implements zo {
    final /* synthetic */ wb a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public vz(wb wbVar) {
        this.a = wbVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.zo
    public final int a(View view) {
        return wb.bo(view) + ((wc) view.getLayoutParams()).bottomMargin;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.zo
    public final int b(View view) {
        return wb.bt(view) - ((wc) view.getLayoutParams()).topMargin;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.zo
    public final int c() {
        wb wbVar = this.a;
        return wbVar.I - wbVar.ay();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.zo
    public final int d() {
        return this.a.aB();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.zo
    public final View e(int i) {
        return this.a.aE(i);
    }
}
