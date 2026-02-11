package defpackage;

import android.view.SurfaceHolder;
import com.google.android.apps.messaging.ui.ditto.CameraSourcePreview;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cynp implements SurfaceHolder.Callback {
    final /* synthetic */ CameraSourcePreview a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cynp(CameraSourcePreview cameraSourcePreview) {
        this.a = cameraSourcePreview;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        CameraSourcePreview cameraSourcePreview = this.a;
        cameraSourcePreview.e = true;
        cameraSourcePreview.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        this.a.e = false;
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
    }
}
