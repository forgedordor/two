package defpackage;

import android.content.Context;
import android.net.TrafficStats;
import android.os.Process;
import android.text.TextUtils;
import java.io.IOException;
import java.net.URL;
import javax.net.ssl.HttpsURLConnection;

/* compiled from: PG */
/* loaded from: classes4.dex */
public abstract class dewf implements Runnable {
    private static final int a = Math.max(2, eonc.a(((Long) dfnr.a().b.i.a()).longValue()));
    public final String b;
    public final Context c;
    public dewi d;
    private int e = 0;
    private int f = 1;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dewf(String str, Context context, dewi dewiVar) {
        this.b = str;
        this.c = context;
        this.d = dewiVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static int g() {
        return Math.max(1, eonc.a(((Long) dfnr.a().b.j.a()).longValue()));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void h(Integer num) {
        if (e()) {
            int iIntValue = num != null ? num.intValue() : -1;
            if (!dhia.h()) {
                dhja.d(dhia.a, "Analytics are disabled. Ignoring UMA histogram %s", "RcsEngine.BusinessInfo.Retrieval.Failed.Counts");
                return;
            }
            dbzq dbzqVar = dhia.b;
            dbzqVar.getClass();
            dbzqVar.d("RcsEngine.BusinessInfo.Retrieval.Failed.Counts").a(iIntValue, 1L, dbzq.b);
            dhia.f();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void i(int i, Integer num) {
        if (!e() || i == Integer.MIN_VALUE) {
            return;
        }
        if (num == null || num.intValue() != 200) {
            dhia.c(i);
        } else {
            dhia.g(i);
        }
    }

    protected abstract dewi a(HttpsURLConnection httpsURLConnection);

    public abstract String b();

    public abstract String c();

    protected abstract void d(HttpsURLConnection httpsURLConnection);

    protected abstract boolean e();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public HttpsURLConnection f(String str) {
        HttpsURLConnection httpsURLConnection = (HttpsURLConnection) new URL(str).openConnection();
        httpsURLConnection.setReadTimeout(10000);
        httpsURLConnection.setConnectTimeout(15000);
        httpsURLConnection.setRequestMethod("GET");
        httpsURLConnection.setDoInput(true);
        return httpsURLConnection;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:101:0x005c */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:115:? */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:27:0x00cc */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:93:0x01ce */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01da  */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v19, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v8 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() throws Throwable {
        Integer numValueOf;
        HttpsURLConnection httpsURLConnection;
        dewi dewiVarA;
        int responseCode;
        ?? r2;
        String strC = c();
        String strB = b();
        ?? r22 = this.b;
        dhja.k("Attempting business info retrieval runnable (key = %s) for %s at URL: %s", strB, dhja.a(r22), dhja.a(strC != null ? strC : "null"));
        if (this.d != dewi.INFO_LOCALLY_AVAILABLE) {
            this.d = dewi.REQUEST_IN_PROGRESS;
        }
        if (TextUtils.isEmpty(strC)) {
            dhja.q("Cannot download business info for rbmBotId %s from empty url", dhja.a(this.b));
            dewiVarA = dewi.CLIENT_ERROR;
        } else {
            int iA = !e() ? Integer.MIN_VALUE : dhia.a("RcsEngine.BusinessInfo.Retrieval.Duration");
            Integer num = null;
            HttpsURLConnection httpsURLConnectionF = null;
            num = null;
            Integer num2 = null;
            HttpsURLConnection httpsURLConnection2 = null;
            try {
                try {
                    TrafficStats.setThreadStatsTag(Process.myPid());
                    numValueOf = null;
                } catch (Throwable th) {
                    th = th;
                    numValueOf = num;
                    httpsURLConnection2 = r22;
                }
            } catch (IOException e) {
                e = e;
                httpsURLConnection = null;
            } catch (RuntimeException e2) {
                e = e2;
                httpsURLConnection = null;
            } catch (Throwable th2) {
                th = th2;
                numValueOf = null;
            }
            do {
                try {
                    dhja.k("Prepare to download business info: %s / %s...", dhja.a(strC), dhja.a(r22));
                    this.e++;
                    httpsURLConnectionF = f(strC);
                    responseCode = httpsURLConnectionF.getResponseCode();
                    numValueOf = Integer.valueOf(responseCode);
                    dhja.k("Connected to %s for business info. Response code %d. Content length %d", dhja.a(strC), numValueOf, Integer.valueOf(httpsURLConnectionF.getContentLength()));
                    numValueOf.getClass();
                } catch (IOException e3) {
                    e = e3;
                    httpsURLConnection = httpsURLConnectionF;
                    num2 = numValueOf;
                    dhja.i(e, "IOException retrieving business info for %s", dhja.a(this.b));
                    h(num2);
                    dewiVarA = dewi.CLIENT_ERROR;
                    httpsURLConnection = httpsURLConnection;
                    num2 = num2;
                    if (httpsURLConnection != null) {
                        try {
                            httpsURLConnection.disconnect();
                        } catch (Exception unused) {
                        }
                    }
                    i(iA, num2);
                    r22 = httpsURLConnection;
                    num = num2;
                    TrafficStats.clearThreadStatsTag();
                    if (this.d != dewi.INFO_LOCALLY_AVAILABLE) {
                    }
                    dhja.k("Business info availability is %s for botId %s", this.d.toString(), dhja.a(this.b));
                } catch (RuntimeException e4) {
                    e = e4;
                    httpsURLConnection = httpsURLConnectionF;
                    num2 = numValueOf;
                    dhja.i(e, "RuntimeException retrieving business info for %s", dhja.a(this.b));
                    h(num2);
                    dewiVarA = dewi.SERVER_ERROR;
                    if (httpsURLConnection != null) {
                        httpsURLConnection = httpsURLConnection;
                        num2 = num2;
                        httpsURLConnection.disconnect();
                    }
                    i(iA, num2);
                    r22 = httpsURLConnection;
                    num = num2;
                    TrafficStats.clearThreadStatsTag();
                    if (this.d != dewi.INFO_LOCALLY_AVAILABLE) {
                    }
                    dhja.k("Business info availability is %s for botId %s", this.d.toString(), dhja.a(this.b));
                } catch (Throwable th3) {
                    th = th3;
                    httpsURLConnection2 = httpsURLConnectionF;
                    if (httpsURLConnection2 != null) {
                        try {
                            httpsURLConnection2.disconnect();
                        } catch (Exception unused2) {
                        }
                    }
                    i(iA, numValueOf);
                    TrafficStats.clearThreadStatsTag();
                    throw th;
                }
                if (responseCode == 200) {
                    dhja.k("Fetching %s...", dhja.a(strC));
                    dewiVarA = a(httpsURLConnectionF);
                    dewi dewiVar = dewi.INFO_LOCALLY_AVAILABLE;
                    if (dewiVarA == dewiVar) {
                        boolean zE = e();
                        r2 = zE;
                        if (zE) {
                            dhia.d("RcsEngine.BusinessInfo.Retrieval.Succeeded.Counts");
                            r2 = "RcsEngine.BusinessInfo.Retrieval.Succeeded.Counts";
                        }
                    } else {
                        h(numValueOf);
                        r2 = dewiVar;
                    }
                    if (httpsURLConnectionF != null) {
                        r2 = r2;
                        try {
                            httpsURLConnectionF.disconnect();
                        } catch (Exception unused3) {
                        }
                    }
                    i(iA, numValueOf);
                    r22 = r2;
                    num = httpsURLConnectionF;
                    TrafficStats.clearThreadStatsTag();
                } else {
                    numValueOf.getClass();
                    if (responseCode == 304) {
                        r2 = "Response not modified for %s.";
                        dhja.k("Response not modified for %s.", dhja.a(strC));
                        d(httpsURLConnectionF);
                        dewiVarA = dewi.INFO_LOCALLY_AVAILABLE;
                        if (httpsURLConnectionF != null) {
                            r2 = r2;
                            httpsURLConnectionF.disconnect();
                        }
                        i(iA, numValueOf);
                        r22 = r2;
                        num = httpsURLConnectionF;
                        TrafficStats.clearThreadStatsTag();
                    } else {
                        numValueOf.getClass();
                        if (responseCode >= 500) {
                            numValueOf.getClass();
                            if (responseCode < 600) {
                                dhja.k("Retrying (response code %d) %s.", numValueOf, dhja.a(strC));
                                int iMax = Math.max(1, eonc.a(((Long) dfnr.a().b.h.a()).longValue()));
                                int i = this.f;
                                this.f = i * a;
                                dhja.q("Received 503 response. Retry in %d seconds, number of attempts = %d, max retries = %d", Integer.valueOf(iMax * i), Integer.valueOf(this.e), Integer.valueOf(g()));
                                synchronized (this) {
                                    try {
                                        Thread.sleep(r9 * 1000);
                                    } catch (InterruptedException unused4) {
                                        dhja.q("Business Info retrieval runnable interrupted while waiting for retry, moving to next retrieval iteration.", new Object[0]);
                                    }
                                }
                            }
                        }
                        r2 = new Object[]{numValueOf};
                        dhja.k("Cannot retrieve business info for response code %d", r2);
                        dewiVarA = dewi.CLIENT_ERROR;
                        r2 = r2;
                        if (httpsURLConnectionF != null) {
                            httpsURLConnectionF.disconnect();
                        }
                        i(iA, numValueOf);
                        r22 = r2;
                        num = httpsURLConnectionF;
                        TrafficStats.clearThreadStatsTag();
                    }
                }
            } while (this.e < g());
            h(numValueOf);
            if (httpsURLConnectionF != null) {
                try {
                    httpsURLConnectionF.disconnect();
                } catch (Exception unused5) {
                }
            }
            i(iA, numValueOf);
            TrafficStats.clearThreadStatsTag();
            dewiVarA = dewi.SERVER_ERROR;
        }
        if (this.d != dewi.INFO_LOCALLY_AVAILABLE) {
            this.d = dewiVarA;
        }
        dhja.k("Business info availability is %s for botId %s", this.d.toString(), dhja.a(this.b));
    }
}
