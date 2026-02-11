package defpackage;

import android.graphics.Rect;
import android.view.View;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class va extends vc {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public va(wb wbVar) {
        super(wbVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.vc
    public final int a(View view) {
        return wb.bs(view) + ((wc) view.getLayoutParams()).rightMargin;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.vc
    public final int b(View view) {
        wc wcVar = (wc) view.getLayoutParams();
        return wb.br(view) + wcVar.leftMargin + wcVar.rightMargin;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.vc
    public final int c(View view) {
        wc wcVar = (wc) view.getLayoutParams();
        return wb.bq(view) + wcVar.topMargin + wcVar.bottomMargin;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.vc
    public final int d(View view) {
        return wb.bp(view) - ((wc) view.getLayoutParams()).leftMargin;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.vc
    public final int e() {
        return this.a.H;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.vc
    public final int f() {
        wb wbVar = this.a;
        return wbVar.H - wbVar.aA();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.vc
    public final int g() {
        return this.a.aA();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.vc
    public final int h() {
        return this.a.F;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.vc
    public final int i() {
        return this.a.G;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.vc
    public final int j() {
        return this.a.az();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.vc
    public final int k() {
        wb wbVar = this.a;
        return (wbVar.H - wbVar.az()) - wbVar.aA();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.vc
    public final int l(View view) {
        Rect rect = this.c;
        this.a.bv(view, rect);
        return rect.right;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.vc
    public final int m(View view) {
        Rect rect = this.c;
        this.a.bv(view, rect);
        return rect.left;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.vc
    public final void n(int i) {
        this.a.aQ(i);
    }
}
