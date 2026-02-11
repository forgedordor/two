package defpackage;

import j$.util.Objects;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.chromium.net.CronetException;
import org.chromium.net.NetworkException;
import org.chromium.net.UrlRequest;
import org.chromium.net.UrlResponseInfo;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class eydj extends UrlRequest.Callback {
    public final eosa a;
    private final ExecutorService b;
    private final eydi c;
    private final eydg d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eydj(ExecutorService executorService) {
        eydg eydgVar = new eydg();
        this.b = executorService;
        eydi eydiVar = new eydi();
        this.c = eydiVar;
        this.a = new eosa(eydiVar);
        this.d = eydgVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.chromium.net.UrlRequest.Callback
    public final void onCanceled(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo) {
        this.c.a = new eycy(new eycx(eycw.CANCELED, ""));
        this.b.execute(this.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.chromium.net.UrlRequest.Callback
    public final void onFailed(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo, CronetException cronetException) {
        boolean z = cronetException instanceof NetworkException;
        eycw eycwVar = eycw.UNKNOWN;
        if (z) {
            switch (((NetworkException) cronetException).getErrorCode()) {
                case 1:
                    eycwVar = eycw.BAD_URL;
                    break;
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                    eycwVar = eycw.CONNECTION_ERROR;
                    break;
            }
        }
        eycx eycxVar = new eycx(eycwVar, cronetException);
        this.c.a = new eycy(eycxVar);
        this.b.execute(this.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.chromium.net.UrlRequest.Callback
    public final void onReadCompleted(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo, ByteBuffer byteBuffer) {
        eydg eydgVar = this.d;
        ejwl.l(!eydgVar.b);
        ArrayDeque arrayDeque = eydgVar.a;
        if (byteBuffer != arrayDeque.peekLast()) {
            arrayDeque.addLast(byteBuffer);
        }
        if (!byteBuffer.hasRemaining()) {
            byteBuffer = ByteBuffer.allocateDirect(8192);
        }
        urlRequest.read(byteBuffer);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.chromium.net.UrlRequest.Callback
    public final void onRedirectReceived(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo, String str) {
        urlRequest.cancel();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005d  */
    @Override // org.chromium.net.UrlRequest.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onResponseStarted(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo) throws NumberFormatException {
        long j;
        long j2;
        ejwl.l(!this.d.b);
        Map<String, List<String>> allHeaders = urlResponseInfo.getAllHeaders();
        if (allHeaders.containsKey("content-length")) {
            try {
                j2 = Long.parseLong(allHeaders.get("content-length").get(0));
            } catch (NumberFormatException unused) {
                j2 = 0;
            }
            j = j2 > 0 ? (!allHeaders.containsKey("content-encoding") || (allHeaders.get("content-encoding").size() == 1 && Objects.equals(allHeaders.get("content-encoding").get(0), "identity"))) ? j2 + 1 : j2 + j2 : 524288L;
        }
        urlRequest.read(ByteBuffer.allocateDirect((int) Math.min(j, 524288L)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.chromium.net.UrlRequest.Callback
    public final void onSucceeded(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo) {
        ByteBuffer byteBufferAllocateDirect;
        eyce eyceVar = new eyce();
        for (Map.Entry<String, String> entry : urlResponseInfo.getAllHeadersAsList()) {
            eyceVar.d(entry.getKey(), entry.getValue());
        }
        int httpStatusCode = urlResponseInfo.getHttpStatusCode();
        eydg eydgVar = this.d;
        ejwl.l(!eydgVar.b);
        eydgVar.b = true;
        ArrayDeque arrayDeque = eydgVar.a;
        Iterator it = arrayDeque.iterator();
        while (it.hasNext()) {
            ((ByteBuffer) it.next()).flip();
        }
        if (arrayDeque.isEmpty()) {
            byteBufferAllocateDirect = ByteBuffer.allocateDirect(0);
        } else if (arrayDeque.size() == 1) {
            byteBufferAllocateDirect = (ByteBuffer) arrayDeque.remove();
        } else {
            Iterator it2 = arrayDeque.iterator();
            int iRemaining = 0;
            while (it2.hasNext()) {
                iRemaining += ((ByteBuffer) it2.next()).remaining();
            }
            ByteBuffer byteBufferAllocateDirect2 = ByteBuffer.allocateDirect(iRemaining);
            while (!arrayDeque.isEmpty()) {
                byteBufferAllocateDirect2.put((ByteBuffer) arrayDeque.remove());
            }
            byteBufferAllocateDirect2.flip();
            byteBufferAllocateDirect = byteBufferAllocateDirect2;
        }
        byteBufferAllocateDirect.position(0);
        this.c.a = new eycy(new eycf(httpStatusCode, eyceVar, new eceg(byteBufferAllocateDirect)));
        this.b.execute(this.a);
    }
}
