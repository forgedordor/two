package defpackage;

import org.chromium.net.impl.CronetUrlRequest;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fgdr implements Runnable {
    final /* synthetic */ CronetUrlRequest a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fgdr(CronetUrlRequest cronetUrlRequest) {
        this.a = cronetUrlRequest;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        try {
            CronetUrlRequest cronetUrlRequest = this.a;
            cronetUrlRequest.e.onCanceled(cronetUrlRequest, cronetUrlRequest.g);
        } catch (Exception e) {
            this.a.d("onCanceled", e);
        }
        this.a.c();
    }
}
