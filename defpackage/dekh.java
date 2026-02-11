package defpackage;

import android.content.Context;
import android.graphics.ImageFormat;
import android.hardware.Camera;
import android.util.Log;
import java.nio.ByteBuffer;
import java.util.IdentityHashMap;

/* compiled from: PG */
@Deprecated
/* loaded from: classes3.dex */
public final class dekh {
    public Context a;
    public Camera c;
    public int d;
    public dcjp e;
    public String g;
    public Thread h;
    public dekf i;
    public final Object b = new Object();
    public boolean f = false;
    public final IdentityHashMap j = new IdentityHashMap();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a() {
        synchronized (this.b) {
            b();
            dekf dekfVar = this.i;
            dekk dekkVar = dekfVar.a;
            if (dekkVar != null) {
                synchronized (dekkVar.c) {
                    if (dekkVar.d != null) {
                        dekkVar.d = null;
                    }
                }
                dekfVar.a = null;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:13:0x001f A[Catch: all -> 0x004f, TRY_LEAVE, TryCatch #2 {, blocks: (B:4:0x0003, B:7:0x000e, B:10:0x0019, B:11:0x001b, B:13:0x001f, B:14:0x0027, B:18:0x003e, B:17:0x0033, B:19:0x0048, B:20:0x004d, B:9:0x0012), top: B:29:0x0003, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0048 A[Catch: all -> 0x004f, TryCatch #2 {, blocks: (B:4:0x0003, B:7:0x000e, B:10:0x0019, B:11:0x001b, B:13:0x001f, B:14:0x0027, B:18:0x003e, B:17:0x0033, B:19:0x0048, B:20:0x004d, B:9:0x0012), top: B:29:0x0003, inners: #0, #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b() {
        Camera camera;
        synchronized (this.b) {
            this.i.a(false);
            Thread thread = this.h;
            if (thread != null) {
                try {
                    thread.join();
                } catch (InterruptedException unused) {
                    Log.d("CameraSource", "Frame processing thread interrupted on release.");
                }
                this.h = null;
                camera = this.c;
                if (camera == null) {
                    camera.stopPreview();
                    this.c.setPreviewCallbackWithBuffer(null);
                    try {
                        this.c.setPreviewTexture(null);
                        this.c.setPreviewDisplay(null);
                    } catch (Exception e) {
                        Log.e("CameraSource", a.J(e, "Failed to clear camera preview: "));
                    }
                    Camera camera2 = this.c;
                    dclh.m(camera2);
                    camera2.release();
                    this.c = null;
                    this.j.clear();
                } else {
                    this.j.clear();
                }
            } else {
                camera = this.c;
                if (camera == null) {
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final byte[] c(dcjp dcjpVar) {
        byte[] bArr = new byte[((int) Math.ceil(((dcjpVar.b * dcjpVar.a) * ImageFormat.getBitsPerPixel(17)) / 8.0d)) + 1];
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        if (!byteBufferWrap.hasArray() || byteBufferWrap.array() != bArr) {
            throw new IllegalStateException("Failed to create valid buffer for camera source.");
        }
        this.j.put(bArr, byteBufferWrap);
        return bArr;
    }
}
