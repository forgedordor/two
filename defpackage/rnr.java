package defpackage;

import android.graphics.Bitmap;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class rnr implements rhy, rht {
    private final Bitmap a;
    private final rii b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public rnr(Bitmap bitmap, rii riiVar) {
        rvi.e(bitmap, "Bitmap must not be null");
        this.a = bitmap;
        rvi.e(riiVar, "BitmapPool must not be null");
        this.b = riiVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static rnr f(Bitmap bitmap, rii riiVar) {
        if (bitmap == null) {
            return null;
        }
        return new rnr(bitmap, riiVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.rhy
    public final int a() {
        return rvk.a(this.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.rhy
    public final Class b() {
        return Bitmap.class;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.rhy
    public final /* synthetic */ Object c() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.rht
    public final void d() {
        this.a.prepareToDraw();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.rhy
    public final void e() {
        this.b.d(this.a);
    }
}
