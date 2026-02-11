package defpackage;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class avs extends avr {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public avs(Context context) {
        super(context);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.avu, defpackage.avo
    public final Set b() throws aub {
        try {
            return this.a.getConcurrentCameraIds();
        } catch (CameraAccessException e) {
            throw new aub(e);
        }
    }
}
