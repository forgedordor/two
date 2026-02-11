package defpackage;

import com.android.ex.photo.views.PhotoView;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class qxi implements Runnable {
    public final PhotoView a;
    public float b;
    public float c;
    public boolean d;
    public float e;
    public float f;
    public float g;
    public long h;
    public boolean i;
    public boolean j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public qxi(PhotoView photoView) {
        this.a = photoView;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002c  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        if (this.j) {
            return;
        }
        float fCurrentTimeMillis = this.f + (this.g * (System.currentTimeMillis() - this.h));
        PhotoView photoView = this.a;
        photoView.c(fCurrentTimeMillis, this.b, this.c);
        if (fCurrentTimeMillis != 0.0f) {
            if (this.d == (fCurrentTimeMillis > 0.0f)) {
                photoView.c(0.0f, this.b, this.c);
                this.i = false;
                this.j = true;
            }
        }
        if (this.j) {
            return;
        }
        photoView.post(this);
    }
}
