package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cpbv extends Drawable {
    final /* synthetic */ int a;
    final /* synthetic */ Drawable b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cpbv(int i, Drawable drawable) {
        this.a = i;
        this.b = drawable;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        canvas.save();
        canvas.drawColor(this.a);
        float fWidth = getBounds().width();
        float fHeight = getBounds().height();
        float f = fHeight * 0.2f;
        float f2 = 0.2f * fWidth;
        Drawable drawable = this.b;
        drawable.setBounds(Math.round(f2), Math.round(f), Math.round(fWidth - f2), Math.round(fHeight - f));
        drawable.draw(canvas);
        canvas.restore();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
