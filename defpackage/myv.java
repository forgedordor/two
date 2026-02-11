package defpackage;

import android.media.AudioTrack;
import android.media.AudioTrack$StreamEventCallback;

/* compiled from: PG */
/* loaded from: classes.dex */
final class myv extends AudioTrack$StreamEventCallback {
    final /* synthetic */ myw a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public myv(myw mywVar) {
        this.a = mywVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void onDataRequest(AudioTrack audioTrack, int i) {
        audioTrack.equals(this.a.c.p);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void onPresentationEnded(AudioTrack audioTrack) {
        myx myxVar = this.a.c;
        if (audioTrack.equals(myxVar.p)) {
            myxVar.I = true;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void onTearDown(AudioTrack audioTrack) {
        audioTrack.equals(this.a.c.p);
    }
}
