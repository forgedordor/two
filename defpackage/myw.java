package defpackage;

import android.media.AudioTrack$StreamEventCallback;
import android.os.Handler;
import android.os.Looper;

/* compiled from: PG */
/* loaded from: classes.dex */
final class myw {
    public final Handler a = new Handler(Looper.myLooper());
    public final AudioTrack$StreamEventCallback b = new myv(this);
    final /* synthetic */ myx c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public myw(myx myxVar) {
        this.c = myxVar;
    }
}
