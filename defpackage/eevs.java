package defpackage;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eevs extends eesa {
    public final RectF x;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eevs(eesj eesjVar, RectF rectF) {
        super(eesjVar);
        this.x = rectF;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eesa, android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        int i = eevu.b;
        eevt eevtVar = new eevt(this);
        eevtVar.invalidateSelf();
        return eevtVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public eevs(eevs eevsVar) {
        super(eevsVar);
        this.x = eevsVar.x;
    }
}
