package defpackage;

import android.content.Context;
import android.net.Network;
import android.net.TrafficStats;
import android.os.Process;
import android.text.TextUtils;
import android.util.Base64;
import j$.util.Optional;
import j$.util.function.Function$CC;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpCookie;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dgkn {
    private static final eksp e = eksp.c(dhin.a);
    public final ExecutorService a;
    public final deyo b;
    public final dgnl c;
    public final crny d;
    private final dgix f;
    private final dheq g;
    private final dgkj h;
    private final fcsu i;
    private final fcsu j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dgkn(deyo deyoVar, dgnl dgnlVar, dgix dgixVar, dheq dheqVar, dgkj dgkjVar, crny crnyVar, ExecutorService executorService, fcsu fcsuVar, fcsu fcsuVar2) {
        this.b = deyoVar;
        this.c = dgnlVar;
        this.f = dgixVar;
        this.g = dheqVar;
        this.h = dgkjVar;
        this.d = crnyVar;
        this.i = fcsuVar;
        this.a = executorService;
        this.j = fcsuVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static void e(HttpURLConnection httpURLConnection, dgng dgngVar, dgib dgibVar, int i) {
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        dgngVar.ao(dgibVar, i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void f(Context context, ckja ckjaVar, int i, String str, String str2, dggn dggnVar) {
        int i2;
        String str3;
        String str4;
        ewrp ewrpVar = ewrp.RCS_PROVISIONING_UNKNOWN_STATE;
        String str5 = (String) Optional.ofNullable(str2).map(new Function() { // from class: ckis
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ejwk.a((String) obj);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }).orElse("unknown");
        ckim ckimVar = new ckim();
        ckimVar.b(ewrpVar);
        ckimVar.f = 2;
        if (str == null) {
            throw new NullPointerException("Null requestId");
        }
        ckimVar.b = str;
        ckimVar.a(str5);
        if (ckimVar.d == null) {
            ckimVar.d = (ewla) ewlc.a.createBuilder();
        }
        ewla ewlaVar = ckimVar.d;
        ewlaVar.copyOnWrite();
        ewlc ewlcVar = (ewlc) ewlaVar.instance;
        ewlc ewlcVar2 = ewlc.a;
        ewlcVar.c = i - 1;
        ewlcVar.b |= 1;
        ckimVar.b(ckjaVar.b());
        ckimVar.a(ckjaVar.f());
        deyo deyoVar = this.b;
        ewla ewlaVar2 = ckimVar.d;
        if (ewlaVar2 != null) {
            ckimVar.e = (ewlc) ewlaVar2.build();
        } else if (ckimVar.e == null) {
            ckimVar.e = (ewlc) ((ewla) ewlc.a.createBuilder()).build();
        }
        ewrp ewrpVar2 = ckimVar.a;
        if (ewrpVar2 != null && (i2 = ckimVar.f) != 0 && (str3 = ckimVar.b) != null && (str4 = ckimVar.c) != null) {
            deyoVar.j(context, new ckin(ewrpVar2, i2, str3, str4, ckimVar.e), dggnVar);
            return;
        }
        StringBuilder sb = new StringBuilder();
        if (ckimVar.a == null) {
            sb.append(" requestState");
        }
        if (ckimVar.f == 0) {
            sb.append(" provisioningEngineWorker");
        }
        if (ckimVar.b == null) {
            sb.append(" requestId");
        }
        if (ckimVar.c == null) {
            sb.append(" provisioningSessionId");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(HttpURLConnection httpURLConnection, InputStream inputStream, String str) {
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException e2) {
                dhja.s(e2, "Unable to close response body input stream in state %s", str);
            }
        }
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void b(String str) {
        dgsz dgszVar = (dgsz) this.i.b();
        int i = ekgb.d;
        dgszVar.s(str, ekoe.a);
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, INVOKE, MOVE_EXCEPTION, THROW, IF] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 3, expect 1 */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01f6 A[Catch: dhhd -> 0x0252, dgqu -> 0x0254, IOException -> 0x0256, SocketTimeoutException -> 0x0258, all -> 0x025a, TryCatch #13 {SocketTimeoutException -> 0x0258, IOException -> 0x0256, blocks: (B:5:0x0015, B:7:0x003a, B:8:0x0041, B:10:0x004b, B:11:0x0052, B:50:0x016a, B:52:0x01f6, B:54:0x01fc, B:56:0x020a, B:58:0x0217, B:61:0x0235, B:63:0x023a, B:72:0x024a, B:71:0x0247, B:57:0x0211, B:74:0x024c, B:16:0x0066, B:18:0x0072, B:20:0x007c, B:49:0x0156), top: B:106:0x0015, outer: #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x024c A[Catch: dhhd -> 0x0252, dgqu -> 0x0254, IOException -> 0x0256, SocketTimeoutException -> 0x0258, all -> 0x025a, PHI: r4
      0x024c: PHI (r4v19 int) = (r4v18 int), (r4v21 int) binds: [B:51:0x01f4, B:73:0x024b] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #13 {SocketTimeoutException -> 0x0258, IOException -> 0x0256, blocks: (B:5:0x0015, B:7:0x003a, B:8:0x0041, B:10:0x004b, B:11:0x0052, B:50:0x016a, B:52:0x01f6, B:54:0x01fc, B:56:0x020a, B:58:0x0217, B:61:0x0235, B:63:0x023a, B:72:0x024a, B:71:0x0247, B:57:0x0211, B:74:0x024c, B:16:0x0066, B:18:0x0072, B:20:0x007c, B:49:0x0156), top: B:106:0x0015, outer: #9 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final Optional c(Context context, dgng dgngVar, Network network, String str, int i, ckja ckjaVar, dggn dggnVar) {
        Throwable th;
        int i2;
        Object obj;
        int responseCode;
        if (ckjaVar == null) {
            throw new IllegalStateException("ProvisioningHttpRequest should not be null");
        }
        HttpURLConnection httpURLConnectionB = null;
        try {
            try {
                try {
                    TrafficStats.setThreadStatsTag(Process.myPid());
                    httpURLConnectionB = this.c.b(network, ckjaVar);
                    httpURLConnectionB.setRequestProperty("rcs-pe-version", "3");
                    httpURLConnectionB.setRequestProperty("rcs-pe-location", "3");
                    if (ckjaVar.a().c("msisdn_source")) {
                        httpURLConnectionB.setRequestProperty("msisdn_source", ckjaVar.k("msisdn_source"));
                    }
                    if (ckjaVar.a().c("gmscore_instance_id_token")) {
                        httpURLConnectionB.setRequestProperty("gmscore_instance_id_token", ckjaVar.k("gmscore_instance_id_token"));
                    }
                    int iA = ewll.a(ckjaVar.a().c);
                    if (iA != 0 && iA == 3 && ckjaVar.j().containsKey("rcs_msisdn_token") && ckjaVar.c().isPresent()) {
                        httpURLConnectionB.setDoOutput(true);
                        httpURLConnectionB.setRequestProperty(ffho.a, "text/plain");
                        try {
                            try {
                                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(httpURLConnectionB.getOutputStream());
                                try {
                                    String str2 = dggo.a(dggnVar).a;
                                    Object obj2 = ckjaVar.c().get();
                                    String strK = ckjaVar.k("gmscore_instance_id_token");
                                    String str3 = ((epib) obj2).k;
                                    if (strK.equals(str3)) {
                                        obj = obj2;
                                        i2 = 2;
                                    } else {
                                        try {
                                            i2 = 2;
                                            try {
                                                obj = obj2;
                                                ((eksl) ((eksl) e.j()).h("com/google/android/ims/provisioning/engine/ProvisioningEngineNetworkUtils", "decorateConnection", 490, "ProvisioningEngineNetworkUtils.java")).D("IID token in header: %s is different from IID token in body: %s", strK, str3);
                                            } catch (Throwable th2) {
                                                th = th2;
                                                th = th;
                                                try {
                                                    bufferedOutputStream.close();
                                                    throw th;
                                                } catch (Throwable th3) {
                                                    th.addSuppressed(th3);
                                                    throw th;
                                                }
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                            th = th;
                                            bufferedOutputStream.close();
                                            throw th;
                                        }
                                    }
                                    epie epieVarF = ((dgsz) this.i.b()).f(str2);
                                    ((eksl) ((eksl) e.h()).h("com/google/android/ims/provisioning/engine/ProvisioningEngineNetworkUtils", "decorateConnection", 496, "ProvisioningEngineNetworkUtils.java")).t("UPI eligibility status: %s", epieVarF.name());
                                    epid epidVar = (epid) epif.a.createBuilder();
                                    epidVar.copyOnWrite();
                                    epif epifVar = (epif) epidVar.instance;
                                    epifVar.d = (epib) obj;
                                    epifVar.b |= 2;
                                    epidVar.copyOnWrite();
                                    epif epifVar2 = (epif) epidVar.instance;
                                    epifVar2.c = epieVarF.a();
                                    epifVar2.b |= 1;
                                    bufferedOutputStream.write(Base64.encode(((epif) epidVar.build()).toByteArray(), i2));
                                    bufferedOutputStream.close();
                                } catch (Throwable th5) {
                                    th = th5;
                                }
                            } catch (IOException e2) {
                                e = e2;
                                ((eksl) ((eksl) ((eksl) e.i()).g(e)).h("com/google/android/ims/provisioning/engine/ProvisioningEngineNetworkUtils", "decorateConnection", (char) 504, "ProvisioningEngineNetworkUtils.java")).q("Exception while adding UPI request body to HTTP request");
                                deyo deyoVar = this.b;
                                deyoVar.k(context, ckjaVar, Integer.toString(i), dggnVar);
                                ejxm ejxmVarC = ejxm.c(ejsz.a);
                                responseCode = httpURLConnectionB.getResponseCode();
                                long jA = ejxmVarC.a(TimeUnit.MILLISECONDS);
                                ewrp ewrpVar = ewrp.RCS_PROVISIONING_UNKNOWN_STATE;
                                String string = Integer.toString(i);
                                String str4 = (String) Optional.ofNullable(str).map(new Function() { // from class: ckjb
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    /* renamed from: andThen */
                                    public final /* synthetic */ Function mo536andThen(Function function) {
                                        return Function$CC.$default$andThen(this, function);
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    public final Object apply(Object obj3) {
                                        return ejwk.a((String) obj3);
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    public final /* synthetic */ Function compose(Function function) {
                                        return Function$CC.$default$compose(this, function);
                                    }
                                }).orElse("unknown");
                                ckiq ckiqVar = new ckiq();
                                ckiqVar.e(ewrpVar);
                                ckiqVar.a = 2;
                                ckiqVar.d(string);
                                ckiqVar.c(str4);
                                ewlq ewlqVarB = ckiqVar.b();
                                ewlqVarB.copyOnWrite();
                                ewlr ewlrVar = (ewlr) ewlqVarB.instance;
                                ewlr ewlrVar2 = ewlr.a;
                                ewlrVar.b |= 1;
                                ewlrVar.c = responseCode;
                                int iMin = (int) Math.min(2147483647L, jA);
                                ewlqVarB.copyOnWrite();
                                ewlr ewlrVar3 = (ewlr) ewlqVarB.instance;
                                ewlrVar3.b |= 2;
                                ewlrVar3.d = iMin;
                                ckiqVar.e(ckjaVar.b());
                                ckiqVar.c(ckjaVar.f());
                                deyoVar.l(context, ckiqVar.a(), dggnVar);
                                if (responseCode != 200) {
                                }
                                TrafficStats.clearThreadStatsTag();
                                return Optional.ofNullable(httpURLConnectionB);
                            }
                        } catch (IOException e3) {
                            e = e3;
                            ((eksl) ((eksl) ((eksl) e.i()).g(e)).h("com/google/android/ims/provisioning/engine/ProvisioningEngineNetworkUtils", "decorateConnection", (char) 504, "ProvisioningEngineNetworkUtils.java")).q("Exception while adding UPI request body to HTTP request");
                            deyo deyoVar2 = this.b;
                            deyoVar2.k(context, ckjaVar, Integer.toString(i), dggnVar);
                            ejxm ejxmVarC2 = ejxm.c(ejsz.a);
                            responseCode = httpURLConnectionB.getResponseCode();
                            long jA2 = ejxmVarC2.a(TimeUnit.MILLISECONDS);
                            ewrp ewrpVar2 = ewrp.RCS_PROVISIONING_UNKNOWN_STATE;
                            String string2 = Integer.toString(i);
                            String str42 = (String) Optional.ofNullable(str).map(new Function() { // from class: ckjb
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                /* renamed from: andThen */
                                public final /* synthetic */ Function mo536andThen(Function function) {
                                    return Function$CC.$default$andThen(this, function);
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                public final Object apply(Object obj3) {
                                    return ejwk.a((String) obj3);
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                public final /* synthetic */ Function compose(Function function) {
                                    return Function$CC.$default$compose(this, function);
                                }
                            }).orElse("unknown");
                            ckiq ckiqVar2 = new ckiq();
                            ckiqVar2.e(ewrpVar2);
                            ckiqVar2.a = 2;
                            ckiqVar2.d(string2);
                            ckiqVar2.c(str42);
                            ewlq ewlqVarB2 = ckiqVar2.b();
                            ewlqVarB2.copyOnWrite();
                            ewlr ewlrVar4 = (ewlr) ewlqVarB2.instance;
                            ewlr ewlrVar22 = ewlr.a;
                            ewlrVar4.b |= 1;
                            ewlrVar4.c = responseCode;
                            int iMin2 = (int) Math.min(2147483647L, jA2);
                            ewlqVarB2.copyOnWrite();
                            ewlr ewlrVar32 = (ewlr) ewlqVarB2.instance;
                            ewlrVar32.b |= 2;
                            ewlrVar32.d = iMin2;
                            ckiqVar2.e(ckjaVar.b());
                            ckiqVar2.c(ckjaVar.f());
                            deyoVar2.l(context, ckiqVar2.a(), dggnVar);
                            if (responseCode != 200) {
                            }
                            TrafficStats.clearThreadStatsTag();
                            return Optional.ofNullable(httpURLConnectionB);
                        }
                    }
                    deyo deyoVar22 = this.b;
                    deyoVar22.k(context, ckjaVar, Integer.toString(i), dggnVar);
                    ejxm ejxmVarC22 = ejxm.c(ejsz.a);
                    responseCode = httpURLConnectionB.getResponseCode();
                    long jA22 = ejxmVarC22.a(TimeUnit.MILLISECONDS);
                    ewrp ewrpVar22 = ewrp.RCS_PROVISIONING_UNKNOWN_STATE;
                    String string22 = Integer.toString(i);
                    String str422 = (String) Optional.ofNullable(str).map(new Function() { // from class: ckjb
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo536andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        public final Object apply(Object obj3) {
                            return ejwk.a((String) obj3);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    }).orElse("unknown");
                    ckiq ckiqVar22 = new ckiq();
                    ckiqVar22.e(ewrpVar22);
                    ckiqVar22.a = 2;
                    ckiqVar22.d(string22);
                    ckiqVar22.c(str422);
                    ewlq ewlqVarB22 = ckiqVar22.b();
                    ewlqVarB22.copyOnWrite();
                    ewlr ewlrVar42 = (ewlr) ewlqVarB22.instance;
                    ewlr ewlrVar222 = ewlr.a;
                    ewlrVar42.b |= 1;
                    ewlrVar42.c = responseCode;
                    int iMin22 = (int) Math.min(2147483647L, jA22);
                    ewlqVarB22.copyOnWrite();
                    ewlr ewlrVar322 = (ewlr) ewlqVarB22.instance;
                    ewlrVar322.b |= 2;
                    ewlrVar322.d = iMin22;
                    ckiqVar22.e(ckjaVar.b());
                    ckiqVar22.c(ckjaVar.f());
                    deyoVar22.l(context, ckiqVar22.a(), dggnVar);
                    if (responseCode != 200) {
                        dgngVar.O(dgib.MSG_HTTP_RESPONSE, responseCode, i, httpURLConnectionB);
                    } else if (dgngVar.ab()) {
                        d(((dfmm) this.j.b()).a() ? dggo.a(dggnVar).a : this.g.f(), httpURLConnectionB);
                        InputStream inputStream = httpURLConnectionB.getInputStream();
                        try {
                            this.h.a(this.f.a(inputStream), ckjaVar.b(), str, deyoVar22, dgngVar.h);
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            if (httpURLConnectionB != null) {
                                httpURLConnectionB.disconnect();
                            }
                        } finally {
                        }
                    } else {
                        responseCode = 200;
                        dgngVar.O(dgib.MSG_HTTP_RESPONSE, responseCode, i, httpURLConnectionB);
                    }
                } catch (Throwable th6) {
                    TrafficStats.clearThreadStatsTag();
                    throw th6;
                }
            } catch (SocketTimeoutException e4) {
                dhja.i(e4, "Timed out while connecting to server", new Object[0]);
                f(context, ckjaVar, 2, Integer.toString(i), str, dggnVar);
                e(null, dgngVar, dgib.MSG_SOCKET_TIMEOUT_EXCEPTION, i);
            } catch (IOException e5) {
                e = e5;
                dhja.i(e, "Get HTTP error while connecting with retry", new Object[0]);
                f(context, ckjaVar, 3, Integer.toString(i), str, dggnVar);
                e(null, dgngVar, dgib.MSG_HTTP_IO_EXCEPTION, i);
            }
        } catch (dgqu e6) {
            e = e6;
            dhja.i(e, "Get HTTP error while connecting with retry", new Object[0]);
            f(context, ckjaVar, 3, Integer.toString(i), str, dggnVar);
            e(null, dgngVar, dgib.MSG_HTTP_IO_EXCEPTION, i);
            TrafficStats.clearThreadStatsTag();
            return Optional.ofNullable(httpURLConnectionB);
        } catch (dhhd e7) {
            e = e7;
            dhja.i(e, "Get HTTP error while connecting with retry", new Object[0]);
            f(context, ckjaVar, 3, Integer.toString(i), str, dggnVar);
            e(null, dgngVar, dgib.MSG_HTTP_IO_EXCEPTION, i);
            TrafficStats.clearThreadStatsTag();
            return Optional.ofNullable(httpURLConnectionB);
        }
        TrafficStats.clearThreadStatsTag();
        return Optional.ofNullable(httpURLConnectionB);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void d(String str, HttpURLConnection httpURLConnection) {
        cqaz.l(httpURLConnection);
        ArrayList arrayList = new ArrayList();
        Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
        ArrayList<String> arrayList2 = new ArrayList();
        if (headerFields != null) {
            for (Map.Entry<String, List<String>> entry : headerFields.entrySet()) {
                String key = entry.getKey();
                List<String> value = entry.getValue();
                if (value != null && ("Set-Cookie".equals(key) || "Set-Cookie2".equals(key))) {
                    arrayList2.addAll(value);
                }
            }
        }
        ArrayList<HttpCookie> arrayList3 = new ArrayList();
        for (String str2 : arrayList2) {
            if (!TextUtils.isEmpty(str2)) {
                try {
                    arrayList3.addAll(HttpCookie.parse(str2));
                } catch (IllegalArgumentException unused) {
                    dhja.q("Error parsing a cookie header '%s'", str2);
                }
            }
        }
        for (HttpCookie httpCookie : arrayList3) {
            dhja.o("Found [%s] cookie [%s]", httpCookie.getName(), dhiz.GENERIC.c(httpCookie.getValue()));
            if (httpCookie.getDiscard() || httpCookie.hasExpired()) {
                dhja.o("Ignore discarded, expired or empty name cookie", new Object[0]);
            } else {
                arrayList.add(new dgif(httpCookie));
            }
        }
        if (arrayList.isEmpty()) {
            dhja.q("Couldn't find cookies", new Object[0]);
        }
        ((dgsz) this.i.b()).s(str, arrayList);
    }
}
