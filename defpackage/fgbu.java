package defpackage;

import android.net.http.UrlRequest$StatusListener;
import org.chromium.net.UrlRequest;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fgbu implements UrlRequest$StatusListener {
    private final UrlRequest.StatusListener a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fgbu(UrlRequest.StatusListener statusListener) {
        this.a = statusListener;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void onStatus(int i) {
        this.a.onStatus(i);
    }
}
