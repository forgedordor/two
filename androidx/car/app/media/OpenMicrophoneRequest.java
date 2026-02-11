package androidx.car.app.media;

import defpackage.cmb;
import defpackage.cmw;

/* compiled from: PG */
@cmb
/* loaded from: classes.dex */
public final class OpenMicrophoneRequest {
    private final CarAudioCallbackDelegate mCarAudioCallbackDelegate;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private OpenMicrophoneRequest() {
        this.mCarAudioCallbackDelegate = null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public CarAudioCallbackDelegate getCarAudioCallbackDelegate() {
        CarAudioCallbackDelegate carAudioCallbackDelegate = this.mCarAudioCallbackDelegate;
        carAudioCallbackDelegate.getClass();
        return carAudioCallbackDelegate;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    OpenMicrophoneRequest(cmw cmwVar) {
        CarAudioCallbackDelegate carAudioCallbackDelegate = cmwVar.a;
        this.mCarAudioCallbackDelegate = null;
    }
}
