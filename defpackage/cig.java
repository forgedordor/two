package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Size;
import java.util.Objects;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class cig {
    public Size a;
    public Rect b;
    public int c;
    public Matrix d;
    public int e;
    public boolean f;
    public boolean g;
    public int h = 2;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final Size g() {
        return boy.n(this.c) ? new Size(this.b.height(), this.b.width()) : new Size(this.b.width(), this.b.height());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int a() {
        return !this.g ? this.c : -bnq.b(this.e);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Matrix b(Size size, int i) {
        if (!f()) {
            return null;
        }
        Matrix matrix = new Matrix(this.d);
        matrix.postConcat(c(size, i));
        return matrix;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:17:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0084 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final Matrix c(Size size, int i) {
        Matrix.ScaleToFit scaleToFit;
        RectF rectF;
        lcg.c(f());
        if (boy.o(size, true, g())) {
            rectF = new RectF(0.0f, 0.0f, size.getWidth(), size.getHeight());
        } else {
            RectF rectF2 = new RectF(0.0f, 0.0f, size.getWidth(), size.getHeight());
            Size sizeG = g();
            RectF rectF3 = new RectF(0.0f, 0.0f, sizeG.getWidth(), sizeG.getHeight());
            Matrix matrix = new Matrix();
            int i2 = this.h;
            int i3 = i2 - 1;
            if (i2 == 0) {
                throw null;
            }
            if (i3 == 0) {
                scaleToFit = Matrix.ScaleToFit.START;
                if (i2 != 5 || i2 == 4 || i2 == 6) {
                    matrix.setRectToRect(rectF3, rectF2, scaleToFit);
                } else {
                    matrix.setRectToRect(rectF2, rectF3, scaleToFit);
                    matrix.invert(matrix);
                }
                matrix.mapRect(rectF3);
                if (i != 1) {
                    float width = size.getWidth() / 2.0f;
                    float f = width + width;
                    rectF = new RectF(f - rectF3.right, rectF3.top, f - rectF3.left, rectF3.bottom);
                } else {
                    rectF = rectF3;
                }
            } else if (i3 == 1) {
                scaleToFit = Matrix.ScaleToFit.CENTER;
                if (i2 != 5) {
                    matrix.setRectToRect(rectF3, rectF2, scaleToFit);
                    matrix.mapRect(rectF3);
                    if (i != 1) {
                    }
                }
            } else if (i3 == 2) {
                scaleToFit = Matrix.ScaleToFit.END;
                if (i2 != 5) {
                }
            } else {
                if (i3 != 3) {
                    if (i3 != 4) {
                        if (i3 != 5) {
                            Objects.toString(cip.a(i2));
                            bbs.c("PreviewTransform", "Unexpected crop rect: ".concat(cip.a(i2)));
                            scaleToFit = Matrix.ScaleToFit.FILL;
                        }
                    }
                }
                if (i2 != 5) {
                }
            }
        }
        Matrix matrixC = boy.c(new RectF(this.b), rectF, this.c);
        if (this.f && this.g) {
            if (boy.n(this.c)) {
                matrixC.preScale(1.0f, -1.0f, this.b.centerX(), this.b.centerY());
                return matrixC;
            }
            matrixC.preScale(-1.0f, 1.0f, this.b.centerX(), this.b.centerY());
        }
        return matrixC;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Matrix d() {
        lcg.c(f());
        RectF rectF = new RectF(0.0f, 0.0f, this.a.getWidth(), this.a.getHeight());
        return boy.c(rectF, rectF, a());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final RectF e(Size size, int i) {
        lcg.c(f());
        Matrix matrixC = c(size, i);
        RectF rectF = new RectF(0.0f, 0.0f, this.a.getWidth(), this.a.getHeight());
        matrixC.mapRect(rectF);
        return rectF;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean f() {
        return (this.b == null || this.a == null || !(!this.g || this.e != -1)) ? false : true;
    }
}
