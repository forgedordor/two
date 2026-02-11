package defpackage;

import android.content.Context;
import android.net.Uri;
import io.grpc.Status;
import j$.nio.channels.DesugarChannels;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import org.chromium.net.CronetException;
import org.chromium.net.UrlRequest;
import org.chromium.net.UrlResponseInfo;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class aghg extends UrlRequest.Callback {
    private final ByteBuffer a = ByteBuffer.allocateDirect(32768);
    private final Uri b;
    private final kog c;
    private final Context d;
    private FileOutputStream e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aghg(Uri uri, kog kogVar, Context context) {
        this.b = uri;
        this.c = kogVar;
        this.d = context;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.chromium.net.UrlRequest.Callback
    public final void onCanceled(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo) throws IOException {
        cqca.i("BugleNetwork", "Attachment onCanceled ".concat(String.valueOf(String.valueOf(this.b))));
        try {
            FileOutputStream fileOutputStream = this.e;
            if (fileOutputStream != null) {
                fileOutputStream.close();
            }
        } catch (IOException e) {
            cqca.h("BugleNetwork", e, "Error closing file output stream");
        }
        this.c.d();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.chromium.net.UrlRequest.Callback
    public final void onFailed(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo, CronetException cronetException) throws IOException {
        cqca.k("BugleNetwork", cronetException, "onFailed ".concat(String.valueOf(String.valueOf(this.b))));
        try {
            FileOutputStream fileOutputStream = this.e;
            if (fileOutputStream != null) {
                fileOutputStream.close();
            }
        } catch (IOException e) {
            cqca.h("BugleNetwork", e, "Error closing file output stream");
        }
        this.c.c(cronetException);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.chromium.net.UrlRequest.Callback
    public final void onReadCompleted(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo, ByteBuffer byteBuffer) throws IOException {
        cqca.l("BugleNetwork", "Attachment onReadCompleted ".concat(String.valueOf(String.valueOf(this.b))));
        byteBuffer.flip();
        DesugarChannels.convertMaybeLegacyFileChannelFromLibrary(this.e.getChannel()).write(byteBuffer);
        byteBuffer.clear();
        urlRequest.read(byteBuffer);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.chromium.net.UrlRequest.Callback
    public final void onRedirectReceived(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo, String str) {
        urlRequest.followRedirect();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.chromium.net.UrlRequest.Callback
    public final void onResponseStarted(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo) {
        Uri uri = this.b;
        int httpStatusCode = urlResponseInfo.getHttpStatusCode();
        cqca.i("BugleNetwork", "Attachment onResponseStarted " + String.valueOf(uri) + " " + httpStatusCode);
        if (httpStatusCode == 200) {
            this.e = new FileOutputStream(bxlf.h(uri, this.d));
            urlRequest.read(this.a);
        } else {
            this.c.c(new fgco("Failed HTTP request", Status.fromCodeValue(httpStatusCode).asException()));
            urlRequest.cancel();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.chromium.net.UrlRequest.Callback
    public final void onSucceeded(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo) throws IOException {
        cqca.i("BugleNetwork", "Attachment onSucceeded ".concat(String.valueOf(String.valueOf(this.b))));
        try {
            this.e.close();
        } catch (IOException e) {
            cqca.h("BugleNetwork", e, "Error closing file output stream");
        }
        this.c.b(this.b);
    }
}
