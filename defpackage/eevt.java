package defpackage;

import android.graphics.Canvas;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eevt extends eevu {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eevt(eevs eevsVar) {
        super(eevsVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eesc
    protected final void K(Canvas canvas) {
        if (this.a.x.isEmpty()) {
            super.K(canvas);
            return;
        }
        canvas.save();
        canvas.clipOutRect(this.a.x);
        super.K(canvas);
        canvas.restore();
    }
}
