package defpackage;

import android.content.Context;
import android.net.TrafficStats;
import android.net.Uri;
import android.os.Process;
import android.webkit.MimeTypeMap;
import com.google.android.ims.filetransfer.http.runnable.GenericFileTransferException;
import com.google.android.ims.provisioning.config.InstantMessageConfiguration;
import com.google.android.ims.rcsservice.businessinfo.BasePaymentResult;
import com.google.android.ims.rcsservice.filetransfer.FileTransferInfo;
import j$.time.Duration;
import j$.util.Objects;
import java.io.IOException;
import java.net.URI;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpPut;
import org.apache.http.client.methods.HttpRequestBase;
import org.apache.http.impl.auth.RFC2617Scheme;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.protocol.BasicHttpContext;
import org.apache.http.protocol.HttpContext;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dfgb extends dfig {
    static final dfny a = dfnv.b("enable_get_upload_info_retry");
    private static final Uri k = Uri.EMPTY;
    public HttpRequestBase b;
    private final FileTransferInfo l;
    private final String m;
    private final boolean n;
    private final dgfu o;
    private final dfgu p;
    private final String q;
    private final String r;
    private final fcsu s;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dfgb(Context context, dfdv dfdvVar, dgfu dgfuVar, fcsu fcsuVar, long j, String str, String str2, FileTransferInfo fileTransferInfo, InstantMessageConfiguration instantMessageConfiguration, dfif dfifVar, boolean z, deyb deybVar, dfgu dfguVar, String str3) {
        super(context, j, str, instantMessageConfiguration, dfifVar, dfdvVar, deybVar, fcsuVar);
        this.l = fileTransferInfo;
        this.m = str2;
        this.n = z;
        this.o = dgfuVar;
        this.s = fcsuVar;
        this.p = dfguVar;
        this.q = str3;
        this.r = instantMessageConfiguration.mFtHttpContentServerUri;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final HttpResponse j(DefaultHttpClient defaultHttpClient, HttpRequestBase httpRequestBase, HttpContext httpContext) throws IOException {
        try {
            return (HttpResponse) (httpContext == null ? this.p.b(defaultHttpClient, httpRequestBase) : this.p.a(defaultHttpClient, httpContext, httpRequestBase)).get(((Integer) dfpe.c().a.b.a()).intValue(), TimeUnit.SECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e) {
            throw new IOException("Couldn't obtain HttpReponse from future.", e);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final HttpPost k() {
        HttpPost httpPost = new HttpPost(this.d.mFtHttpContentServerUri);
        httpPost.setHeader("User-Agent", this.q);
        return httpPost;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void l(Exception exc) {
        int i;
        if (this.j) {
            dhja.o("HTTP file transfer canceled", new Object[0]);
            i = 5;
        } else {
            dhja.i(exc, "Unable to perform HTTP file transfer", new Object[0]);
            b(dfek.e);
            if (!this.j && this.i <= 1) {
                this.h.a(ewkx.FILE_TRANSFER_FAILURE_REASON_SESSION_ERROR);
                i = 8;
            } else {
                this.h.a(ewkx.FILE_TRANSFER_FAILURE_REASON_MAX_RETRIES_REACHED);
                i = 11;
            }
        }
        d(20013, i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void m(HttpResponse httpResponse, Set set) throws IOException {
        dhja.c("Received %s, expecting %s", httpResponse.getStatusLine(), set);
        int statusCode = httpResponse.getStatusLine().getStatusCode();
        if (set.contains(Integer.valueOf(statusCode))) {
            return;
        }
        this.h.a(ewkx.FILE_TRANSFER_FAILURE_REASON_UNEXPECTED_HTTP_RESPONSE_CODE);
        try {
            throw new dfih(statusCode, dfhq.c(httpResponse));
        } catch (IllegalArgumentException e) {
            this.h.a(ewkx.FILE_TRANSFER_FAILURE_REASON_INVALID_RETRY_AFTER_VALUE);
            throw new IOException(e);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:14:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final byte[] n(DefaultHttpClient defaultHttpClient, HttpContext httpContext) throws IOException {
        ffhs ffhsVar;
        e();
        dhja.c("Attempting full file upload", new Object[0]);
        e();
        dfel dfelVar = new dfel(this.c, this.f, this.e);
        dfelVar.d("tid", new ffhx(this.m, "text/plain", Charset.forName("UTF-8")));
        FileTransferInfo fileTransferInfo = this.l;
        String str = fileTransferInfo.e;
        byte[] bArr = fileTransferInfo.d;
        dfei dfeiVar = null;
        if (!Objects.isNull(bArr)) {
            String str2 = fileTransferInfo.c;
            if (Objects.isNull(str2) || Objects.isNull(str)) {
                ffhsVar = null;
            } else {
                int iLastIndexOf = str.lastIndexOf(".");
                String strSubstring = iLastIndexOf > 0 ? str.substring(0, iLastIndexOf - 1) : str;
                ffhsVar = new ffhs(bArr, str2, "thumb_" + strSubstring + "." + MimeTypeMap.getSingleton().getExtensionFromMimeType(str2));
            }
        }
        if (Objects.isNull(ffhsVar)) {
            dhja.c("PreviewBodyPart is null", new Object[0]);
        } else {
            dfelVar.d("Thumbnail", ffhsVar);
        }
        String str3 = fileTransferInfo.b;
        if (!Objects.isNull(str) && !Objects.isNull(str3)) {
            dfeiVar = new dfei(this.o.b(fileTransferInfo.a().toString()), str3, str);
        }
        if (Objects.isNull(dfeiVar)) {
            dhja.c("FileBodyPart is null", new Object[0]);
        } else {
            dfelVar.d("File", dfeiVar);
        }
        HttpPost httpPostK = k();
        httpPostK.setEntity(dfelVar);
        this.b = httpPostK;
        HttpResponse httpResponseJ = j(defaultHttpClient, httpPostK, httpContext);
        HttpEntity entity = httpResponseJ.getEntity();
        int statusCode = httpResponseJ.getStatusLine().getStatusCode();
        if (statusCode != 200) {
            this.h.a(ewkx.FILE_TRANSFER_FAILURE_REASON_UNEXPECTED_HTTP_RESPONSE_CODE);
            throw new dfih(statusCode, dfhq.c(httpResponseJ));
        }
        if (entity == null) {
            this.h.a(ewkx.FILE_TRANSFER_FAILURE_REASON_EMPTY_HTTP_RESPONSE_BODY);
            throw new IOException("Did not receive a response body containing the HTTP FT push message");
        }
        byte[] bArrF = f(entity.getContent());
        o(entity);
        p(bArrF);
        return bArrF;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final void o(HttpEntity httpEntity) throws IOException {
        if (httpEntity == null) {
            return;
        }
        httpEntity.consumeContent();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final void p(byte[] bArr) {
        dhja.o("Response:\n%s", new String(bArr, StandardCharsets.UTF_8));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dfig
    public final void a() {
        super.a();
        synchronized (this) {
            notifyAll();
        }
        HttpRequestBase httpRequestBase = this.b;
        if (httpRequestBase == null || httpRequestBase.isAborted()) {
            return;
        }
        new dfga(this).start();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:45:0x02a7 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:47:0x02a9 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0306 A[Catch: all -> 0x02ab, TryCatch #4 {all -> 0x02ab, blocks: (B:3:0x0032, B:5:0x0089, B:10:0x00b0, B:12:0x00c6, B:18:0x00d7, B:43:0x0293, B:13:0x00ce, B:15:0x00d2, B:20:0x00df, B:22:0x0135, B:26:0x0154, B:27:0x0162, B:28:0x0166, B:30:0x017b, B:32:0x0197, B:34:0x01f9, B:36:0x0201, B:38:0x0254, B:39:0x0260, B:40:0x0277, B:55:0x02b7, B:58:0x02d0, B:64:0x02eb, B:70:0x0308, B:65:0x02fa, B:67:0x0300, B:68:0x0303, B:69:0x0306, B:42:0x0279, B:23:0x0142, B:25:0x014c, B:6:0x0095, B:8:0x009b, B:9:0x00a5, B:52:0x02af), top: B:78:0x0032, inners: #0 }] */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v5, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r28v0, types: [dfgb, dfig] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        ?? A;
        dfek dfekVarA;
        ekgp ekgpVar;
        BasicHttpContext basicHttpContextB;
        byte[] bArrN;
        dffe dffeVarA;
        long j;
        FileTransferInfo fileTransferInfo;
        char c;
        dhja.c("FileUploadRunnable starting: %s", toString());
        FileTransferInfo fileTransferInfo2 = this.l;
        long j2 = fileTransferInfo2.f;
        d(20001, j2);
        d(20002, j2);
        deyb deybVar = this.h;
        deybVar.c(2);
        String str = this.r;
        DefaultHttpClient defaultHttpClientA = ebiq.a(str);
        try {
            try {
                try {
                    try {
                        TrafficStats.setThreadStatsTag(Process.myPid());
                        long jLongValue = dhkl.a().longValue();
                        e();
                        HttpPost httpPostK = k();
                        ekgpVar = ekoj.a;
                        deybVar.d(str, 3, ekgpVar);
                        HttpResponse httpResponseExecute = defaultHttpClientA.execute(httpPostK);
                        int statusCode = httpResponseExecute.getStatusLine().getStatusCode();
                        A = dhkl.a();
                        deybVar.b(str, statusCode, A.longValue() - jLongValue);
                        o(httpResponseExecute.getEntity());
                        m(httpResponseExecute, ekhx.r(204, 401));
                        RFC2617Scheme rFC2617SchemeA = null;
                        if (httpResponseExecute.getStatusLine().getStatusCode() != 401) {
                            dhja.o("HTTP client authentication not required!", new Object[0]);
                            deybVar.a = ewkt.AUTHENTICATION_TYPE_NONE;
                        } else if (httpResponseExecute.containsHeader("WWW-Authenticate")) {
                            rFC2617SchemeA = dfik.a(httpResponseExecute.getFirstHeader("WWW-Authenticate"));
                            dfik.c(defaultHttpClientA, rFC2617SchemeA);
                        } else {
                            dhja.q("No %s header found in initial response!", "WWW-Authenticate");
                        }
                        basicHttpContextB = dfik.b(rFC2617SchemeA);
                        d(20010, fileTransferInfo2.f);
                        deybVar.c(3);
                    } catch (Exception e) {
                        l(e);
                    }
                } catch (GenericFileTransferException e2) {
                    e = e2;
                    A = 0;
                }
            } catch (dfih e3) {
                e = e3;
                A = 0;
            }
            try {
            } catch (GenericFileTransferException e4) {
                e = e4;
                Object[] objArr = new Object[1];
                objArr[A] = e;
                dhja.k("GenericFileTransferException thrown %s", objArr);
                this.h.a(e.a());
                l(e);
            } catch (dfih e5) {
                e = e5;
                Object[] objArr2 = new Object[1];
                objArr2[A] = e.getMessage();
                dhja.g("HttpResponseException occurred while uploading, %s", objArr2);
                int i = e.a;
                Duration duration = e.b;
                if (i == 401) {
                    dfekVarA = dfek.f;
                    b(dfekVarA);
                    this.h.a(ewkx.FILE_TRANSFER_FAILURE_REASON_SESSION_ERROR);
                    i(h(dfekVarA), ((dfeg) dfekVarA).b);
                } else {
                    if (i == 403) {
                        dfekVarA = dfpe.o() ? dfek.f : dfek.c;
                    } else if (i != 422) {
                        dfej dfejVarC = dfek.c();
                        dfejVarC.c(3);
                        dfejVarC.b(duration);
                        dfekVarA = dfejVarC.a();
                    }
                    b(dfekVarA);
                    this.h.a(ewkx.FILE_TRANSFER_FAILURE_REASON_SESSION_ERROR);
                    i(h(dfekVarA), ((dfeg) dfekVarA).b);
                }
            }
            if (fileTransferInfo2.f != -1) {
                if (this.n || this.i > 0) {
                    e();
                    HttpGet httpGet = new HttpGet(String.valueOf(this.d.mFtHttpContentServerUri).concat(String.valueOf(String.format("?tid=%s&get_upload_info", this.m))));
                    httpGet.setHeader("User-Agent", this.q);
                    this.b = httpGet;
                    dhja.c("Transferring partial file, retrieving upload info: %s", httpGet.getURI());
                    deybVar.d(str, 2, ekgpVar);
                    HttpResponse httpResponseJ = j(defaultHttpClientA, this.b, basicHttpContextB);
                    HttpEntity entity = httpResponseJ.getEntity();
                    if (((Boolean) a.a()).booleanValue()) {
                        m(httpResponseJ, new ekph(Integer.valueOf(BasePaymentResult.ERROR_REQUEST_FAILED)));
                    } else if (httpResponseJ.getStatusLine().getStatusCode() != 200) {
                        o(entity);
                        bArrN = n(defaultHttpClientA, basicHttpContextB);
                    }
                    byte[] bArrF = f(entity.getContent());
                    o(entity);
                    p(bArrF);
                    try {
                        dffeVarA = dffe.a(bArrF);
                        dhja.c("Received file resume info: %s", dffeVarA);
                        j = dffeVarA.a;
                        fileTransferInfo = this.l;
                    } catch (IOException e6) {
                        this.h.e(this.r);
                        dhja.q("Unable to parse file resume info: %s", e6.getMessage());
                        bArrN = n(defaultHttpClientA, basicHttpContextB);
                    }
                    if (j < fileTransferInfo.f - 1) {
                        dhja.c("Uploading partial file to %s", dffeVarA.b);
                        HttpPut httpPut = new HttpPut(dffeVarA.b);
                        c = 0;
                        dfhd dfhdVar = new dfhd(this.c, dffeVarA, fileTransferInfo, this.f, this.o, this.e);
                        httpPut.setEntity(dfhdVar);
                        long j3 = dfhdVar.a.a + 1;
                        long j4 = dfhdVar.b.f;
                        httpPut.setHeader("Content-Range", String.format(Locale.US, "bytes %d-%d/%d", Long.valueOf(j3), Long.valueOf(j4 - 1), Long.valueOf(j4)));
                        httpPut.setHeader("User-Agent", this.q);
                        this.b = httpPut;
                        HttpResponse httpResponseJ2 = j(defaultHttpClientA, httpPut, basicHttpContextB);
                        o(httpResponseJ2.getEntity());
                        if (httpResponseJ2.getStatusLine().getStatusCode() != 200) {
                            bArrN = n(defaultHttpClientA, basicHttpContextB);
                        }
                        d(20011, 0L);
                        this.h.c(6);
                        c(bArrN, k);
                    }
                    c = 0;
                    String str2 = this.d.mFtHttpContentServerUri;
                    Object[] objArr3 = new Object[1];
                    objArr3[c] = this.m;
                    HttpGet httpGet2 = new HttpGet(String.valueOf(str2).concat(String.valueOf(String.format("?tid=%s&get_download_info", objArr3))));
                    httpGet2.setHeader("User-Agent", this.q);
                    this.b = httpGet2;
                    URI uri = httpGet2.getURI();
                    Object[] objArr4 = new Object[1];
                    objArr4[c] = uri;
                    dhja.c("Get download info: %s", objArr4);
                    deyb deybVar2 = this.h;
                    deybVar2.d(this.r, 2, ekoj.a);
                    HttpResponse httpResponseJ3 = j(defaultHttpClientA, this.b, basicHttpContextB);
                    HttpEntity entity2 = httpResponseJ3.getEntity();
                    if (httpResponseJ3.getStatusLine().getStatusCode() != 200) {
                        o(entity2);
                        deybVar2.a(ewkx.FILE_TRANSFER_FAILURE_REASON_UNEXPECTED_HTTP_RESPONSE_CODE);
                        throw new IOException("Unable to retrieve download info!");
                    }
                    bArrN = f(entity2.getContent());
                    o(entity2);
                    d(20011, 0L);
                    this.h.c(6);
                    c(bArrN, k);
                }
                d(20011, 0L);
                this.h.c(6);
                c(bArrN, k);
            }
            dhja.q("Not resume-able, unknown file size!", new Object[0]);
            bArrN = n(defaultHttpClientA, basicHttpContextB);
            d(20011, 0L);
            this.h.c(6);
            c(bArrN, k);
        } finally {
            defaultHttpClientA.getConnectionManager().shutdown();
            TrafficStats.clearThreadStatsTag();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dfig
    public final String toString() {
        return "Upload: " + super.toString() + ", TID " + this.m + ", isExplicitResume " + this.n;
    }
}
