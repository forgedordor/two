package com.google.android.apps.messaging.ui.ditto;

import android.content.Context;
import android.hardware.Camera;
import android.util.AttributeSet;
import android.util.Log;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.car.app.model.Alert;
import defpackage.a;
import defpackage.cczi;
import defpackage.cdag;
import defpackage.cynp;
import defpackage.dcjp;
import defpackage.dclh;
import defpackage.deke;
import defpackage.dekg;
import defpackage.dekh;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class CameraSourcePreview extends ViewGroup {
    public static final cczi a = cdag.e(cdag.b, "start_camera_max_retry", 3);
    private static final String g = "CameraSourcePreview";
    public dekh b;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    private final SurfaceView h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public CameraSourcePreview(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f = false;
        this.c = false;
        this.e = false;
        SurfaceView surfaceView = new SurfaceView(context);
        this.h = surfaceView;
        surfaceView.getHolder().addCallback(new cynp(this));
        addView(surfaceView);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean b() {
        return ((360 - (((WindowManager) getContext().getSystemService("window")).getDefaultDisplay().getRotation() * 90)) % 360) % 180 == 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't wrap try/catch for region: R(13:162|14|155|2c|110|111|164|112|(0)(0)|(0)|118|(0)(0)|122) */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x02ca, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x02cc, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x02ce, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x02eb, code lost:
    
        android.util.Log.e(com.google.android.apps.messaging.ui.ditto.CameraSourcePreview.g, "Could not start the camera source.", r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x02f7, code lost:
    
        android.util.Log.e(com.google.android.apps.messaging.ui.ditto.CameraSourcePreview.g, "Could not start camera source.", r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x02fe, code lost:
    
        r3 = r18 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x0304, code lost:
    
        android.util.Log.e(com.google.android.apps.messaging.ui.ditto.CameraSourcePreview.g, "Do not have permission to start the camera", r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0032, code lost:
    
        r18 = r3;
        r2 = false;
     */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0227 A[Catch: all -> 0x02d0, TryCatch #0 {all -> 0x02d0, blocks: (B:39:0x0099, B:41:0x00aa, B:47:0x00c4, B:49:0x00d1, B:50:0x00dc, B:52:0x00e2, B:53:0x00f1, B:54:0x00fa, B:56:0x0100, B:63:0x0123, B:64:0x0139, B:66:0x013f, B:73:0x0160, B:75:0x0169, B:76:0x0170, B:84:0x01a6, B:89:0x01bd, B:91:0x01ca, B:93:0x01dc, B:95:0x01ea, B:97:0x01f6, B:98:0x01ff, B:99:0x0213, B:101:0x0217, B:103:0x021b, B:105:0x0227, B:106:0x0231, B:107:0x0238, B:109:0x0286, B:110:0x0289, B:92:0x01d4), top: B:153:0x0099 }] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0231 A[Catch: all -> 0x02d0, TryCatch #0 {all -> 0x02d0, blocks: (B:39:0x0099, B:41:0x00aa, B:47:0x00c4, B:49:0x00d1, B:50:0x00dc, B:52:0x00e2, B:53:0x00f1, B:54:0x00fa, B:56:0x0100, B:63:0x0123, B:64:0x0139, B:66:0x013f, B:73:0x0160, B:75:0x0169, B:76:0x0170, B:84:0x01a6, B:89:0x01bd, B:91:0x01ca, B:93:0x01dc, B:95:0x01ea, B:97:0x01f6, B:98:0x01ff, B:99:0x0213, B:101:0x0217, B:103:0x021b, B:105:0x0227, B:106:0x0231, B:107:0x0238, B:109:0x0286, B:110:0x0289, B:92:0x01d4), top: B:153:0x0099 }] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0286 A[Catch: all -> 0x02d0, TryCatch #0 {all -> 0x02d0, blocks: (B:39:0x0099, B:41:0x00aa, B:47:0x00c4, B:49:0x00d1, B:50:0x00dc, B:52:0x00e2, B:53:0x00f1, B:54:0x00fa, B:56:0x0100, B:63:0x0123, B:64:0x0139, B:66:0x013f, B:73:0x0160, B:75:0x0169, B:76:0x0170, B:84:0x01a6, B:89:0x01bd, B:91:0x01ca, B:93:0x01dc, B:95:0x01ea, B:97:0x01f6, B:98:0x01ff, B:99:0x0213, B:101:0x0217, B:103:0x021b, B:105:0x0227, B:106:0x0231, B:107:0x0238, B:109:0x0286, B:110:0x0289, B:92:0x01d4), top: B:153:0x0099 }] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02b9 A[Catch: RuntimeException -> 0x02ca, IOException -> 0x02cc, SecurityException -> 0x02ce, TryCatch #8 {IOException -> 0x02cc, SecurityException -> 0x02ce, RuntimeException -> 0x02ca, blocks: (B:112:0x028c, B:118:0x02a6, B:120:0x02b9, B:122:0x02be, B:121:0x02bc, B:138:0x02e4), top: B:164:0x028c }] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02bc A[Catch: RuntimeException -> 0x02ca, IOException -> 0x02cc, SecurityException -> 0x02ce, TryCatch #8 {IOException -> 0x02cc, SecurityException -> 0x02ce, RuntimeException -> 0x02ca, blocks: (B:112:0x028c, B:118:0x02a6, B:120:0x02b9, B:122:0x02be, B:121:0x02bc, B:138:0x02e4), top: B:164:0x028c }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01ca A[Catch: all -> 0x02d0, TryCatch #0 {all -> 0x02d0, blocks: (B:39:0x0099, B:41:0x00aa, B:47:0x00c4, B:49:0x00d1, B:50:0x00dc, B:52:0x00e2, B:53:0x00f1, B:54:0x00fa, B:56:0x0100, B:63:0x0123, B:64:0x0139, B:66:0x013f, B:73:0x0160, B:75:0x0169, B:76:0x0170, B:84:0x01a6, B:89:0x01bd, B:91:0x01ca, B:93:0x01dc, B:95:0x01ea, B:97:0x01f6, B:98:0x01ff, B:99:0x0213, B:101:0x0217, B:103:0x021b, B:105:0x0227, B:106:0x0231, B:107:0x0238, B:109:0x0286, B:110:0x0289, B:92:0x01d4), top: B:153:0x0099 }] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01d4 A[Catch: all -> 0x02d0, TryCatch #0 {all -> 0x02d0, blocks: (B:39:0x0099, B:41:0x00aa, B:47:0x00c4, B:49:0x00d1, B:50:0x00dc, B:52:0x00e2, B:53:0x00f1, B:54:0x00fa, B:56:0x0100, B:63:0x0123, B:64:0x0139, B:66:0x013f, B:73:0x0160, B:75:0x0169, B:76:0x0170, B:84:0x01a6, B:89:0x01bd, B:91:0x01ca, B:93:0x01dc, B:95:0x01ea, B:97:0x01f6, B:98:0x01ff, B:99:0x0213, B:101:0x0217, B:103:0x021b, B:105:0x0227, B:106:0x0231, B:107:0x0238, B:109:0x0286, B:110:0x0289, B:92:0x01d4), top: B:153:0x0099 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01ea A[Catch: all -> 0x02d0, TryCatch #0 {all -> 0x02d0, blocks: (B:39:0x0099, B:41:0x00aa, B:47:0x00c4, B:49:0x00d1, B:50:0x00dc, B:52:0x00e2, B:53:0x00f1, B:54:0x00fa, B:56:0x0100, B:63:0x0123, B:64:0x0139, B:66:0x013f, B:73:0x0160, B:75:0x0169, B:76:0x0170, B:84:0x01a6, B:89:0x01bd, B:91:0x01ca, B:93:0x01dc, B:95:0x01ea, B:97:0x01f6, B:98:0x01ff, B:99:0x0213, B:101:0x0217, B:103:0x021b, B:105:0x0227, B:106:0x0231, B:107:0x0238, B:109:0x0286, B:110:0x0289, B:92:0x01d4), top: B:153:0x0099 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        int i;
        SurfaceHolder holder;
        int i2;
        Camera.CameraInfo cameraInfo;
        int i3;
        int i4;
        Thread thread;
        boolean z;
        boolean zB;
        float f;
        float f2;
        float f3;
        if (this.b != null && this.c && this.e) {
            int iIntValue = 0;
            while (iIntValue < ((Integer) a.e()).intValue()) {
                dekh dekhVar = this.b;
                if (dekhVar != null) {
                    try {
                        holder = this.h.getHolder();
                        try {
                        } catch (Throwable th) {
                            th = th;
                        }
                    } catch (IOException e) {
                        e = e;
                        i = iIntValue;
                    } catch (SecurityException e2) {
                        e = e2;
                    } catch (RuntimeException e3) {
                        e = e3;
                        i = iIntValue;
                    }
                    synchronized (dekhVar.b) {
                        try {
                            if (dekhVar.c == null) {
                                Camera.CameraInfo cameraInfo2 = new Camera.CameraInfo();
                                int i5 = 0;
                                while (true) {
                                    if (i5 >= Camera.getNumberOfCameras()) {
                                        i5 = -1;
                                        break;
                                    }
                                    Camera.getCameraInfo(i5, cameraInfo2);
                                    if (cameraInfo2.facing == 0) {
                                        break;
                                    } else {
                                        i5++;
                                    }
                                }
                                if (i5 == -1) {
                                    throw new IOException("Could not find requested camera.");
                                }
                                Camera cameraOpen = Camera.open(i5);
                                Camera.Parameters parameters = cameraOpen.getParameters();
                                List<Camera.Size> supportedPreviewSizes = parameters.getSupportedPreviewSizes();
                                List<Camera.Size> supportedPictureSizes = parameters.getSupportedPictureSizes();
                                ArrayList<dekg> arrayList = new ArrayList();
                                for (Camera.Size size : supportedPreviewSizes) {
                                    try {
                                        float f4 = size.width / size.height;
                                        Iterator<Camera.Size> it = supportedPictureSizes.iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                z = false;
                                                try {
                                                    Camera.Size next = it.next();
                                                    i = iIntValue;
                                                    try {
                                                        if (Math.abs(f4 - (next.width / next.height)) < 0.01f) {
                                                            arrayList.add(new dekg(size, next));
                                                            iIntValue = i;
                                                            break;
                                                        }
                                                        iIntValue = i;
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                        throw th;
                                                    }
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    i = iIntValue;
                                                }
                                            }
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                        i = iIntValue;
                                        z = false;
                                    }
                                }
                                i = iIntValue;
                                if (arrayList.isEmpty()) {
                                    Log.w("CameraSource", "No preview sizes have a corresponding same-aspect-ratio picture size");
                                    Iterator<Camera.Size> it2 = supportedPreviewSizes.iterator();
                                    while (it2.hasNext()) {
                                        arrayList.add(new dekg(it2.next(), null));
                                    }
                                }
                                int i6 = Alert.DURATION_SHOW_INDEFINITELY;
                                dekg dekgVar = null;
                                int i7 = Integer.MAX_VALUE;
                                for (dekg dekgVar2 : arrayList) {
                                    dcjp dcjpVar = dekgVar2.a;
                                    int iAbs = Math.abs(dcjpVar.a - 1024) + Math.abs(dcjpVar.b - 768);
                                    int i8 = iAbs < i7 ? iAbs : i7;
                                    if (iAbs < i7) {
                                        dekgVar = dekgVar2;
                                    }
                                    i7 = i8;
                                }
                                dclh.m(dekgVar);
                                dcjp dcjpVar2 = dekgVar.b;
                                dekhVar.e = dekgVar.a;
                                int[] iArr = null;
                                for (int[] iArr2 : cameraOpen.getParameters().getSupportedPreviewFpsRange()) {
                                    int iAbs2 = Math.abs(30000 - iArr2[0]) + Math.abs(30000 - iArr2[1]);
                                    int i9 = iAbs2 < i6 ? iAbs2 : i6;
                                    if (iAbs2 < i6) {
                                        iArr = iArr2;
                                    }
                                    i6 = i9;
                                }
                                dclh.m(iArr);
                                Camera.Parameters parameters2 = cameraOpen.getParameters();
                                if (dcjpVar2 != null) {
                                    parameters2.setPictureSize(dcjpVar2.a, dcjpVar2.b);
                                }
                                dcjp dcjpVar3 = dekhVar.e;
                                parameters2.setPreviewSize(dcjpVar3.a, dcjpVar3.b);
                                parameters2.setPreviewFpsRange(iArr[0], iArr[1]);
                                parameters2.setPreviewFormat(17);
                                WindowManager windowManager = (WindowManager) dekhVar.a.getSystemService("window");
                                dclh.m(windowManager);
                                int rotation = windowManager.getDefaultDisplay().getRotation();
                                if (rotation == 0) {
                                    i2 = 0;
                                    cameraInfo = new Camera.CameraInfo();
                                    Camera.getCameraInfo(i5, cameraInfo);
                                    if (cameraInfo.facing != 1) {
                                        i3 = (cameraInfo.orientation + i2) % 360;
                                        i4 = (360 - i3) % 360;
                                    } else {
                                        i3 = ((cameraInfo.orientation - i2) + 360) % 360;
                                        i4 = i3;
                                    }
                                    dekhVar.d = i3 / 90;
                                    cameraOpen.setDisplayOrientation(i4);
                                    parameters2.setRotation(i3);
                                    if (dekhVar.g != null) {
                                        if (parameters2.getSupportedFocusModes().contains(dekhVar.g)) {
                                            String str = dekhVar.g;
                                            dclh.m(str);
                                            parameters2.setFocusMode(str);
                                        } else {
                                            Log.w("CameraSource", String.format("FocusMode %s is not supported on this device.", dekhVar.g));
                                            dekhVar.g = null;
                                        }
                                    }
                                    if (dekhVar.g == null && dekhVar.f) {
                                        if (parameters2.getSupportedFocusModes().contains("continuous-video")) {
                                            Log.i("CameraSource", "Camera auto focus is not supported on this device.");
                                        } else {
                                            parameters2.setFocusMode("continuous-video");
                                            dekhVar.g = "continuous-video";
                                        }
                                    }
                                    cameraOpen.setParameters(parameters2);
                                    cameraOpen.setPreviewCallbackWithBuffer(new deke(dekhVar));
                                    cameraOpen.addCallbackBuffer(dekhVar.c(dekhVar.e));
                                    cameraOpen.addCallbackBuffer(dekhVar.c(dekhVar.e));
                                    cameraOpen.addCallbackBuffer(dekhVar.c(dekhVar.e));
                                    cameraOpen.addCallbackBuffer(dekhVar.c(dekhVar.e));
                                    dekhVar.c = cameraOpen;
                                    dekhVar.c.setPreviewDisplay(holder);
                                    dekhVar.c.startPreview();
                                    dekhVar.h = new Thread(dekhVar.i);
                                    dekhVar.i.a(true);
                                    thread = dekhVar.h;
                                    if (thread != null) {
                                        thread.start();
                                    }
                                } else {
                                    if (rotation == 1) {
                                        i2 = 90;
                                    } else if (rotation == 2) {
                                        i2 = 180;
                                    } else if (rotation != 3) {
                                        Log.e("CameraSource", a.g(rotation, "Bad rotation value: "));
                                        i2 = 0;
                                    } else {
                                        i2 = 270;
                                    }
                                    cameraInfo = new Camera.CameraInfo();
                                    Camera.getCameraInfo(i5, cameraInfo);
                                    if (cameraInfo.facing != 1) {
                                    }
                                    dekhVar.d = i3 / 90;
                                    cameraOpen.setDisplayOrientation(i4);
                                    parameters2.setRotation(i3);
                                    if (dekhVar.g != null) {
                                    }
                                    if (dekhVar.g == null) {
                                        if (parameters2.getSupportedFocusModes().contains("continuous-video")) {
                                        }
                                    }
                                    cameraOpen.setParameters(parameters2);
                                    cameraOpen.setPreviewCallbackWithBuffer(new deke(dekhVar));
                                    cameraOpen.addCallbackBuffer(dekhVar.c(dekhVar.e));
                                    cameraOpen.addCallbackBuffer(dekhVar.c(dekhVar.e));
                                    cameraOpen.addCallbackBuffer(dekhVar.c(dekhVar.e));
                                    cameraOpen.addCallbackBuffer(dekhVar.c(dekhVar.e));
                                    dekhVar.c = cameraOpen;
                                    dekhVar.c.setPreviewDisplay(holder);
                                    dekhVar.c.startPreview();
                                    dekhVar.h = new Thread(dekhVar.i);
                                    dekhVar.i.a(true);
                                    thread = dekhVar.h;
                                    if (thread != null) {
                                    }
                                }
                            }
                            this.c = z;
                            this.d = true;
                            dcjp dcjpVar4 = this.b.e;
                            int i10 = dcjpVar4.a;
                            int i11 = dcjpVar4.b;
                            zB = b();
                            int i12 = true == zB ? i11 : i10;
                            if (true == zB) {
                                i10 = i11;
                            }
                            int width = getWidth();
                            int height = getHeight();
                            f = i12 / i10;
                            f2 = height;
                            f3 = width;
                            if (f2 / f3 < f) {
                                width = (int) (f2 / f);
                            } else {
                                height = (int) (f3 * f);
                            }
                            ViewGroup.LayoutParams layoutParams = getLayoutParams();
                            layoutParams.width = width;
                            layoutParams.height = height;
                            setLayoutParams(layoutParams);
                        } catch (Throwable th5) {
                            th = th5;
                            i = iIntValue;
                        }
                    }
                    boolean z2 = false;
                    this.c = z2;
                    this.d = true;
                    dcjp dcjpVar42 = this.b.e;
                    int i102 = dcjpVar42.a;
                    int i112 = dcjpVar42.b;
                    zB = b();
                    if (true == zB) {
                    }
                    if (true == zB) {
                    }
                    int width2 = getWidth();
                    int height2 = getHeight();
                    f = i12 / i102;
                    f2 = height2;
                    f3 = width2;
                    if (f2 / f3 < f) {
                    }
                    ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
                    layoutParams2.width = width2;
                    layoutParams2.height = height2;
                    setLayoutParams(layoutParams2);
                }
                iIntValue = ((Integer) a.e()).intValue();
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup, android.view.View
    protected final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        dcjp dcjpVar;
        dekh dekhVar = this.b;
        int i7 = 320;
        int i8 = 240;
        if (dekhVar != null && (dcjpVar = dekhVar.e) != null) {
            i7 = dcjpVar.a;
            i8 = dcjpVar.b;
        }
        boolean zB = b();
        int i9 = true != zB ? i8 : i7;
        if (true == zB) {
            i7 = i8;
        }
        int i10 = i3 - i;
        int i11 = i4 - i2;
        float f = i9;
        float f2 = i7;
        float f3 = i10 / f2;
        float f4 = i11 / f;
        if (f3 > f4) {
            int i12 = (int) (f * f3);
            int i13 = (i12 - i11) / 2;
            i11 = i12;
            i6 = i13;
            i5 = 0;
        } else {
            int i14 = (int) (f2 * f4);
            i5 = (i14 - i10) / 2;
            i10 = i14;
            i6 = 0;
        }
        for (int i15 = 0; i15 < getChildCount(); i15++) {
            getChildAt(i15).layout(-i5, -i6, i10 - i5, i11 - i6);
        }
        a();
    }
}
