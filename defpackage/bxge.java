package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.widget.ImageView;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes7.dex */
public abstract class bxge implements bxgk {
    protected final Context a;
    protected final bxgf b;
    public final cogw c;
    public final cqsu d;
    protected int e;
    public int f = 0;
    private final fcsu g;

    /* compiled from: PG */
    public interface a {
        cqsu cL();

        fcsu gn();

        cogw y();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bxge(Context context, bxgf bxgfVar) {
        this.a = context;
        this.b = bxgfVar;
        a aVar = (a) ehli.a(context, a.class);
        this.c = aVar.y();
        this.d = aVar.cL();
        this.g = aVar.gn();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bxgk
    public final int a() {
        return this.f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bxgk
    public final int b() {
        return 3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bxgk
    public final bxgi c() {
        return ((bxgj) this.g.b()).c(j());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bxgk
    public final /* synthetic */ bxgl d() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bxgk
    public final /* bridge */ /* synthetic */ bxgz e(List list) {
        cqaz.h();
        bxgh bxghVarH = h(list);
        if (bxghVarH == null) {
            throw new IllegalStateException("Error reading from resources.");
        }
        bxgf bxgfVar = this.b;
        int i = bxgfVar.i;
        boolean z = bxgfVar.h;
        if ((!z && i == 0) || !(bxghVarH instanceof bxfz)) {
            return bxghVarH;
        }
        int i2 = bxgfVar.b;
        int i3 = bxgfVar.c;
        Bitmap bitmapD = bxghVarH.d();
        Bitmap bitmapA = m().a(i2, i3, 0);
        RectF rectF = new RectF(0.0f, 0.0f, i2, i3);
        boolean z2 = false;
        RectF rectF2 = new RectF(0.0f, 0.0f, bitmapD.getWidth(), bitmapD.getHeight());
        Canvas canvas = new Canvas(bitmapA);
        if (i != 0) {
            z2 = true;
        }
        cqsu.q(bitmapD, canvas, rectF2, rectF, z2, i, z);
        return new bxfz(f(), bitmapA, bxghVarH.c(), this.c, this.d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bxgk
    public final String f() {
        return this.b.e();
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, INVOKE, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    protected bxgh h(List list) {
        bxgh bxfzVar;
        eieu eieuVarK = eiiy.k("ImageRequest.loadMediaInternal");
        try {
            bxgf bxgfVar = this.b;
            if (bxgfVar.g || !o()) {
                Bitmap bitmapL = l();
                if (bitmapL == null) {
                    throw new RuntimeException("failed decoding bitmap");
                }
                bxfzVar = new bxfz(f(), bitmapL, this.e, this.c, this.d);
            } else {
                InputStream inputStreamI = i();
                if (inputStreamI == null) {
                    bxfzVar = null;
                } else {
                    try {
                        if (bxgfVar.j) {
                            bxfzVar = new bxga(f(), dcnf.b(inputStreamI), this.c);
                        } else {
                            bxfzVar = bxgd.m(f(), inputStreamI, this.c);
                            if (bxfzVar == null) {
                                throw new IllegalStateException("Error decoding gif");
                            }
                        }
                        inputStreamI.close();
                    } finally {
                    }
                }
            }
            eieuVarK.close();
            return bxfzVar;
        } finally {
        }
    }

    protected abstract InputStream i();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int j() {
        return 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected Bitmap k() {
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00cc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected Bitmap l() throws IOException {
        int i;
        int i2;
        Rect rect;
        InputStream inputStreamI;
        Bitmap bitmapB;
        bxgf bxgfVar = this.b;
        boolean z = bxgfVar.e == -1 || bxgfVar.f == -1;
        if (n()) {
            Bitmap bitmapK = k();
            if (bitmapK != null && z) {
                bxgfVar.b(bitmapK.getWidth(), bitmapK.getHeight());
            }
            return bitmapK;
        }
        this.e = this.d.a(i());
        eksp ekspVar = bxgx.b;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inScaled = false;
        options.inDensity = 0;
        options.inTargetDensity = 0;
        options.inSampleSize = 1;
        options.inJustDecodeBounds = false;
        options.inMutable = true;
        if (z) {
            inputStreamI = i();
            if (inputStreamI == null) {
                throw new FileNotFoundException();
            }
            try {
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeStream(inputStreamI, null, options);
                if (cqmd.a(this.e)) {
                    bxgfVar.b(options.outHeight, options.outWidth);
                } else {
                    bxgfVar.b(options.outWidth, options.outHeight);
                }
            } finally {
            }
        } else {
            bxgf bxgfVar2 = this.b;
            options.outWidth = bxgfVar2.e;
            options.outHeight = bxgfVar2.f;
        }
        bxgf bxgfVar3 = this.b;
        int i3 = options.outHeight;
        int i4 = options.outWidth;
        int i5 = bxgfVar3.c;
        boolean z2 = i5 != -1;
        int i6 = bxgfVar3.b;
        boolean z3 = i6 != -1;
        if (z2 && i3 > i5) {
            int i7 = i3 / 2;
            int i8 = i4 / 2;
            i = 1;
            while (true) {
                i = !z2 ? i + i : i + i;
            }
        } else if (z3 && i4 > i6) {
            z3 = true;
            int i72 = i3 / 2;
            int i82 = i4 / 2;
            i = 1;
            while (true) {
                if ((!z2 && i72 / i <= i5) || (z3 && i82 / i <= i6)) {
                    break;
                }
            }
        } else {
            i = 1;
        }
        options.inSampleSize = i;
        ejwl.a(options.inSampleSize > 0);
        if (bxgfVar3.d == ImageView.ScaleType.CENTER_CROP && (i6 < options.outWidth || i5 < options.outHeight)) {
            if (i6 == -1) {
                i2 = -1;
            } else if (i5 == -1) {
                i2 = -1;
                rect = null;
            } else {
                double d = i6;
                i2 = -1;
                double d2 = i5;
                double d3 = (options.outHeight * d) / d2;
                if (d3 < options.outWidth) {
                    int i9 = (int) ((options.outWidth - d3) / 2.0d);
                    rect = new Rect(i9, 0, options.outWidth - i9, options.outHeight);
                } else if (d3 > options.outWidth) {
                    int i10 = (int) ((options.outHeight - ((d2 * options.outWidth) / d)) / 2.0d);
                    rect = new Rect(0, i10, options.outWidth, options.outHeight - i10);
                }
            }
            rect = null;
        }
        inputStreamI = i();
        if (inputStreamI == null) {
            throw new FileNotFoundException();
        }
        try {
            options.inJustDecodeBounds = false;
            bxgy bxgyVarM = m();
            if (bxgyVarM == null) {
                bitmapB = BitmapFactory.decodeStream(inputStreamI, null, options);
            } else {
                if (rect != null) {
                    options.outWidth = rect.width();
                    options.outHeight = rect.height();
                }
                bitmapB = bxgyVarM.b(inputStreamI, rect, options, ((options.outWidth + options.inSampleSize) + i2) / options.inSampleSize, ((options.outHeight + options.inSampleSize) + i2) / options.inSampleSize);
            }
            return bitmapB;
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected final bxgy m() {
        bxgj bxgjVar = (bxgj) this.g.b();
        int iJ = j();
        bxgi bxgiVarC = bxgjVar.c(iJ);
        if (bxgiVarC instanceof bxgx) {
            return ((bxgx) bxgiVarC).d;
        }
        throw new IllegalArgumentException(defpackage.a.g(iJ, "MediaCacheManager: cache id does not correspond to a PoolableImageCache "));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected boolean n() {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected boolean o() {
        return cqsu.k(i());
    }
}
