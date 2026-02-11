package defpackage;

import android.net.TrafficStats;
import android.os.Process;
import android.os.SystemClock;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import java.util.concurrent.BlockingQueue;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class qzi extends Thread {
    public volatile boolean a = false;
    private final BlockingQueue b;
    private final qyz c;
    private final qzg d;
    private final rad e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public qzi(BlockingQueue blockingQueue, rad radVar, qyz qyzVar, qzg qzgVar) {
        this.b = blockingQueue;
        this.e = radVar;
        this.c = qyzVar;
        this.d = qzgVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r3v18, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r3v4, resolved type: boolean */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:132:0x028a A[Catch: Exception -> 0x0404, all -> 0x0406, qzx -> 0x042b, TryCatch #12 {qzx -> 0x042b, blocks: (B:3:0x0013, B:5:0x001e, B:6:0x0028, B:7:0x0033, B:9:0x0036, B:11:0x003a, B:19:0x0068, B:44:0x0111, B:45:0x0114, B:47:0x011c, B:49:0x0123, B:120:0x026c, B:122:0x0275, B:123:0x0277, B:127:0x027d, B:131:0x0289, B:132:0x028a, B:134:0x0299, B:135:0x02a5, B:136:0x02af, B:140:0x02b5, B:142:0x02b9, B:145:0x02c4, B:146:0x02c6, B:150:0x02d2, B:152:0x02d6, B:153:0x02eb, B:154:0x02ef, B:156:0x02f5, B:160:0x0303, B:161:0x0304, B:165:0x030b, B:50:0x012c, B:52:0x0139, B:53:0x013d, B:55:0x0143, B:56:0x014f, B:58:0x0158, B:60:0x015e, B:61:0x0164, B:63:0x016a, B:65:0x0178, B:74:0x01bc, B:66:0x017c, B:68:0x0184, B:69:0x018e, B:71:0x0194, B:73:0x01a4, B:75:0x01c8, B:79:0x01cf, B:86:0x01ec, B:89:0x01f7, B:101:0x0217, B:118:0x0263, B:166:0x030c, B:167:0x0311, B:108:0x022c, B:110:0x0234, B:112:0x023c, B:114:0x024b, B:191:0x033d, B:193:0x0341, B:215:0x03a3, B:218:0x03bd, B:222:0x03d7, B:223:0x03eb, B:195:0x034e, B:198:0x0354, B:200:0x036a, B:209:0x0387, B:210:0x038c, B:211:0x038d, B:212:0x0392, B:213:0x0393, B:214:0x039b, B:224:0x03ec, B:225:0x03f1, B:226:0x03f2, B:227:0x0403, B:88:0x01f0, B:95:0x0203, B:98:0x020e, B:99:0x0214, B:97:0x0207, B:100:0x0215, B:184:0x0332, B:185:0x0335, B:12:0x003d, B:14:0x0046, B:15:0x004b, B:17:0x0053), top: B:250:0x0013, outer: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0341 A[Catch: Exception -> 0x0404, all -> 0x0406, qzx -> 0x042b, TryCatch #12 {qzx -> 0x042b, blocks: (B:3:0x0013, B:5:0x001e, B:6:0x0028, B:7:0x0033, B:9:0x0036, B:11:0x003a, B:19:0x0068, B:44:0x0111, B:45:0x0114, B:47:0x011c, B:49:0x0123, B:120:0x026c, B:122:0x0275, B:123:0x0277, B:127:0x027d, B:131:0x0289, B:132:0x028a, B:134:0x0299, B:135:0x02a5, B:136:0x02af, B:140:0x02b5, B:142:0x02b9, B:145:0x02c4, B:146:0x02c6, B:150:0x02d2, B:152:0x02d6, B:153:0x02eb, B:154:0x02ef, B:156:0x02f5, B:160:0x0303, B:161:0x0304, B:165:0x030b, B:50:0x012c, B:52:0x0139, B:53:0x013d, B:55:0x0143, B:56:0x014f, B:58:0x0158, B:60:0x015e, B:61:0x0164, B:63:0x016a, B:65:0x0178, B:74:0x01bc, B:66:0x017c, B:68:0x0184, B:69:0x018e, B:71:0x0194, B:73:0x01a4, B:75:0x01c8, B:79:0x01cf, B:86:0x01ec, B:89:0x01f7, B:101:0x0217, B:118:0x0263, B:166:0x030c, B:167:0x0311, B:108:0x022c, B:110:0x0234, B:112:0x023c, B:114:0x024b, B:191:0x033d, B:193:0x0341, B:215:0x03a3, B:218:0x03bd, B:222:0x03d7, B:223:0x03eb, B:195:0x034e, B:198:0x0354, B:200:0x036a, B:209:0x0387, B:210:0x038c, B:211:0x038d, B:212:0x0392, B:213:0x0393, B:214:0x039b, B:224:0x03ec, B:225:0x03f1, B:226:0x03f2, B:227:0x0403, B:88:0x01f0, B:95:0x0203, B:98:0x020e, B:99:0x0214, B:97:0x0207, B:100:0x0215, B:184:0x0332, B:185:0x0335, B:12:0x003d, B:14:0x0046, B:15:0x004b, B:17:0x0053), top: B:250:0x0013, outer: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:195:0x034e A[Catch: Exception -> 0x0404, all -> 0x0406, qzx -> 0x042b, TryCatch #12 {qzx -> 0x042b, blocks: (B:3:0x0013, B:5:0x001e, B:6:0x0028, B:7:0x0033, B:9:0x0036, B:11:0x003a, B:19:0x0068, B:44:0x0111, B:45:0x0114, B:47:0x011c, B:49:0x0123, B:120:0x026c, B:122:0x0275, B:123:0x0277, B:127:0x027d, B:131:0x0289, B:132:0x028a, B:134:0x0299, B:135:0x02a5, B:136:0x02af, B:140:0x02b5, B:142:0x02b9, B:145:0x02c4, B:146:0x02c6, B:150:0x02d2, B:152:0x02d6, B:153:0x02eb, B:154:0x02ef, B:156:0x02f5, B:160:0x0303, B:161:0x0304, B:165:0x030b, B:50:0x012c, B:52:0x0139, B:53:0x013d, B:55:0x0143, B:56:0x014f, B:58:0x0158, B:60:0x015e, B:61:0x0164, B:63:0x016a, B:65:0x0178, B:74:0x01bc, B:66:0x017c, B:68:0x0184, B:69:0x018e, B:71:0x0194, B:73:0x01a4, B:75:0x01c8, B:79:0x01cf, B:86:0x01ec, B:89:0x01f7, B:101:0x0217, B:118:0x0263, B:166:0x030c, B:167:0x0311, B:108:0x022c, B:110:0x0234, B:112:0x023c, B:114:0x024b, B:191:0x033d, B:193:0x0341, B:215:0x03a3, B:218:0x03bd, B:222:0x03d7, B:223:0x03eb, B:195:0x034e, B:198:0x0354, B:200:0x036a, B:209:0x0387, B:210:0x038c, B:211:0x038d, B:212:0x0392, B:213:0x0393, B:214:0x039b, B:224:0x03ec, B:225:0x03f1, B:226:0x03f2, B:227:0x0403, B:88:0x01f0, B:95:0x0203, B:98:0x020e, B:99:0x0214, B:97:0x0207, B:100:0x0215, B:184:0x0332, B:185:0x0335, B:12:0x003d, B:14:0x0046, B:15:0x004b, B:17:0x0053), top: B:250:0x0013, outer: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:218:0x03bd A[Catch: Exception -> 0x0404, all -> 0x0406, qzx -> 0x042b, TRY_ENTER, TRY_LEAVE, TryCatch #12 {qzx -> 0x042b, blocks: (B:3:0x0013, B:5:0x001e, B:6:0x0028, B:7:0x0033, B:9:0x0036, B:11:0x003a, B:19:0x0068, B:44:0x0111, B:45:0x0114, B:47:0x011c, B:49:0x0123, B:120:0x026c, B:122:0x0275, B:123:0x0277, B:127:0x027d, B:131:0x0289, B:132:0x028a, B:134:0x0299, B:135:0x02a5, B:136:0x02af, B:140:0x02b5, B:142:0x02b9, B:145:0x02c4, B:146:0x02c6, B:150:0x02d2, B:152:0x02d6, B:153:0x02eb, B:154:0x02ef, B:156:0x02f5, B:160:0x0303, B:161:0x0304, B:165:0x030b, B:50:0x012c, B:52:0x0139, B:53:0x013d, B:55:0x0143, B:56:0x014f, B:58:0x0158, B:60:0x015e, B:61:0x0164, B:63:0x016a, B:65:0x0178, B:74:0x01bc, B:66:0x017c, B:68:0x0184, B:69:0x018e, B:71:0x0194, B:73:0x01a4, B:75:0x01c8, B:79:0x01cf, B:86:0x01ec, B:89:0x01f7, B:101:0x0217, B:118:0x0263, B:166:0x030c, B:167:0x0311, B:108:0x022c, B:110:0x0234, B:112:0x023c, B:114:0x024b, B:191:0x033d, B:193:0x0341, B:215:0x03a3, B:218:0x03bd, B:222:0x03d7, B:223:0x03eb, B:195:0x034e, B:198:0x0354, B:200:0x036a, B:209:0x0387, B:210:0x038c, B:211:0x038d, B:212:0x0392, B:213:0x0393, B:214:0x039b, B:224:0x03ec, B:225:0x03f1, B:226:0x03f2, B:227:0x0403, B:88:0x01f0, B:95:0x0203, B:98:0x020e, B:99:0x0214, B:97:0x0207, B:100:0x0215, B:184:0x0332, B:185:0x0335, B:12:0x003d, B:14:0x0046, B:15:0x004b, B:17:0x0053), top: B:250:0x0013, outer: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0332 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:282:0x03d5 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void a() {
        int i;
        byte[] bArr;
        rak rakVar;
        String str;
        Throwable qzjVar;
        String str2;
        qzd qzdVar;
        int iA;
        int i2;
        Map map;
        boolean z;
        rak rakVar2;
        int i3;
        int i4;
        List listA;
        qzk qzkVar;
        rab rabVar;
        List list;
        boolean z2;
        byte[] bArr2;
        byte[] bArrB;
        qzo qzoVar = (qzo) this.b.take();
        SystemClock.elapsedRealtime();
        qzoVar.m();
        boolean z3 = 1;
        try {
            try {
                try {
                    qzoVar.d("network-queue-take");
                    if (qzoVar.j()) {
                        qzoVar.g("network-discard-cancelled");
                        qzoVar.i();
                    } else {
                        TrafficStats.setThreadStatsTag(qzoVar.c);
                        rad radVar = this.e;
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        while (true) {
                            List list2 = Collections.EMPTY_LIST;
                            try {
                                qyy qyyVar = qzoVar.j;
                                if (qyyVar == null) {
                                    map = Collections.EMPTY_MAP;
                                } else {
                                    HashMap map2 = new HashMap();
                                    String str3 = qyyVar.b;
                                    if (str3 != null) {
                                        map2.put("If-None-Match", str3);
                                    }
                                    long j = qyyVar.d;
                                    if (j > 0) {
                                        map2.put("If-Modified-Since", raj.c("EEE, dd MMM yyyy HH:mm:ss 'GMT'").format(new Date(j)));
                                    }
                                    map = map2;
                                }
                                rac racVar = radVar.a;
                                HashMap map3 = new HashMap();
                                map3.putAll(map);
                                map3.putAll(qzoVar.c());
                                URL url = new URL(qzoVar.b);
                                HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
                                httpURLConnection.setInstanceFollowRedirects(HttpURLConnection.getFollowRedirects());
                                int iA2 = qzoVar.a();
                                httpURLConnection.setConnectTimeout(iA2);
                                httpURLConnection.setReadTimeout(iA2);
                                httpURLConnection.setUseCaches(false);
                                httpURLConnection.setDoInput(z3);
                                "https".equals(url.getProtocol());
                                try {
                                    for (String str4 : map3.keySet()) {
                                        httpURLConnection.setRequestProperty(str4, (String) map3.get(str4));
                                    }
                                    httpURLConnection.setRequestMethod("GET");
                                    int responseCode = httpURLConnection.getResponseCode();
                                    if (responseCode != -1) {
                                        if ((responseCode >= 100 && responseCode < 200) || responseCode == 204 || responseCode == 304) {
                                            i3 = 2;
                                            rakVar2 = new rak(responseCode, ram.a(httpURLConnection.getHeaderFields()), -1, null);
                                            httpURLConnection.disconnect();
                                        } else {
                                            try {
                                                i3 = 2;
                                                try {
                                                    rakVar2 = new rak(responseCode, ram.a(httpURLConnection.getHeaderFields()), httpURLConnection.getContentLength(), new ral(httpURLConnection));
                                                } catch (Throwable th) {
                                                    th = th;
                                                    i = z3 ? 1 : 0;
                                                    z = z3;
                                                    if (!z) {
                                                    }
                                                    throw th;
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                            }
                                        }
                                        try {
                                            i4 = rakVar2.a;
                                            listA = rakVar2.a();
                                            if (i4 == 304) {
                                                SystemClock.elapsedRealtime();
                                                qyy qyyVar2 = qzoVar.j;
                                                if (qyyVar2 == null) {
                                                    qzkVar = new qzk(304, null, z3, listA);
                                                    i = z3 ? 1 : 0;
                                                } else {
                                                    TreeSet treeSet = new TreeSet(String.CASE_INSENSITIVE_ORDER);
                                                    if (!listA.isEmpty()) {
                                                        Iterator it = listA.iterator();
                                                        while (it.hasNext()) {
                                                            treeSet.add(((qzh) it.next()).a);
                                                        }
                                                    }
                                                    ArrayList arrayList = new ArrayList(listA);
                                                    List list3 = qyyVar2.h;
                                                    if (list3 != null) {
                                                        if (!list3.isEmpty()) {
                                                            for (qzh qzhVar : qyyVar2.h) {
                                                                if (!treeSet.contains(qzhVar.a)) {
                                                                    arrayList.add(qzhVar);
                                                                }
                                                            }
                                                        }
                                                    } else if (!qyyVar2.g.isEmpty()) {
                                                        for (Map.Entry entry : qyyVar2.g.entrySet()) {
                                                            if (!treeSet.contains(entry.getKey())) {
                                                                arrayList.add(new qzh((String) entry.getKey(), (String) entry.getValue()));
                                                            }
                                                        }
                                                    }
                                                    qzk qzkVar2 = new qzk(304, qyyVar2.a, z3, arrayList);
                                                    i = z3 ? 1 : 0;
                                                    qzkVar = qzkVar2;
                                                }
                                            } else {
                                                InputStream inputStream = rakVar2.c;
                                                if (inputStream == null) {
                                                    inputStream = null;
                                                }
                                                if (inputStream != null) {
                                                    int i5 = rakVar2.b;
                                                    raf rafVar = radVar.b;
                                                    raq raqVar = new raq(rafVar, i5);
                                                    try {
                                                        bArrB = rafVar.b(1024);
                                                        while (true) {
                                                            try {
                                                                int i6 = inputStream.read(bArrB);
                                                                if (i6 == -1) {
                                                                    break;
                                                                } else {
                                                                    raqVar.write(bArrB, 0, i6);
                                                                }
                                                            } catch (Throwable th3) {
                                                                th = th3;
                                                                try {
                                                                    inputStream.close();
                                                                } catch (IOException unused) {
                                                                    raa.d("Error occurred when closing InputStream", new Object[0]);
                                                                }
                                                                rafVar.a(bArrB);
                                                                raqVar.close();
                                                                throw th;
                                                            }
                                                        }
                                                        byte[] byteArray = raqVar.toByteArray();
                                                        try {
                                                            inputStream.close();
                                                        } catch (IOException unused2) {
                                                            raa.d("Error occurred when closing InputStream", new Object[0]);
                                                        }
                                                        rafVar.a(bArrB);
                                                        raqVar.close();
                                                        bArr2 = byteArray;
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                        bArrB = null;
                                                    }
                                                } else {
                                                    bArr2 = new byte[0];
                                                }
                                                try {
                                                    long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                                                    if (!raa.b && jElapsedRealtime2 <= 3000) {
                                                        i = z3 ? 1 : 0;
                                                        break;
                                                    }
                                                    Long lValueOf = Long.valueOf(jElapsedRealtime2);
                                                    String strValueOf = bArr2 != null ? Integer.valueOf(bArr2.length) : "null";
                                                    Integer numValueOf = Integer.valueOf(i4);
                                                    Integer numValueOf2 = Integer.valueOf(qzoVar.k.b);
                                                    i = z3 ? 1 : 0;
                                                    try {
                                                        Object[] objArr = new Object[5];
                                                        objArr[0] = qzoVar;
                                                        objArr[i] = lValueOf;
                                                        objArr[i3] = strValueOf;
                                                        objArr[3] = numValueOf;
                                                        objArr[4] = numValueOf2;
                                                        raa.a("HTTP response for request=<%s> [lifetime=%d], [size=%s], [rc=%d], [retryCount=%s]", objArr);
                                                        break;
                                                    } catch (IOException e) {
                                                        e = e;
                                                        bArr = bArr2;
                                                        rakVar = rakVar2;
                                                        try {
                                                            if (!(e instanceof SocketTimeoutException)) {
                                                            }
                                                            Throwable th5 = qzjVar;
                                                            str2 = str;
                                                            qzdVar = qzoVar.k;
                                                            iA = qzoVar.a();
                                                            try {
                                                                i2 = qzdVar.b + 1;
                                                                qzdVar.b = i2;
                                                                int i7 = qzdVar.a;
                                                                qzdVar.a = i7 + ((int) (i7 * qzdVar.d));
                                                                if (i2 <= qzdVar.c) {
                                                                }
                                                            } catch (qzx e2) {
                                                                Integer numValueOf3 = Integer.valueOf(iA);
                                                                Object[] objArr2 = new Object[2];
                                                                objArr2[0] = str2;
                                                                objArr2[i] = numValueOf3;
                                                                qzoVar.d(String.format("%s-timeout-giveup [timeout=%s]", objArr2));
                                                                throw e2;
                                                            }
                                                        } catch (Exception e3) {
                                                            e = e3;
                                                            Object[] objArr3 = new Object[i];
                                                            objArr3[0] = e.toString();
                                                            raa.c(e, "Unhandled exception %s", objArr3);
                                                            qzx qzxVar = new qzx(e);
                                                            SystemClock.elapsedRealtime();
                                                            this.d.a(qzoVar, qzxVar);
                                                            qzoVar.i();
                                                        }
                                                    }
                                                } catch (IOException e4) {
                                                    e = e4;
                                                    i = z3 ? 1 : 0;
                                                }
                                            }
                                        } catch (IOException e5) {
                                            e = e5;
                                            i = z3 ? 1 : 0;
                                            rakVar = rakVar2;
                                            bArr = null;
                                        }
                                    } else {
                                        i = z3 ? 1 : 0;
                                        try {
                                            throw new IOException("Could not retrieve response code from HttpUrlConnection.");
                                        } catch (Throwable th6) {
                                            th = th6;
                                            z = false;
                                            if (!z) {
                                                try {
                                                    httpURLConnection.disconnect();
                                                } catch (IOException e6) {
                                                    e = e6;
                                                    bArr = null;
                                                    rakVar = null;
                                                    if (!(e instanceof SocketTimeoutException)) {
                                                        str = "socket";
                                                        qzjVar = new qzw();
                                                    } else {
                                                        if (e instanceof MalformedURLException) {
                                                            throw new RuntimeException("Bad URL ".concat(String.valueOf(qzoVar.b)), e);
                                                        }
                                                        if (rakVar == null) {
                                                            throw new qzl(e);
                                                        }
                                                        int i8 = rakVar.a;
                                                        Integer numValueOf4 = Integer.valueOf(i8);
                                                        String str5 = qzoVar.b;
                                                        Object[] objArr4 = new Object[2];
                                                        objArr4[0] = numValueOf4;
                                                        objArr4[i] = str5;
                                                        raa.b("Unexpected response code %d for %s", objArr4);
                                                        if (bArr != null) {
                                                            List listA2 = rakVar.a();
                                                            SystemClock.elapsedRealtime();
                                                            qzk qzkVar3 = new qzk(i8, bArr, false, listA2);
                                                            if (i8 != 401 && i8 != 403) {
                                                                if (i8 >= 400 && i8 <= 499) {
                                                                    throw new qzc(qzkVar3);
                                                                }
                                                                throw new qzv(qzkVar3);
                                                            }
                                                            str = "auth";
                                                            qzjVar = new qyx(qzkVar3);
                                                        } else {
                                                            str = "network";
                                                            qzjVar = new qzj();
                                                        }
                                                    }
                                                    Throwable th52 = qzjVar;
                                                    str2 = str;
                                                    qzdVar = qzoVar.k;
                                                    iA = qzoVar.a();
                                                    i2 = qzdVar.b + 1;
                                                    qzdVar.b = i2;
                                                    int i72 = qzdVar.a;
                                                    qzdVar.a = i72 + ((int) (i72 * qzdVar.d));
                                                    if (i2 <= qzdVar.c) {
                                                        throw th52;
                                                    }
                                                    Integer numValueOf5 = Integer.valueOf(iA);
                                                    Object[] objArr5 = new Object[2];
                                                    objArr5[0] = str2;
                                                    objArr5[i] = numValueOf5;
                                                    qzoVar.d(String.format("%s-retry [timeout=%s]", objArr5));
                                                    z3 = i;
                                                }
                                            }
                                            throw th;
                                        }
                                    }
                                } catch (Throwable th7) {
                                    th = th7;
                                    i = z3 ? 1 : 0;
                                }
                            } catch (IOException e7) {
                                e = e7;
                                i = z3 ? 1 : 0;
                            }
                            z3 = i;
                        }
                        if (i4 < 200 || i4 > 299) {
                            throw new IOException();
                        }
                        SystemClock.elapsedRealtime();
                        qzkVar = new qzk(i4, bArr2, false, listA);
                        qzoVar.d("network-http-complete");
                        if (qzkVar.e) {
                            synchronized (qzoVar.d) {
                                z2 = qzoVar.i;
                            }
                            if (z2) {
                                qzoVar.g("not-modified");
                                qzoVar.i();
                            } else {
                                qzu qzuVarB = qzoVar.b(qzkVar);
                                qzoVar.d("network-parse-complete");
                                boolean z4 = qzoVar.h;
                                qyy qyyVar3 = qzuVarB.b;
                                if (qyyVar3 != null) {
                                    this.c.c(qzoVar.b, qyyVar3);
                                    qzoVar.d("network-cache-written");
                                }
                                qzoVar.h();
                                this.d.b(qzoVar, qzuVarB);
                                synchronized (qzoVar.d) {
                                    rabVar = qzoVar.l;
                                }
                                if (rabVar != null) {
                                    qyy qyyVar4 = qzuVarB.b;
                                    if (qyyVar4 == null || qyyVar4.a(System.currentTimeMillis())) {
                                        rabVar.a(qzoVar);
                                    } else {
                                        String str6 = qzoVar.b;
                                        synchronized (rabVar) {
                                            list = (List) rabVar.a.remove(str6);
                                        }
                                        if (list != null) {
                                            if (raa.b) {
                                                Object[] objArr6 = new Object[i3];
                                                objArr6[0] = Integer.valueOf(list.size());
                                                objArr6[i] = str6;
                                                raa.d("Releasing %d waiting requests for cacheKey=%s.", objArr6);
                                            }
                                            Iterator it2 = list.iterator();
                                            while (it2.hasNext()) {
                                                rabVar.b.b((qzo) it2.next(), qzuVarB);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                } finally {
                    qzoVar.m();
                }
            } catch (qzx e8) {
                SystemClock.elapsedRealtime();
                this.d.a(qzoVar, e8);
                qzoVar.i();
            }
        } catch (Exception e9) {
            e = e9;
            i = 1;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() throws SecurityException, IllegalArgumentException {
        Process.setThreadPriority(10);
        while (true) {
            try {
                a();
            } catch (InterruptedException unused) {
                if (this.a) {
                    Thread.currentThread().interrupt();
                    return;
                }
                raa.b("Ignoring spurious interrupt of NetworkDispatcher thread; use quit() to terminate it", new Object[0]);
            }
        }
    }
}
