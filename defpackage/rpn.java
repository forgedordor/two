package defpackage;

import android.graphics.Bitmap;

/* compiled from: PG */
/* loaded from: classes.dex */
final class rpn implements rhy {
    private final Bitmap a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public rpn(Bitmap bitmap) {
        this.a = bitmap;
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

    @Override // defpackage.rhy
    public final void e() {
    }
}
