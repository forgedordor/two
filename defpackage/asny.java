package defpackage;

import android.text.TextUtils;
import j$.util.Collection;
import j$.util.Map;
import j$.util.Optional;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.chromium.net.CronetException;
import org.chromium.net.UrlRequest;
import org.chromium.net.UrlResponseInfo;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class asny extends UrlRequest.Callback {
    final /* synthetic */ asnz a;
    private final kog c;
    private final ekrg b = ekrg.c("com/google/android/apps/messaging/shared/business/RbmBusinessInfoJsonRetriever$UrlRequestCallback");
    private evqs d = evqs.b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public asny(asnz asnzVar, kog kogVar) {
        this.a = asnzVar;
        this.c = kogVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.chromium.net.UrlRequest.Callback
    public final void onCanceled(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo) {
        if (urlResponseInfo == null || urlResponseInfo.getHttpStatusCode() <= 0) {
            ekrw ekrwVarJ = this.b.j();
            ekrwVarJ.X(eksq.a, "Bugle");
            ((ekrd) ((ekrd) ekrwVarJ).h("com/google/android/apps/messaging/shared/business/RbmBusinessInfoJsonRetriever$UrlRequestCallback", "onCanceled", 450, "RbmBusinessInfoJsonRetriever.java")).q("Business Info JSON HTTP retrieval cancelled without response code");
            this.c.c(new asoa("Business Info JSON HTTP retrieval was cancelled", 8));
            return;
        }
        ekrw ekrwVarH = this.b.h();
        ekrwVarH.X(eksq.a, "Bugle");
        ((ekrd) ((ekrd) ekrwVarH).h("com/google/android/apps/messaging/shared/business/RbmBusinessInfoJsonRetriever$UrlRequestCallback", "onCanceled", 442, "RbmBusinessInfoJsonRetriever.java")).r("Response was cancelled, but contains status code, response code: %d", urlResponseInfo.getHttpStatusCode());
        this.c.b(new asnx(urlResponseInfo.getHttpStatusCode()));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.chromium.net.UrlRequest.Callback
    public final void onFailed(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo, CronetException cronetException) {
        ekrw ekrwVarJ = this.b.j();
        ekrwVarJ.X(eksq.a, "Bugle");
        ((ekrd) ((ekrd) ((ekrd) ekrwVarJ).g(cronetException)).h("com/google/android/apps/messaging/shared/business/RbmBusinessInfoJsonRetriever$UrlRequestCallback", "onFailed", (char) 428, "RbmBusinessInfoJsonRetriever.java")).q("Business Info JSON HTTP retrieval failed");
        this.c.c(new asoa(cronetException.getMessage() != null ? cronetException.getMessage() : "Cronet exception has null message", 7, cronetException));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.chromium.net.UrlRequest.Callback
    public final void onReadCompleted(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo, ByteBuffer byteBuffer) {
        byteBuffer.flip();
        this.d = this.d.u(evqs.w(byteBuffer));
        byteBuffer.clear();
        urlRequest.read(byteBuffer);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.chromium.net.UrlRequest.Callback
    public final void onRedirectReceived(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo, String str) {
        ekrw ekrwVarH = this.b.h();
        ekrwVarH.X(eksq.a, "Bugle");
        ((ekrd) ((ekrd) ekrwVarH).h("com/google/android/apps/messaging/shared/business/RbmBusinessInfoJsonRetriever$UrlRequestCallback", "onRedirectReceived", 346, "RbmBusinessInfoJsonRetriever.java")).q("onRedirectReceived method called.");
        urlRequest.followRedirect();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.chromium.net.UrlRequest.Callback
    public final void onResponseStarted(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo) {
        int httpStatusCode = urlResponseInfo.getHttpStatusCode();
        if (httpStatusCode == 200 || httpStatusCode == 304) {
            ekrw ekrwVarH = this.b.h();
            ekrwVarH.X(eksq.a, "Bugle");
            ((ekrd) ((ekrd) ekrwVarH).h("com/google/android/apps/messaging/shared/business/RbmBusinessInfoJsonRetriever$UrlRequestCallback", "onResponseStarted", 358, "RbmBusinessInfoJsonRetriever.java")).r("Response started. status: %d", httpStatusCode);
            urlRequest.read(ByteBuffer.allocateDirect(8192));
            return;
        }
        ekrw ekrwVarH2 = this.b.h();
        ekrwVarH2.X(eksq.a, "Bugle");
        ((ekrd) ((ekrd) ekrwVarH2).h("com/google/android/apps/messaging/shared/business/RbmBusinessInfoJsonRetriever$UrlRequestCallback", "onResponseStarted", 363, "RbmBusinessInfoJsonRetriever.java")).r("Response started, and response code was not 200 OK or 304. response code: %d", httpStatusCode);
        this.c.b(new asnx(httpStatusCode));
        urlRequest.cancel();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x018f  */
    @Override // org.chromium.net.UrlRequest.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onSucceeded(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo) throws NumberFormatException {
        long j;
        cogw cogwVar;
        long j2;
        long j3;
        List list;
        ekrg ekrgVar = this.b;
        ekrw ekrwVarH = ekrgVar.h();
        ekrz ekrzVar = eksq.a;
        ekrwVarH.X(ekrzVar, "Bugle");
        ((ekrd) ((ekrd) ekrwVarH).h("com/google/android/apps/messaging/shared/business/RbmBusinessInfoJsonRetriever$UrlRequestCallback", "onSucceeded", 395, "RbmBusinessInfoJsonRetriever.java")).q("Business Info JSON HTTP retrieval succeeded. Aggregating response.");
        Map<String, List<String>> allHeaders = urlResponseInfo.getAllHeaders();
        int i = ekgb.d;
        List list2 = (List) Map.EL.getOrDefault(allHeaders, "Cache-Control", ekoe.a);
        cogw cogwVar2 = this.a.h;
        long epochMilli = cogwVar2.f().toEpochMilli() + asnz.d.toMillis();
        if (list2 == null) {
            ekrw ekrwVarH2 = ekrgVar.h();
            ekrwVarH2.X(ekrzVar, "Bugle");
            ((ekrd) ((ekrd) ekrwVarH2).h("com/google/android/apps/messaging/shared/business/RbmBusinessInfoJsonRetriever$UrlRequestCallback", "extractExpiryTimeMillis", 479, "RbmBusinessInfoJsonRetriever.java")).q("Cache control header is empty in response. Returning default.");
        } else if (list2.size() != 1) {
            ekrw ekrwVarH3 = ekrgVar.h();
            ekrwVarH3.X(ekrzVar, "Bugle");
            ((ekrd) ((ekrd) ekrwVarH3).h("com/google/android/apps/messaging/shared/business/RbmBusinessInfoJsonRetriever$UrlRequestCallback", "extractExpiryTimeMillis", 484, "RbmBusinessInfoJsonRetriever.java")).q("Cache control header had multiple entries in response. Returning default.");
        } else {
            String str = (String) list2.get(0);
            if (!TextUtils.isEmpty(str)) {
                String[] strArrSplit = TextUtils.split(str, ",");
                int length = strArrSplit.length;
                int i2 = 0;
                while (i2 < length) {
                    String strTrim = strArrSplit[i2].trim();
                    int i3 = i2;
                    if (strTrim.startsWith("max-age=")) {
                        try {
                            cogwVar = cogwVar2;
                            j2 = epochMilli;
                            try {
                                long epochMilli2 = cogwVar.f().toEpochMilli() + TimeUnit.SECONDS.toMillis(Long.parseLong(strTrim.substring(8)));
                                ekrw ekrwVarH4 = ekrgVar.h();
                                ekrwVarH4.X(ekrzVar, "Bugle");
                                ((ekrd) ((ekrd) ekrwVarH4).h("com/google/android/apps/messaging/shared/business/RbmBusinessInfoJsonRetriever$UrlRequestCallback", "extractExpiryTimeMillis", 505, "RbmBusinessInfoJsonRetriever.java")).s("Successfully parsed expiry time: %d", epochMilli2);
                                j3 = epochMilli2;
                                break;
                            } catch (NumberFormatException e) {
                                e = e;
                                ekrw ekrwVarJ = this.b.j();
                                ekrwVarJ.X(eksq.a, "Bugle");
                                ((ekrd) ((ekrd) ((ekrd) ekrwVarJ).g(e)).h("com/google/android/apps/messaging/shared/business/RbmBusinessInfoJsonRetriever$UrlRequestCallback", "extractExpiryTimeMillis", 508, "RbmBusinessInfoJsonRetriever.java")).t("Failed to parse the cache-control header: %s", str);
                                cogwVar2 = cogwVar;
                                epochMilli = j2;
                                i2 = i3 + 1;
                            }
                        } catch (NumberFormatException e2) {
                            e = e2;
                            cogwVar = cogwVar2;
                            j2 = epochMilli;
                        }
                    } else {
                        cogwVar = cogwVar2;
                        j2 = epochMilli;
                    }
                    cogwVar2 = cogwVar;
                    epochMilli = j2;
                    i2 = i3 + 1;
                }
                j = epochMilli;
                ekrw ekrwVarH5 = this.b.h();
                ekrwVarH5.X(eksq.a, "Bugle");
                ((ekrd) ((ekrd) ekrwVarH5).h("com/google/android/apps/messaging/shared/business/RbmBusinessInfoJsonRetriever$UrlRequestCallback", "extractExpiryTimeMillis", 514, "RbmBusinessInfoJsonRetriever.java")).q("Could not extract expiry header. Using default minimum.");
                j3 = j;
                list = (List) Map.EL.getOrDefault(allHeaders, "ETag", ekoe.a);
                Optional optionalEmpty = Optional.empty();
                if (list != null) {
                    optionalEmpty = Collection.EL.stream(list).findFirst();
                }
                ekrg ekrgVar2 = this.b;
                ekrw ekrwVarH6 = ekrgVar2.h();
                ekrz ekrzVar2 = eksq.a;
                ekrwVarH6.X(ekrzVar2, "Bugle");
                ((ekrd) ((ekrd) ekrwVarH6).h("com/google/android/apps/messaging/shared/business/RbmBusinessInfoJsonRetriever$UrlRequestCallback", "extractETag", 463, "RbmBusinessInfoJsonRetriever.java")).t("ETag: %s", optionalEmpty);
                if (urlResponseInfo.getHttpStatusCode() != 304) {
                    this.c.b(new asnx(optionalEmpty, j3));
                    return;
                }
                String strE = this.d.E();
                if (!strE.isEmpty()) {
                    this.c.b(new asnx(strE, optionalEmpty, j3));
                    return;
                }
                ekrw ekrwVarH7 = ekrgVar2.h();
                ekrwVarH7.X(ekrzVar2, "Bugle");
                ((ekrd) ((ekrd) ekrwVarH7).h("com/google/android/apps/messaging/shared/business/RbmBusinessInfoJsonRetriever$UrlRequestCallback", "onSucceeded", 416, "RbmBusinessInfoJsonRetriever.java")).q("Business Info JSON HTTP retrieval succeeded, but the response was empty.");
                this.c.b(new asnx(500));
                return;
            }
            ekrw ekrwVarH8 = ekrgVar.h();
            ekrwVarH8.X(ekrzVar, "Bugle");
            ((ekrd) ((ekrd) ekrwVarH8).h("com/google/android/apps/messaging/shared/business/RbmBusinessInfoJsonRetriever$UrlRequestCallback", "extractExpiryTimeMillis", 492, "RbmBusinessInfoJsonRetriever.java")).q("Cache control is empty in response. Returning default.");
        }
        j = epochMilli;
        j3 = j;
        list = (List) Map.EL.getOrDefault(allHeaders, "ETag", ekoe.a);
        Optional optionalEmpty2 = Optional.empty();
        if (list != null) {
        }
        ekrg ekrgVar22 = this.b;
        ekrw ekrwVarH62 = ekrgVar22.h();
        ekrz ekrzVar22 = eksq.a;
        ekrwVarH62.X(ekrzVar22, "Bugle");
        ((ekrd) ((ekrd) ekrwVarH62).h("com/google/android/apps/messaging/shared/business/RbmBusinessInfoJsonRetriever$UrlRequestCallback", "extractETag", 463, "RbmBusinessInfoJsonRetriever.java")).t("ETag: %s", optionalEmpty2);
        if (urlResponseInfo.getHttpStatusCode() != 304) {
        }
    }
}
