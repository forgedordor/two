package defpackage;

import android.hardware.camera2.CameraCharacteristics;

/* compiled from: PG */
/* loaded from: classes.dex */
public class aux {
    public final CameraCharacteristics a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aux(CameraCharacteristics cameraCharacteristics) {
        this.a = cameraCharacteristics;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object a(CameraCharacteristics.Key key) {
        return this.a.get(key);
    }
}
