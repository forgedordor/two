package defpackage;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.view.Surface;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* compiled from: PG */
/* loaded from: classes.dex */
final class apk {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static CaptureRequest a(bjl bjlVar, CameraDevice cameraDevice, Map map, boolean z, axs axsVar) throws CameraAccessException {
        CaptureRequest.Builder builderCreateCaptureRequest;
        if (cameraDevice == null) {
            return null;
        }
        List listE = bjlVar.e();
        ArrayList arrayList = new ArrayList();
        Iterator it = listE.iterator();
        while (it.hasNext()) {
            Surface surface = (Surface) map.get((bjz) it.next());
            if (surface == null) {
                throw new IllegalArgumentException("DeferrableSurface not in configuredSurfaceMap");
            }
            arrayList.add(surface);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        bib bibVar = bjlVar.k;
        int i = bjlVar.f;
        int i2 = 5;
        if (i != 5) {
            bbs.a("Camera2CaptureRequestBuilder", "createCaptureRequest");
            if (i != 5) {
                builderCreateCaptureRequest = cameraDevice.createCaptureRequest(true != z ? 2 : 1);
            } else {
                builderCreateCaptureRequest = cameraDevice.createCaptureRequest(i);
            }
            i2 = i;
        } else if (bibVar == null || !(bibVar.b() instanceof TotalCaptureResult)) {
            i = 5;
            bbs.a("Camera2CaptureRequestBuilder", "createCaptureRequest");
            if (i != 5) {
            }
            i2 = i;
        } else {
            bbs.a("Camera2CaptureRequestBuilder", "createReprocessCaptureRequest");
            builderCreateCaptureRequest = cameraDevice.createReprocessCaptureRequest((TotalCaptureResult) bibVar.b());
        }
        e(builderCreateCaptureRequest, i2, axsVar);
        c(bjlVar, builderCreateCaptureRequest);
        Integer numB = b(bjlVar);
        if (numB != null) {
            builderCreateCaptureRequest.set(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, numB);
        }
        bjq bjqVar = bjlVar.e;
        bjo bjoVar = bjl.a;
        if (bjqVar.t(bjoVar)) {
            builderCreateCaptureRequest.set(CaptureRequest.JPEG_ORIENTATION, (Integer) bjqVar.m(bjoVar));
        }
        bjo bjoVar2 = bjl.b;
        if (bjqVar.t(bjoVar2)) {
            builderCreateCaptureRequest.set(CaptureRequest.JPEG_QUALITY, Byte.valueOf(((Integer) bjqVar.m(bjoVar2)).byteValue()));
        }
        d(builderCreateCaptureRequest, bjqVar);
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            builderCreateCaptureRequest.addTarget((Surface) it2.next());
        }
        builderCreateCaptureRequest.setTag(bjlVar.j);
        return builderCreateCaptureRequest.build();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static Integer b(bjl bjlVar) {
        if (bjlVar.b() == 1 || bjlVar.c() == 1) {
            return 0;
        }
        if (bjlVar.b() == 2) {
            return 2;
        }
        return bjlVar.c() == 2 ? 1 : null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void c(bjl bjlVar, CaptureRequest.Builder builder) {
        if (bjlVar.d().equals(bms.h)) {
            return;
        }
        builder.set(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, bjlVar.d());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void d(CaptureRequest.Builder builder, bjq bjqVar) {
        ayh ayhVarB = ayg.a(bjqVar).b();
        for (bjo bjoVar : blz.f(ayhVarB)) {
            Object objB = bjoVar.b();
            try {
                builder.set((CaptureRequest.Key) objB, blz.b(ayhVarB, bjoVar));
            } catch (IllegalArgumentException unused) {
                Objects.toString(objB);
                bbs.c("Camera2CaptureRequestBuilder", "CaptureRequest.Key is not supported: ".concat(String.valueOf(objB)));
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void e(CaptureRequest.Builder builder, int i, axs axsVar) {
        Map mapUnmodifiableMap;
        if (i == 3) {
            if (axsVar.a) {
                HashMap map = new HashMap();
                map.put(CaptureRequest.CONTROL_CAPTURE_INTENT, 1);
                mapUnmodifiableMap = DesugarCollections.unmodifiableMap(map);
            } else {
                mapUnmodifiableMap = Collections.EMPTY_MAP;
            }
        } else if (i == 4 && axsVar.b) {
            HashMap map2 = new HashMap();
            map2.put(CaptureRequest.CONTROL_CAPTURE_INTENT, 2);
            mapUnmodifiableMap = DesugarCollections.unmodifiableMap(map2);
        }
        for (Map.Entry entry : mapUnmodifiableMap.entrySet()) {
            builder.set((CaptureRequest.Key) entry.getKey(), entry.getValue());
        }
    }
}
