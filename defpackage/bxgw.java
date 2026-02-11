package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.TrafficStats;
import android.net.Uri;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bxgw extends bxge {
    private static volatile qzr h;
    private final cpeo j;
    public static final cqce g = cqce.g("Bugle", "NetworkUriImageRequest");
    private static final int i = (int) TimeUnit.SECONDS.toMillis(10);

    /* compiled from: PG */
    public interface a {
        cpeo iv();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bxgw(Context context, bxhb bxhbVar) {
        super(context, bxhbVar);
        this.e = 0;
        this.j = ((a) ehli.a(context, a.class)).iv();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bxge
    protected final InputStream i() {
        cqaz.h();
        String string = ((bxhb) this.b).a().toString();
        try {
            return new URL(string).openStream();
        } catch (Exception e) {
            cqbd cqbdVarB = g.b();
            cqbdVarB.I("Exception trying to get inputStream for image.");
            cqbdVarB.A("url", string);
            cqbdVarB.s(e);
            return null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v1, resolved type: java.lang.Thread */
    /* JADX DEBUG: Multi-variable search result rejected for r8v0, resolved type: java.net.HttpURLConnection */
    /* JADX DEBUG: Multi-variable search result rejected for r8v1, resolved type: java.net.HttpURLConnection */
    /* JADX DEBUG: Multi-variable search result rejected for r8v2, resolved type: java.net.HttpURLConnection */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.bxge
    public final Bitmap l() throws Throwable {
        CountDownLatch countDownLatch;
        IOException e;
        HttpURLConnection httpURLConnection;
        MalformedURLException e2;
        OutOfMemoryError e3;
        cqaz.h();
        final bxgv bxgvVar = new bxgv();
        String string = ((bxhb) this.b).a().toString();
        final CountDownLatch countDownLatch2 = new CountDownLatch(1);
        Context context = this.a;
        if (h == null) {
            synchronized (bxgw.class) {
                if (h == null) {
                    h = ras.a(context);
                }
            }
        }
        HttpURLConnection httpURLConnection2 = null;
        bitmap = null;
        bitmap = null;
        Bitmap bitmap = null;
        h.a(new ran(string, new qzt() { // from class: bxgt
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.qzt
            public final void a(Object obj) {
                cqce cqceVar = bxgw.g;
                cqaz.l(obj);
                bxgv bxgvVar2 = bxgvVar;
                cqaz.i(bxgvVar2.a);
                bxgvVar2.a = (Bitmap) obj;
                countDownLatch2.countDown();
            }
        }, null, new qzs() { // from class: bxgu
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.qzs
            public final void a(qzx qzxVar) {
                bxgw.g.s("Error loading image from volley!", qzxVar);
                countDownLatch2.countDown();
            }
        }));
        try {
            countDownLatch2.await(i, TimeUnit.MILLISECONDS);
            countDownLatch = countDownLatch2;
        } catch (InterruptedException unused) {
            Thread threadCurrentThread = Thread.currentThread();
            threadCurrentThread.interrupt();
            countDownLatch = threadCurrentThread;
        }
        Bitmap bitmapDecodeStream = bxgvVar.a;
        try {
            if (bitmapDecodeStream != null) {
                return bitmapDecodeStream;
            }
            try {
                httpURLConnection = (HttpURLConnection) new URL(string).openConnection();
                try {
                    httpURLConnection.setDoInput(true);
                    httpURLConnection.connect();
                    if (httpURLConnection.getResponseCode() == 200) {
                        bitmapDecodeStream = BitmapFactory.decodeStream(httpURLConnection.getInputStream());
                    }
                    bitmap = bitmapDecodeStream;
                    if (httpURLConnection == null) {
                        return bitmap;
                    }
                } catch (IOException e4) {
                    e = e4;
                    cqbd cqbdVarE = g.e();
                    cqbdVarE.I("IOException trying to get inputStream for image.");
                    cqbdVarE.A("url", string);
                    cqbdVarE.s(e);
                    if (httpURLConnection == null) {
                        return bitmapDecodeStream;
                    }
                    httpURLConnection.disconnect();
                    return bitmap;
                } catch (OutOfMemoryError e5) {
                    e3 = e5;
                    cqbd cqbdVarE2 = g.e();
                    cqbdVarE2.I("OutOfMemoryError for image.");
                    cqbdVarE2.A("url", string);
                    cqbdVarE2.s(e3);
                    this.j.a(15, 1);
                    if (httpURLConnection == null) {
                        return bitmapDecodeStream;
                    }
                    httpURLConnection.disconnect();
                    return bitmap;
                } catch (MalformedURLException e6) {
                    e2 = e6;
                    cqbd cqbdVarE3 = g.e();
                    cqbdVarE3.I("MalformedUrl for image.");
                    cqbdVarE3.A("url", string);
                    cqbdVarE3.s(e2);
                    if (httpURLConnection == null) {
                        return bitmapDecodeStream;
                    }
                    httpURLConnection.disconnect();
                    return bitmap;
                }
            } catch (OutOfMemoryError e7) {
                e3 = e7;
                httpURLConnection = null;
            } catch (MalformedURLException e8) {
                e2 = e8;
                httpURLConnection = null;
            } catch (IOException e9) {
                e = e9;
                httpURLConnection = null;
            } catch (Throwable th) {
                th = th;
                if (httpURLConnection2 != null) {
                    httpURLConnection2.disconnect();
                }
                throw th;
            }
            httpURLConnection.disconnect();
            return bitmap;
        } catch (Throwable th2) {
            th = th2;
            httpURLConnection2 = countDownLatch;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:10:0x003b */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:30:0x0011 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:8:0x0039 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0077  */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.net.HttpURLConnection] */
    @Override // defpackage.bxge
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected final boolean o() throws Throwable {
        IOException e;
        HttpURLConnection httpURLConnection;
        MalformedURLException e2;
        cqaz.h();
        Uri uriA = ((bxhb) this.b).a();
        ?? r2 = 8963;
        boolean zEqualsIgnoreCase = false;
        HttpURLConnection httpURLConnection2 = null;
        try {
            try {
                TrafficStats.setThreadStatsTag(8963);
                httpURLConnection = (HttpURLConnection) new URL(uriA.toString()).openConnection();
                try {
                    httpURLConnection.connect();
                    int responseCode = httpURLConnection.getResponseCode();
                    r2 = httpURLConnection;
                    if (responseCode == 200) {
                        zEqualsIgnoreCase = "image/gif".equalsIgnoreCase(httpURLConnection.getContentType());
                        r2 = httpURLConnection;
                    }
                } catch (MalformedURLException e3) {
                    e2 = e3;
                    cqbd cqbdVarB = g.b();
                    cqbdVarB.I("MalformedUrl for image.");
                    cqbdVarB.A("url", uriA);
                    cqbdVarB.s(e2);
                    r2 = httpURLConnection;
                    if (r2 != 0) {
                    }
                    TrafficStats.clearThreadStatsTag();
                    return zEqualsIgnoreCase;
                } catch (IOException e4) {
                    e = e4;
                    cqbd cqbdVarB2 = g.b();
                    cqbdVarB2.I("IOException trying to get inputStream for image.");
                    cqbdVarB2.A("url", uriA);
                    cqbdVarB2.s(e);
                    r2 = httpURLConnection;
                    if (r2 != 0) {
                    }
                    TrafficStats.clearThreadStatsTag();
                    return zEqualsIgnoreCase;
                }
            } catch (Throwable th) {
                th = th;
                httpURLConnection2 = r2;
                if (httpURLConnection2 != null) {
                    httpURLConnection2.disconnect();
                }
                TrafficStats.clearThreadStatsTag();
                throw th;
            }
        } catch (MalformedURLException e5) {
            e2 = e5;
            httpURLConnection = null;
        } catch (IOException e6) {
            e = e6;
            httpURLConnection = null;
        } catch (Throwable th2) {
            th = th2;
            if (httpURLConnection2 != null) {
            }
            TrafficStats.clearThreadStatsTag();
            throw th;
        }
        if (r2 != 0) {
            r2.disconnect();
        }
        TrafficStats.clearThreadStatsTag();
        return zEqualsIgnoreCase;
    }
}
