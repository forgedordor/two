package defpackage;

import android.graphics.Rect;
import android.view.View;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class vb extends vc {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public vb(wb wbVar) {
        super(wbVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.vc
    public final int a(View view) {
        return wb.bo(view) + ((wc) view.getLayoutParams()).bottomMargin;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.vc
    public final int b(View view) {
        wc wcVar = (wc) view.getLayoutParams();
        return wb.bq(view) + wcVar.topMargin + wcVar.bottomMargin;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.vc
    public final int c(View view) {
        wc wcVar = (wc) view.getLayoutParams();
        return wb.br(view) + wcVar.leftMargin + wcVar.rightMargin;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.vc
    public final int d(View view) {
        return wb.bt(view) - ((wc) view.getLayoutParams()).topMargin;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.vc
    public final int e() {
        return this.a.I;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.vc
    public final int f() {
        wb wbVar = this.a;
        return wbVar.I - wbVar.ay();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.vc
    public final int g() {
        return this.a.ay();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.vc
    public final int h() {
        return this.a.G;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.vc
    public final int i() {
        return this.a.F;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.vc
    public final int j() {
        return this.a.aB();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.vc
    public final int k() {
        wb wbVar = this.a;
        return (wbVar.I - wbVar.aB()) - wbVar.ay();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.vc
    public final int l(View view) {
        Rect rect = this.c;
        this.a.bv(view, rect);
        return rect.bottom;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.vc
    public final int m(View view) {
        Rect rect = this.c;
        this.a.bv(view, rect);
        return rect.top;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.vc
    public final void n(int i) {
        this.a.aR(i);
    }
}
