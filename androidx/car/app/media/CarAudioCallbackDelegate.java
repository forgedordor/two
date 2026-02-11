package androidx.car.app.media;

import android.os.RemoteException;
import androidx.car.app.media.ICarAudioCallback;
import defpackage.cmb;
import defpackage.cmt;

/* compiled from: PG */
@cmb
/* loaded from: classes.dex */
public class CarAudioCallbackDelegate {
    private final ICarAudioCallback mCallback;

    /* compiled from: PG */
    @cmb
    private static class CarAudioCallbackStub extends ICarAudioCallback.Stub {
        private final cmt mCarAudioCallback;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        CarAudioCallbackStub() {
            this.mCarAudioCallback = null;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // androidx.car.app.media.ICarAudioCallback
        public void onStopRecording() {
            cmt cmtVar = this.mCarAudioCallback;
            cmtVar.getClass();
            cmtVar.a();
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public CarAudioCallbackStub(cmt cmtVar) {
            this.mCarAudioCallback = cmtVar;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private CarAudioCallbackDelegate() {
        this.mCallback = null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static CarAudioCallbackDelegate create(cmt cmtVar) {
        return new CarAudioCallbackDelegate(cmtVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void onStopRecording() {
        try {
            ICarAudioCallback iCarAudioCallback = this.mCallback;
            iCarAudioCallback.getClass();
            iCarAudioCallback.onStopRecording();
        } catch (RemoteException e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    private CarAudioCallbackDelegate(cmt cmtVar) {
        this.mCallback = new CarAudioCallbackStub(cmtVar);
    }
}
