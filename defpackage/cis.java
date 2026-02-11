package defpackage;

import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class cis extends bby {
    static final PointF b = new PointF(2.0f, 2.0f);
    public final cig c;
    public Rect d = null;
    public Matrix e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cis(cig cigVar) {
        this.c = cigVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bby
    protected final PointF a(float f, float f2) {
        float[] fArr = {f, f2};
        synchronized (this) {
            Matrix matrix = this.e;
            if (matrix == null) {
                return b;
            }
            matrix.mapPoints(fArr);
            return new PointF(fArr[0], fArr[1]);
        }
    }
}
