package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import com.google.android.libraries.onegoogle.accountmenu.SelectedAccountDisc;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dzdv extends View {
    public final Paint a;
    public boolean b;
    private final dzdh c;
    private final Runnable d;
    private final Rect e;
    private final Path f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dzdv(Context context, dzdh dzdhVar, Runnable runnable) {
        super(context);
        this.e = new Rect();
        this.f = new Path();
        Paint paint = new Paint();
        this.a = paint;
        this.c = dzdhVar;
        this.d = runnable;
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    protected final void onDraw(Canvas canvas) {
        if (this.b) {
            canvas.drawPath(this.f, this.a);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    protected final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        Path path = this.f;
        path.rewind();
        path.addRect(0.0f, 0.0f, i3 - i, i4 - i2, Path.Direction.CW);
        SelectedAccountDisc selectedAccountDisc = (SelectedAccountDisc) this.c;
        Rect rectB = selectedAccountDisc.b();
        float fWidth = rectB.width();
        float fExactCenterX = rectB.exactCenterX();
        float fExactCenterY = rectB.exactCenterY();
        float f = fWidth * 0.6f;
        path.addCircle(fExactCenterX, fExactCenterY, f, Path.Direction.CCW);
        selectedAccountDisc.c.getGlobalVisibleRect(selectedAccountDisc.a);
        float f2 = fExactCenterY - f;
        if (r8.top > f2) {
            path.addRect(fExactCenterX - f, f2, fExactCenterX + f, r8.top, Path.Direction.CW);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0033  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int iRound = Math.round(motionEvent.getRawX());
        int iRound2 = Math.round(motionEvent.getRawY());
        if (motionEvent.getAction() != 0) {
            return true;
        }
        dzdh dzdhVar = this.c;
        Rect rect = this.e;
        ((SelectedAccountDisc) dzdhVar).c.getGlobalVisibleRect(rect);
        if (!rect.contains(iRound, iRound2)) {
            performClick();
            z = !this.b;
        }
        if (!z) {
            this.b = false;
            invalidate();
        }
        this.d.run();
        return !z;
    }
}
