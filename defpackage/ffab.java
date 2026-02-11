package defpackage;

import androidx.car.app.model.Alert;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.net.UnknownServiceException;
import java.security.MessageDigest;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class ffab implements feyr {
    public static final ffab a = new ffab();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private ffab() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:186:0x0444 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:291:0x06f6 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:426:0x0978 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:476:0x0a5d */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0226, code lost:
    
        throw new java.net.SocketException("No route to " + r14 + ":" + r9 + "; port is out of range");
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x0430, code lost:
    
        r28 = r7;
        r33 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:293:0x06fb, code lost:
    
        r0 = r4.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:294:0x0701, code lost:
    
        if (r0.a() == false) goto L300;
     */
    /* JADX WARN: Code restructure failed: missing block: B:296:0x0705, code lost:
    
        if (r4.b == null) goto L592;
     */
    /* JADX WARN: Code restructure failed: missing block: B:299:0x0714, code lost:
    
        throw new defpackage.ffaq(new java.net.ProtocolException("Too many tunnel connections attempted: 21"));
     */
    /* JADX WARN: Code restructure failed: missing block: B:300:0x0715, code lost:
    
        r4.m = java.lang.System.nanoTime();
     */
    /* JADX WARN: Code restructure failed: missing block: B:302:0x071c, code lost:
    
        r10.n = null;
        r10.a.z.a(r0);
        r3 = r27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:303:0x072e, code lost:
    
        if (r3.a(r15, r10, r33, true) == false) goto L307;
     */
    /* JADX WARN: Code restructure failed: missing block: B:304:0x0730, code lost:
    
        r11 = r10.g;
        r11.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:305:0x0735, code lost:
    
        r5 = r26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:306:0x0739, code lost:
    
        r5.i = r25;
        defpackage.fezr.s(r4.a());
        r29 = r29;
        r32 = r32;
        r35 = r35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:307:0x0743, code lost:
    
        r5 = r26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:308:0x0745, code lost:
    
        monitor-enter(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:309:0x0746, code lost:
    
        r0 = defpackage.fezr.a;
        r3.d.add(r4);
        r3.b.f(r3.c);
        r10.i(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:310:0x0757, code lost:
    
        monitor-exit(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:311:0x0758, code lost:
    
        r11 = r4;
        r29 = r29;
        r32 = r32;
        r35 = r35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:333:0x07a7, code lost:
    
        r0 = r11.c;
        r0.getClass();
        r1 = r11.g;
        r1.getClass();
        r3 = r11.h;
        r3.getClass();
        r4 = r11.f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:334:0x07b8, code lost:
    
        if (r4 == null) goto L336;
     */
    /* JADX WARN: Code restructure failed: missing block: B:335:0x07ba, code lost:
    
        r7 = r44;
        r0 = new defpackage.ffcm(r20, r11, r7, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:336:0x07c4, code lost:
    
        r7 = r44;
        r4 = r7.e;
        r0.setSoTimeout(r4);
        r1.a().n(r4, java.util.concurrent.TimeUnit.MILLISECONDS);
        r3.a().n(r7.f, java.util.concurrent.TimeUnit.MILLISECONDS);
        r0 = new defpackage.ffbn(r20, r11, r1, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:337:0x07e8, code lost:
    
        r1 = new defpackage.ffae(r2, r5, r0);
        r2.h = r1;
        r2.m = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:338:0x07f1, code lost:
    
        monitor-enter(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:340:0x07f3, code lost:
    
        r2.i = true;
        r2.j = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:341:0x07f7, code lost:
    
        monitor-exit(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:343:0x07fa, code lost:
    
        if (r2.l != false) goto L346;
     */
    /* JADX WARN: Code restructure failed: missing block: B:345:0x080a, code lost:
    
        return defpackage.ffba.c(r7, 0, r1, null, 61).b(r7.c);
     */
    /* JADX WARN: Code restructure failed: missing block: B:347:0x0812, code lost:
    
        throw new java.io.IOException("Canceled");
     */
    /* JADX WARN: Code restructure failed: missing block: B:371:0x0853, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:372:0x0854, code lost:
    
        r5 = r26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:373:0x0858, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:374:0x0859, code lost:
    
        r5 = r26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:395:0x08c5, code lost:
    
        r30 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:396:0x08d8, code lost:
    
        r13 = r1.getEnabledProtocols();
        r13.getClass();
        r13 = java.util.Arrays.toString(r13);
        r13.getClass();
        r9 = new java.lang.StringBuilder();
     */
    /* JADX WARN: Code restructure failed: missing block: B:397:0x08ed, code lost:
    
        r20 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:398:0x08ef, code lost:
    
        r9.append("Unable to find acceptable protocols. isFallback=");
        r9.append(r0);
        r9.append(", modes=");
     */
    /* JADX WARN: Code restructure failed: missing block: B:400:0x08fe, code lost:
    
        r9.append(r30);
        r9.append(", supported protocols=");
        r9.append(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:401:0x0910, code lost:
    
        throw new java.net.UnknownServiceException(r9.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:402:0x0911, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:404:0x0913, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:406:0x0915, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:425:0x0977, code lost:
    
        throw new java.io.IOException("TLS tunnel buffered too many bytes!");
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0294 A[Catch: all -> 0x0a5f, TryCatch #39 {all -> 0x0a5f, blocks: (B:124:0x0290, B:126:0x0294, B:128:0x029e, B:130:0x02a6, B:140:0x02e7, B:142:0x02ed, B:145:0x0302, B:147:0x0309, B:133:0x02b5, B:134:0x02c7, B:135:0x02c8, B:136:0x02d4, B:137:0x02d5), top: B:568:0x0290 }] */
    /* JADX WARN: Removed duplicated region for block: B:356:0x0824 A[Catch: IOException -> 0x0a80, ffaq -> 0x0a82, TryCatch #39 {ffaq -> 0x0a82, IOException -> 0x0a80, blocks: (B:312:0x0759, B:314:0x0774, B:316:0x077a, B:318:0x0780, B:321:0x0788, B:323:0x078c, B:333:0x07a7, B:335:0x07ba, B:336:0x07c4, B:324:0x0791, B:327:0x0795, B:331:0x07a1, B:352:0x0817, B:353:0x0818, B:354:0x0819, B:356:0x0824, B:358:0x0828, B:360:0x082e, B:362:0x0832, B:365:0x0839, B:366:0x0840, B:306:0x0739, B:308:0x0745, B:310:0x0757, B:369:0x0851, B:370:0x0852, B:480:0x0a61, B:481:0x0a66, B:482:0x0a67, B:483:0x0a6f, B:484:0x0a70, B:485:0x0a76, B:486:0x0a77, B:487:0x0a7f), top: B:570:0x0774 }] */
    /* JADX WARN: Removed duplicated region for block: B:418:0x0950 A[Catch: IOException -> 0x0956, all -> 0x0a5d, TRY_ENTER, TryCatch #21 {IOException -> 0x0956, blocks: (B:418:0x0950, B:422:0x095b, B:423:0x095e, B:424:0x095f, B:425:0x0977), top: B:541:0x02eb }] */
    /* JADX WARN: Removed duplicated region for block: B:422:0x095b A[Catch: IOException -> 0x0956, all -> 0x0a5d, TryCatch #21 {IOException -> 0x0956, blocks: (B:418:0x0950, B:422:0x095b, B:423:0x095e, B:424:0x095f, B:425:0x0977), top: B:541:0x02eb }] */
    /* JADX WARN: Removed duplicated region for block: B:448:0x09e5 A[Catch: all -> 0x0a5d, TryCatch #37 {all -> 0x0a5d, blocks: (B:446:0x09e1, B:448:0x09e5, B:449:0x09e8, B:451:0x09ec, B:452:0x09ef, B:454:0x0a03, B:458:0x0a16, B:460:0x0a1a, B:462:0x0a1e, B:464:0x0a22, B:466:0x0a2a, B:468:0x0a2e, B:471:0x0a45, B:455:0x0a09, B:418:0x0950, B:422:0x095b, B:423:0x095e, B:424:0x095f, B:425:0x0977, B:472:0x0a46, B:473:0x0a53, B:474:0x0a54, B:475:0x0a5c), top: B:566:0x09e1 }] */
    /* JADX WARN: Removed duplicated region for block: B:451:0x09ec A[Catch: all -> 0x0a5d, TryCatch #37 {all -> 0x0a5d, blocks: (B:446:0x09e1, B:448:0x09e5, B:449:0x09e8, B:451:0x09ec, B:452:0x09ef, B:454:0x0a03, B:458:0x0a16, B:460:0x0a1a, B:462:0x0a1e, B:464:0x0a22, B:466:0x0a2a, B:468:0x0a2e, B:471:0x0a45, B:455:0x0a09, B:418:0x0950, B:422:0x095b, B:423:0x095e, B:424:0x095f, B:425:0x0977, B:472:0x0a46, B:473:0x0a53, B:474:0x0a54, B:475:0x0a5c), top: B:566:0x09e1 }] */
    /* JADX WARN: Removed duplicated region for block: B:454:0x0a03 A[Catch: all -> 0x0a5d, TryCatch #37 {all -> 0x0a5d, blocks: (B:446:0x09e1, B:448:0x09e5, B:449:0x09e8, B:451:0x09ec, B:452:0x09ef, B:454:0x0a03, B:458:0x0a16, B:460:0x0a1a, B:462:0x0a1e, B:464:0x0a22, B:466:0x0a2a, B:468:0x0a2e, B:471:0x0a45, B:455:0x0a09, B:418:0x0950, B:422:0x095b, B:423:0x095e, B:424:0x095f, B:425:0x0977, B:472:0x0a46, B:473:0x0a53, B:474:0x0a54, B:475:0x0a5c), top: B:566:0x09e1 }] */
    /* JADX WARN: Removed duplicated region for block: B:455:0x0a09 A[Catch: all -> 0x0a5d, TryCatch #37 {all -> 0x0a5d, blocks: (B:446:0x09e1, B:448:0x09e5, B:449:0x09e8, B:451:0x09ec, B:452:0x09ef, B:454:0x0a03, B:458:0x0a16, B:460:0x0a1a, B:462:0x0a1e, B:464:0x0a22, B:466:0x0a2a, B:468:0x0a2e, B:471:0x0a45, B:455:0x0a09, B:418:0x0950, B:422:0x095b, B:423:0x095e, B:424:0x095f, B:425:0x0977, B:472:0x0a46, B:473:0x0a53, B:474:0x0a54, B:475:0x0a5c), top: B:566:0x09e1 }] */
    /* JADX WARN: Removed duplicated region for block: B:457:0x0a14  */
    /* JADX WARN: Removed duplicated region for block: B:570:0x0774 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:582:0x0a54 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:597:0x0a45 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:604:0x0841 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v0, types: [ffaj] */
    /* JADX WARN: Type inference failed for: r11v1, types: [ffao] */
    /* JADX WARN: Type inference failed for: r11v24, types: [fexe] */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r12v6, types: [ffaq] */
    /* JADX WARN: Type inference failed for: r12v7, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r24v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r29v7 */
    /* JADX WARN: Type inference failed for: r3v29, types: [ffao] */
    /* JADX WARN: Type inference failed for: r4v18, types: [ffam, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v14, types: [int] */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v73 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v51 */
    /* JADX WARN: Type inference failed for: r6v71 */
    /* JADX WARN: Type inference failed for: r6v72 */
    /* JADX WARN: Type inference failed for: r6v73 */
    /* JADX WARN: Type inference failed for: r9v16, types: [fexe] */
    /* JADX WARN: Type inference failed for: r9v17, types: [fexe] */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 11 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    @Override // defpackage.feyr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final fezh a(ffba ffbaVar) throws Throwable {
        ffaf ffafVar;
        feyy feyyVar;
        boolean z;
        boolean z2;
        fezl fezlVarA;
        int i;
        int i2;
        int i3;
        String hostAddress;
        int port;
        List listM;
        ?? ffamVar;
        ffaf ffafVar2;
        fezl fezlVar;
        int i4;
        int i5;
        feyy feyyVar2;
        SSLSocketFactory sSLSocketFactory;
        fezl fezlVar2;
        ffaf ffafVar3;
        int i6;
        int i7;
        feyy feyyVar3;
        ffaf ffafVar4;
        int i8;
        int i9;
        SSLSocketFactory sSLSocketFactory2;
        feyy feyyVar4;
        ?? r6;
        Socket socket;
        Socket socket2;
        ?? ffaqVar;
        feyy feyyVar5;
        fezl fezlVar3;
        ffaf ffafVar5;
        ffaf ffafVar6;
        int i10;
        int i11;
        ffaf ffafVar7;
        SSLSocketFactory sSLSocketFactory3;
        fezl fezlVar4;
        ffaf ffafVar8;
        fezb fezbVarA;
        fezg fezgVar;
        ffaf ffafVar9;
        ffaf ffafVar10;
        int i12;
        int i13;
        String str;
        fffb fffbVar;
        fffa fffaVar;
        int i14;
        int i15;
        feyy feyyVar6;
        ffaf ffafVar11;
        SSLSocketFactory sSLSocketFactory4;
        SSLSocketFactory sSLSocketFactory5;
        SSLSocket sSLSocket;
        SSLSocket sSLSocket2;
        int i16;
        fexu fexuVar;
        boolean z3;
        fezl fezlVar5;
        String[] enabledCipherSuites;
        String[] enabledProtocols;
        String[] strArrZ;
        feyz feyzVar;
        int i17;
        int i18;
        SSLSocketFactory sSLSocketFactory6;
        Socket socket3;
        long j;
        boolean zW;
        ffar ffarVar;
        ffas ffasVar;
        Socket socketG;
        ffaj ffajVar = ffbaVar.a;
        synchronized (ffajVar) {
            if (!ffajVar.k) {
                throw new IllegalStateException("released");
            }
            if (ffajVar.j) {
                throw new IllegalStateException("Check failed.");
            }
            if (ffajVar.i) {
                throw new IllegalStateException("Check failed.");
            }
        }
        ffaf ffafVar12 = ffajVar.f;
        ffafVar12.getClass();
        feyy feyyVar7 = ffajVar.a;
        try {
            int i19 = ffbaVar.d;
            int i20 = ffbaVar.e;
            int i21 = ffbaVar.f;
            boolean z4 = feyyVar7.g;
            boolean zF = fdbq.f(ffbaVar.c.b, "GET");
            int i22 = i19;
            int i23 = i20;
            loop0: while (true) {
                ?? r10 = ffafVar12.c;
                if (r10.l) {
                    throw new IOException("Canceled");
                }
                ffam ffamVar2 = r10.g;
                List list = null;
                if (ffamVar2 != null) {
                    synchronized (ffamVar2) {
                        socketG = (ffamVar2.i || !ffafVar12.b(ffamVar2.a.a.i)) ? r10.g() : null;
                    }
                    if (r10.g != null) {
                        if (socketG != null) {
                            throw new IllegalStateException("Check failed.");
                        }
                        feyyVar = feyyVar7;
                        i = i22 == true ? 1 : 0;
                        i2 = i23 == true ? 1 : 0;
                        i3 = i21;
                        z = z4;
                        z2 = zF;
                        ffafVar = ffafVar12;
                        sSLSocketFactory6 = sSLSocketFactory6;
                        i18 = i;
                        i17 = i2;
                        byte[] bArr = fezr.a;
                        long jNanoTime = System.nanoTime();
                        socket3 = ffamVar2.b;
                        socket3.getClass();
                        Socket socket4 = ffamVar2.c;
                        socket4.getClass();
                        fffb fffbVar2 = ffamVar2.g;
                        fffbVar2.getClass();
                        if (!socket3.isClosed()) {
                            try {
                                if (!socket4.isClosed() && !socket4.isInputShutdown() && !socket4.isOutputShutdown()) {
                                    ffcl ffclVar = ffamVar2.f;
                                    if (ffclVar != null) {
                                        zW = ffclVar.i(jNanoTime);
                                    } else {
                                        synchronized (ffamVar2) {
                                            j = jNanoTime - ffamVar2.m;
                                        }
                                        if (j < 10000000000L || z2) {
                                            break;
                                        }
                                        zW = fezr.w(socket4, fffbVar2);
                                    }
                                    if (zW) {
                                        break;
                                    }
                                }
                            } catch (ffaq e) {
                                e = e;
                                ffafVar.a(e.b);
                                throw e;
                            } catch (IOException e2) {
                                e = e2;
                                ffafVar.a(e);
                                throw new ffaq(e);
                            }
                        }
                        feyy feyyVar8 = feyyVar;
                        ffamVar2.e();
                        if (ffafVar.i != null && (ffarVar = ffafVar.d) != null && !ffarVar.b() && (ffasVar = ffafVar.e) != null && !ffasVar.a()) {
                            throw new IOException("exhausted all routes");
                        }
                        ffafVar12 = ffafVar;
                        feyyVar7 = feyyVar8;
                        z4 = z;
                        zF = z2;
                        i21 = i3;
                        i22 = i18;
                        i23 = i17;
                    } else if (socketG != null) {
                        fezr.s(socketG);
                    }
                }
                ffafVar12.f = 0;
                ffafVar12.g = 0;
                ffafVar12.h = 0;
                ?? r11 = ffafVar12.a;
                fexe fexeVar = ffafVar12.b;
                if (r11.a(fexeVar, r10, null, false)) {
                    ffamVar2 = r10.g;
                    ffamVar2.getClass();
                    feyyVar = feyyVar7;
                    i = i22 == true ? 1 : 0;
                    i2 = i23 == true ? 1 : 0;
                    i3 = i21;
                    z = z4;
                    z2 = zF;
                    ffafVar = ffafVar12;
                    sSLSocketFactory6 = sSLSocketFactory6;
                    i18 = i;
                    i17 = i2;
                    byte[] bArr2 = fezr.a;
                    long jNanoTime2 = System.nanoTime();
                    socket3 = ffamVar2.b;
                    socket3.getClass();
                    Socket socket42 = ffamVar2.c;
                    socket42.getClass();
                    fffb fffbVar22 = ffamVar2.g;
                    fffbVar22.getClass();
                    if (!socket3.isClosed()) {
                    }
                    feyy feyyVar82 = feyyVar;
                    ffamVar2.e();
                    if (ffafVar.i != null) {
                        throw new IOException("exhausted all routes");
                    }
                    ffafVar12 = ffafVar;
                    feyyVar7 = feyyVar82;
                    z4 = z;
                    zF = z2;
                    i21 = i3;
                    i22 = i18;
                    i23 = i17;
                } else {
                    fezl fezlVarA2 = ffafVar12.i;
                    try {
                        if (fezlVarA2 != null) {
                            ffafVar12.i = null;
                        } else {
                            ffar ffarVar2 = ffafVar12.d;
                            if (ffarVar2 == null || !ffarVar2.b()) {
                                ffas ffasVar2 = ffafVar12.e;
                                if (ffasVar2 == null) {
                                    ffasVar2 = new ffas(fexeVar, r10.a.z);
                                    ffafVar12.e = ffasVar2;
                                }
                                if (!ffasVar2.a()) {
                                    throw new NoSuchElementException();
                                }
                                ArrayList arrayList = new ArrayList();
                                while (true) {
                                    if (!ffasVar2.b()) {
                                        feyyVar = feyyVar7;
                                        z = z4;
                                        z2 = zF;
                                        break;
                                    }
                                    if (!ffasVar2.b()) {
                                        throw new SocketException("No route to " + ffasVar2.a.i.c + "; exhausted proxy configurations: " + ffasVar2.c);
                                    }
                                    List list2 = ffasVar2.c;
                                    int i24 = ffasVar2.d;
                                    z = z4;
                                    ffasVar2.d = i24 + 1;
                                    Proxy proxy = (Proxy) list2.get(i24);
                                    ArrayList arrayList2 = new ArrayList();
                                    ffasVar2.e = arrayList2;
                                    z2 = zF;
                                    if (proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.SOCKS) {
                                        feyq feyqVar = ffasVar2.a.i;
                                        hostAddress = feyqVar.c;
                                        port = feyqVar.d;
                                    } else {
                                        SocketAddress socketAddressAddress = proxy.address();
                                        if (!(socketAddressAddress instanceof InetSocketAddress)) {
                                            Class<?> cls = socketAddressAddress.getClass();
                                            Objects.toString(cls);
                                            throw new IllegalArgumentException("Proxy.address() is not an InetSocketAddress: ".concat(String.valueOf(cls)));
                                        }
                                        InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddressAddress;
                                        inetSocketAddress.getClass();
                                        InetAddress address = inetSocketAddress.getAddress();
                                        if (address == null) {
                                            hostAddress = inetSocketAddress.getHostName();
                                            hostAddress.getClass();
                                        } else {
                                            hostAddress = address.getHostAddress();
                                            hostAddress.getClass();
                                        }
                                        port = inetSocketAddress.getPort();
                                    }
                                    if (port <= 0 || port >= 65536) {
                                        break loop0;
                                    }
                                    feyyVar = feyyVar7;
                                    if (proxy.type() == Proxy.Type.SOCKS) {
                                        arrayList2.add(InetSocketAddress.createUnresolved(hostAddress, port));
                                    } else {
                                        if (fezr.t(hostAddress)) {
                                            listM = fcva.b(InetAddress.getByName(hostAddress));
                                        } else {
                                            try {
                                                InetAddress[] allByName = InetAddress.getAllByName(hostAddress);
                                                allByName.getClass();
                                                listM = fcur.M(allByName);
                                                if (listM.isEmpty()) {
                                                    throw new UnknownHostException(ffasVar2.a.a + " returned no addresses for " + hostAddress);
                                                }
                                            } catch (NullPointerException e3) {
                                                UnknownHostException unknownHostException = new UnknownHostException("Broken system behaviour for dns lookup of ".concat(hostAddress));
                                                unknownHostException.initCause(e3);
                                                throw unknownHostException;
                                            }
                                        }
                                        Iterator it = listM.iterator();
                                        while (it.hasNext()) {
                                            arrayList2.add(new InetSocketAddress((InetAddress) it.next(), port));
                                        }
                                    }
                                    Iterator it2 = ffasVar2.e.iterator();
                                    while (it2.hasNext()) {
                                        fezl fezlVar6 = new fezl(ffasVar2.a, proxy, (InetSocketAddress) it2.next());
                                        if (ffasVar2.b.c(fezlVar6)) {
                                            ffasVar2.f.add(fezlVar6);
                                        } else {
                                            arrayList.add(fezlVar6);
                                        }
                                    }
                                    if (!arrayList.isEmpty()) {
                                        break;
                                    }
                                    z4 = z;
                                    zF = z2;
                                    feyyVar7 = feyyVar;
                                }
                                if (arrayList.isEmpty()) {
                                    List list3 = ffasVar2.f;
                                    fcva.y(arrayList, list3);
                                    list3.clear();
                                }
                                ffar ffarVar3 = new ffar(arrayList);
                                ffafVar12.d = ffarVar3;
                                List list4 = ffarVar3.a;
                                if (r10.l) {
                                    throw new IOException("Canceled");
                                }
                                if (r11.a(fexeVar, r10, list4, false)) {
                                    ffamVar2 = r10.g;
                                    ffamVar2.getClass();
                                    i = i22 == true ? 1 : 0;
                                    i2 = i23 == true ? 1 : 0;
                                    i3 = i21;
                                    ffafVar = ffafVar12;
                                    sSLSocketFactory6 = sSLSocketFactory6;
                                    i18 = i;
                                    i17 = i2;
                                    byte[] bArr22 = fezr.a;
                                    long jNanoTime22 = System.nanoTime();
                                    socket3 = ffamVar2.b;
                                    socket3.getClass();
                                    Socket socket422 = ffamVar2.c;
                                    socket422.getClass();
                                    fffb fffbVar222 = ffamVar2.g;
                                    fffbVar222.getClass();
                                    if (!socket3.isClosed()) {
                                    }
                                    feyy feyyVar822 = feyyVar;
                                    ffamVar2.e();
                                    if (ffafVar.i != null) {
                                    }
                                    ffafVar12 = ffafVar;
                                    feyyVar7 = feyyVar822;
                                    z4 = z;
                                    zF = z2;
                                    i21 = i3;
                                    i22 = i18;
                                    i23 = i17;
                                } else {
                                    list = list4;
                                    fezlVarA = ffarVar3.a();
                                    ffamVar = new ffam(fezlVarA);
                                    r10.n = ffamVar;
                                    if (ffamVar.e == null) {
                                        throw new IllegalStateException("already connected");
                                    }
                                    fezl fezlVar7 = ffamVar.a;
                                    ?? r9 = fezlVar7.a;
                                    List list5 = r9.k;
                                    SSLSocketFactory sSLSocketFactory7 = r9.c;
                                    if (sSLSocketFactory7 != null) {
                                        fezlVar = fezlVar7;
                                        if (r9.j.contains(feyz.e)) {
                                            throw new ffaq(new UnknownServiceException("H2_PRIOR_KNOWLEDGE cannot be used with HTTPS"));
                                        }
                                    } else {
                                        if (!list5.contains(fexu.b)) {
                                            throw new ffaq(new UnknownServiceException("CLEARTEXT communication not enabled for client"));
                                        }
                                        ffdi ffdiVar = ffdi.b;
                                        fezlVar = fezlVar7;
                                        String str2 = r9.i.c;
                                        if (!ffdiVar.e(str2)) {
                                            throw new ffaq(new UnknownServiceException(a.a(str2, "CLEARTEXT communication to ", " not permitted by network security policy")));
                                        }
                                    }
                                    boolean z5 = false;
                                    feyy feyyVar9 = null;
                                    boolean z6 = false;
                                    int i25 = 0;
                                    ?? r5 = i22;
                                    int i26 = i23;
                                    ffaf ffafVar13 = r11;
                                    ?? r12 = list5;
                                    SSLSocketFactory sSLSocketFactory8 = sSLSocketFactory6;
                                    int i27 = i18;
                                    int i28 = i17;
                                    while (true) {
                                        try {
                                            ?? A = fezlVar.a();
                                            try {
                                                if (A == 0) {
                                                    ffamVar.j(r5, i26);
                                                    fezlVar3 = fezlVarA;
                                                    ffafVar5 = ffafVar12;
                                                    i12 = r5;
                                                    i13 = i26;
                                                    feyyVar5 = feyyVar9;
                                                    ffafVar10 = r9;
                                                    ffafVar6 = ffafVar13;
                                                    sSLSocketFactory5 = sSLSocketFactory8;
                                                } else {
                                                    feyyVar5 = feyyVar9;
                                                    try {
                                                        feza fezaVar = new feza();
                                                        fezlVar3 = fezlVarA;
                                                        try {
                                                            feyq feyqVar2 = r9.i;
                                                            fezaVar.h(feyqVar2);
                                                            ffafVar5 = ffafVar12;
                                                            ffafVar6 = ffafVar13;
                                                            try {
                                                                fezaVar.e("CONNECT", null);
                                                                fezaVar.c("Host", fezr.l(feyqVar2, true));
                                                                fezaVar.c("Proxy-Connection", "Keep-Alive");
                                                                fezaVar.c("User-Agent", "okhttp/4.12.0");
                                                                fezbVarA = fezaVar.a();
                                                                fezgVar = new fezg();
                                                                fezgVar.a = fezbVarA;
                                                                fezgVar.d(feyz.b);
                                                                fezgVar.b = 407;
                                                                fezgVar.c = "Preemptive Authenticate";
                                                                fezgVar.f = fezr.c;
                                                                ffafVar9 = r9;
                                                            } catch (IOException e4) {
                                                                e = e4;
                                                                i10 = r5;
                                                                i11 = i26;
                                                                i3 = i21;
                                                                ffafVar7 = r9;
                                                            }
                                                        } catch (IOException e5) {
                                                            e = e5;
                                                            i7 = r5;
                                                            i6 = i26;
                                                            i3 = i21;
                                                            fezlVarA = r12;
                                                            sSLSocketFactory = sSLSocketFactory7;
                                                            feyyVar9 = feyyVar;
                                                            fezlVar2 = fezlVar3;
                                                            ffafVar3 = ffafVar12;
                                                            ffafVar12 = ffafVar13;
                                                            feyyVar3 = feyyVar5;
                                                            ffafVar4 = r9;
                                                            ffafVar2 = ffafVar3;
                                                            r6 = fezlVar2;
                                                            feyyVar4 = feyyVar3;
                                                            sSLSocketFactory2 = sSLSocketFactory;
                                                            i9 = i7;
                                                            i8 = i6;
                                                            try {
                                                                socket = ffamVar.c;
                                                                if (socket != null) {
                                                                }
                                                                socket2 = ffamVar.b;
                                                                if (socket2 != null) {
                                                                }
                                                                ffamVar.c = null;
                                                                ffamVar.b = null;
                                                                ffamVar.g = null;
                                                                ffamVar.h = null;
                                                                ffamVar.d = null;
                                                                ffamVar.e = null;
                                                                ffamVar.f = null;
                                                                ffamVar.k = 1;
                                                                if (feyyVar4 != null) {
                                                                }
                                                                if (z) {
                                                                }
                                                            } catch (Throwable th) {
                                                                th = th;
                                                                ffafVar2.c.n = null;
                                                                throw th;
                                                            }
                                                        }
                                                    } catch (IOException e6) {
                                                        e = e6;
                                                        i4 = r5;
                                                        i5 = i26;
                                                        i3 = i21;
                                                        feyyVar2 = feyyVar5;
                                                        sSLSocketFactory = sSLSocketFactory7;
                                                        feyyVar9 = feyyVar;
                                                        fezlVar2 = fezlVarA;
                                                        ffafVar3 = ffafVar12;
                                                        ffafVar12 = ffafVar13;
                                                        fezlVarA = r12;
                                                        feyyVar3 = feyyVar2;
                                                        i7 = i4;
                                                        i6 = i5;
                                                        ffafVar4 = r9;
                                                        ffafVar2 = ffafVar3;
                                                        r6 = fezlVar2;
                                                        feyyVar4 = feyyVar3;
                                                        sSLSocketFactory2 = sSLSocketFactory;
                                                        i9 = i7;
                                                        i8 = i6;
                                                        socket = ffamVar.c;
                                                        if (socket != null) {
                                                        }
                                                        socket2 = ffamVar.b;
                                                        if (socket2 != null) {
                                                        }
                                                        ffamVar.c = null;
                                                        ffamVar.b = null;
                                                        ffamVar.g = null;
                                                        ffamVar.h = null;
                                                        ffamVar.d = null;
                                                        ffamVar.e = null;
                                                        ffamVar.f = null;
                                                        ffamVar.k = 1;
                                                        if (feyyVar4 != null) {
                                                        }
                                                        if (z) {
                                                        }
                                                    }
                                                    try {
                                                        fezgVar.j = -1L;
                                                        fezgVar.k = -1L;
                                                        ?? r29 = -1;
                                                        ffafVar10 = ffafVar9;
                                                        try {
                                                            fezgVar.e.d("Proxy-Authenticate", "OkHttp-Preemptive");
                                                            fezgVar.a();
                                                            feyq feyqVar3 = fezbVarA.a;
                                                            ffamVar.j(r5, i26);
                                                            str = "CONNECT " + fezr.l(feyqVar3, true) + " HTTP/1.1";
                                                            fffbVar = ffamVar.g;
                                                            fffbVar.getClass();
                                                            fffaVar = ffamVar.h;
                                                            fffaVar.getClass();
                                                            i12 = r5;
                                                        } catch (IOException e7) {
                                                            e = e7;
                                                            i12 = r5;
                                                        }
                                                        try {
                                                            ffbn ffbnVar = new ffbn(null, ffamVar, fffbVar, fffaVar);
                                                            int i29 = i26;
                                                            fffbVar.a().n(i26, TimeUnit.MILLISECONDS);
                                                            fffaVar.a().n(i21, TimeUnit.MILLISECONDS);
                                                            ffbnVar.k(fezbVarA.c, str);
                                                            ffbnVar.g();
                                                            fezg fezgVarB = ffbnVar.b(false);
                                                            fezgVarB.getClass();
                                                            fezgVarB.a = fezbVarA;
                                                            fezh fezhVarA = fezgVarB.a();
                                                            long jI = fezr.i(fezhVarA);
                                                            if (jI != -1) {
                                                                ffgb ffgbVarJ = ffbnVar.j(jI);
                                                                fezr.y(ffgbVarJ, Alert.DURATION_SHOW_INDEFINITELY, TimeUnit.MILLISECONDS);
                                                                ffgbVarJ.close();
                                                            }
                                                            int i30 = fezhVarA.d;
                                                            if (i30 != 200) {
                                                                if (i30 != 407) {
                                                                    throw new IOException(a.g(i30, "Unexpected response code for CONNECT: "));
                                                                }
                                                                throw new IOException("Failed to authenticate with proxy");
                                                            }
                                                            if (!((fffv) fffbVar).b.E() || !((ffft) fffaVar).b.E()) {
                                                                break loop0;
                                                            }
                                                            feyyVar5 = feyyVar5;
                                                            sSLSocketFactory5 = r29;
                                                            i12 = i12;
                                                            i13 = i29;
                                                            if (ffamVar.b == null) {
                                                                sSLSocketFactory4 = r29;
                                                                i12 = i12;
                                                                i13 = i29;
                                                                break;
                                                            }
                                                        } catch (IOException e8) {
                                                            e = e8;
                                                            i13 = i26;
                                                            i3 = i21;
                                                            fezlVarA = r12;
                                                            sSLSocketFactory3 = sSLSocketFactory7;
                                                            feyyVar9 = feyyVar;
                                                            fezlVar4 = fezlVar3;
                                                            ffafVar8 = ffafVar5;
                                                            ffafVar12 = ffafVar6;
                                                            ffafVar11 = ffafVar10;
                                                            feyyVar6 = feyyVar5;
                                                            i15 = i12;
                                                            i14 = i13;
                                                            ffafVar2 = ffafVar8;
                                                            r6 = fezlVar4;
                                                            ffafVar4 = ffafVar11;
                                                            feyyVar4 = feyyVar6;
                                                            sSLSocketFactory2 = sSLSocketFactory3;
                                                            i9 = i15;
                                                            i8 = i14;
                                                            socket = ffamVar.c;
                                                            if (socket != null) {
                                                                fezr.s(socket);
                                                            }
                                                            socket2 = ffamVar.b;
                                                            if (socket2 != null) {
                                                                fezr.s(socket2);
                                                            }
                                                            ffamVar.c = null;
                                                            ffamVar.b = null;
                                                            ffamVar.g = null;
                                                            ffamVar.h = null;
                                                            ffamVar.d = null;
                                                            ffamVar.e = null;
                                                            ffamVar.f = null;
                                                            ffamVar.k = 1;
                                                            if (feyyVar4 != null) {
                                                                ffaqVar = new ffaq(e);
                                                            } else {
                                                                ?? r122 = feyyVar4;
                                                                fcsw.a(r122.a, e);
                                                                r122.b = e;
                                                                ffaqVar = r122;
                                                            }
                                                            if (z) {
                                                                throw ffaqVar;
                                                            }
                                                            if (!z6) {
                                                                throw ffaqVar;
                                                            }
                                                            if (e instanceof ProtocolException) {
                                                                throw ffaqVar;
                                                            }
                                                            if (e instanceof InterruptedIOException) {
                                                                throw ffaqVar;
                                                            }
                                                            if ((e instanceof SSLHandshakeException) && (e.getCause() instanceof CertificateException)) {
                                                                throw ffaqVar;
                                                            }
                                                            if (e instanceof SSLPeerUnverifiedException) {
                                                                throw ffaqVar;
                                                            }
                                                            if (!(e instanceof SSLException)) {
                                                                throw ffaqVar;
                                                            }
                                                            feyyVar = feyyVar9;
                                                            z5 = true;
                                                            r9 = ffafVar4;
                                                            feyyVar9 = ffaqVar;
                                                            i21 = i3;
                                                            sSLSocketFactory7 = sSLSocketFactory2;
                                                            r12 = fezlVarA;
                                                            ffafVar13 = ffafVar12;
                                                            ffafVar12 = ffafVar2;
                                                            fezlVarA = r6;
                                                            r5 = i9;
                                                            i26 = i8;
                                                            sSLSocketFactory8 = sSLSocketFactory2;
                                                            i27 = i9;
                                                            i28 = i8;
                                                        }
                                                    } catch (IOException e9) {
                                                        e = e9;
                                                        i10 = r5;
                                                        i11 = i26;
                                                        i3 = i21;
                                                        ffafVar7 = ffafVar9;
                                                        fezlVarA = r12;
                                                        sSLSocketFactory3 = sSLSocketFactory7;
                                                        feyyVar9 = feyyVar;
                                                        fezlVar4 = fezlVar3;
                                                        ffafVar8 = ffafVar5;
                                                        ffafVar12 = ffafVar6;
                                                        ffafVar11 = ffafVar7;
                                                        feyyVar6 = feyyVar5;
                                                        i15 = i10;
                                                        i14 = i11;
                                                        ffafVar2 = ffafVar8;
                                                        r6 = fezlVar4;
                                                        ffafVar4 = ffafVar11;
                                                        feyyVar4 = feyyVar6;
                                                        sSLSocketFactory2 = sSLSocketFactory3;
                                                        i9 = i15;
                                                        i8 = i14;
                                                        socket = ffamVar.c;
                                                        if (socket != null) {
                                                        }
                                                        socket2 = ffamVar.b;
                                                        if (socket2 != null) {
                                                        }
                                                        ffamVar.c = null;
                                                        ffamVar.b = null;
                                                        ffamVar.g = null;
                                                        ffamVar.h = null;
                                                        ffamVar.d = null;
                                                        ffamVar.e = null;
                                                        ffamVar.f = null;
                                                        ffamVar.k = 1;
                                                        if (feyyVar4 != null) {
                                                        }
                                                        if (z) {
                                                        }
                                                    }
                                                }
                                                if (sSLSocketFactory7 != null) {
                                                    try {
                                                        Socket socket5 = ffamVar.b;
                                                        final ?? r112 = ffafVar10;
                                                        try {
                                                            feyq feyqVar4 = r112.i;
                                                            String str3 = feyqVar4.c;
                                                            Socket socketCreateSocket = sSLSocketFactory7.createSocket(socket5, str3, feyqVar4.d, true);
                                                            socketCreateSocket.getClass();
                                                            SSLSocket sSLSocket3 = (SSLSocket) socketCreateSocket;
                                                            try {
                                                                int size = r12.size();
                                                                int i31 = i25;
                                                                while (true) {
                                                                    if (i31 >= size) {
                                                                        i16 = i25;
                                                                        fexuVar = null;
                                                                        break;
                                                                    }
                                                                    fexu fexuVar2 = (fexu) r12.get(i31);
                                                                    if (fexuVar2.c(sSLSocket3)) {
                                                                        i16 = i31 + 1;
                                                                        fexuVar = fexuVar2;
                                                                        break;
                                                                    }
                                                                    i31++;
                                                                }
                                                                if (fexuVar == null) {
                                                                    break loop0;
                                                                }
                                                                try {
                                                                    int size2 = r12.size();
                                                                    int i32 = i16;
                                                                    while (true) {
                                                                        if (i32 >= size2) {
                                                                            z3 = false;
                                                                            break;
                                                                        }
                                                                        try {
                                                                            int i33 = size2;
                                                                            if (((fexu) r12.get(i32)).c(sSLSocket3)) {
                                                                                z3 = true;
                                                                                break;
                                                                            }
                                                                            i32++;
                                                                            size2 = i33;
                                                                        } catch (Throwable th2) {
                                                                            th = th2;
                                                                            sSLSocket2 = sSLSocket3;
                                                                            sSLSocket = sSLSocket2;
                                                                            if (sSLSocket != null) {
                                                                            }
                                                                            if (sSLSocket != null) {
                                                                            }
                                                                            throw th;
                                                                        }
                                                                    }
                                                                    try {
                                                                        String[] strArr = fexuVar.e;
                                                                        if (strArr != null) {
                                                                            z6 = z3;
                                                                            try {
                                                                                String[] enabledCipherSuites2 = sSLSocket3.getEnabledCipherSuites();
                                                                                enabledCipherSuites2.getClass();
                                                                                i3 = i21;
                                                                                try {
                                                                                    enabledCipherSuites = fezr.z(enabledCipherSuites2, strArr, fexq.b);
                                                                                } catch (Throwable th3) {
                                                                                    th = th3;
                                                                                    fezlVar5 = r12;
                                                                                    sSLSocket = sSLSocket3;
                                                                                    if (sSLSocket != null) {
                                                                                    }
                                                                                    if (sSLSocket != null) {
                                                                                    }
                                                                                    throw th;
                                                                                }
                                                                            } catch (Throwable th4) {
                                                                                th = th4;
                                                                                fezlVar5 = r12;
                                                                                sSLSocket = sSLSocket3;
                                                                                if (sSLSocket != null) {
                                                                                }
                                                                                if (sSLSocket != null) {
                                                                                }
                                                                                throw th;
                                                                            }
                                                                        } else {
                                                                            z6 = z3;
                                                                            i3 = i21;
                                                                            enabledCipherSuites = sSLSocket3.getEnabledCipherSuites();
                                                                        }
                                                                        String[] strArr2 = fexuVar.f;
                                                                        if (strArr2 != null) {
                                                                            try {
                                                                                enabledProtocols = sSLSocket3.getEnabledProtocols();
                                                                                enabledProtocols.getClass();
                                                                                i25 = i16;
                                                                            } catch (Throwable th5) {
                                                                                th = th5;
                                                                                fezlVar5 = r12;
                                                                                sSLSocket = sSLSocket3;
                                                                                if (sSLSocket != null) {
                                                                                }
                                                                                if (sSLSocket != null) {
                                                                                }
                                                                                throw th;
                                                                            }
                                                                            try {
                                                                                strArrZ = fezr.z(enabledProtocols, strArr2, fcxq.a);
                                                                            } catch (Throwable th6) {
                                                                                th = th6;
                                                                                fezlVar5 = r12;
                                                                                sSLSocket = sSLSocket3;
                                                                                if (sSLSocket != null) {
                                                                                }
                                                                                if (sSLSocket != null) {
                                                                                }
                                                                                throw th;
                                                                            }
                                                                        } else {
                                                                            i25 = i16;
                                                                            strArrZ = sSLSocket3.getEnabledProtocols();
                                                                        }
                                                                        String[] supportedCipherSuites = sSLSocket3.getSupportedCipherSuites();
                                                                        supportedCipherSuites.getClass();
                                                                        Comparator comparator = fexq.b;
                                                                        byte[] bArr3 = fezr.a;
                                                                        sSLSocketFactory4 = sSLSocketFactory7;
                                                                        fezlVar5 = r12;
                                                                        try {
                                                                            int length = supportedCipherSuites.length;
                                                                            List list6 = list;
                                                                            int i34 = 0;
                                                                            while (true) {
                                                                                if (i34 >= length) {
                                                                                    i34 = -1;
                                                                                    break;
                                                                                }
                                                                                try {
                                                                                    if (comparator.compare(supportedCipherSuites[i34], "TLS_FALLBACK_SCSV") == 0) {
                                                                                        break;
                                                                                    }
                                                                                    i34++;
                                                                                } catch (Throwable th7) {
                                                                                    th = th7;
                                                                                    sSLSocket = sSLSocket3;
                                                                                    if (sSLSocket != null) {
                                                                                    }
                                                                                    if (sSLSocket != null) {
                                                                                    }
                                                                                    throw th;
                                                                                }
                                                                            }
                                                                            if (z5 && i34 != -1) {
                                                                                enabledCipherSuites.getClass();
                                                                                String str4 = supportedCipherSuites[i34];
                                                                                str4.getClass();
                                                                                Object[] objArrCopyOf = Arrays.copyOf(enabledCipherSuites, enabledCipherSuites.length + 1);
                                                                                objArrCopyOf.getClass();
                                                                                enabledCipherSuites = (String[]) objArrCopyOf;
                                                                                enabledCipherSuites[fcur.C(enabledCipherSuites)] = str4;
                                                                            }
                                                                            fext fextVar = new fext(fexuVar);
                                                                            fextVar.b((String[]) Arrays.copyOf(enabledCipherSuites, enabledCipherSuites.length));
                                                                            fextVar.d((String[]) Arrays.copyOf(strArrZ, strArrZ.length));
                                                                            fexu fexuVarA = fextVar.a();
                                                                            if (fexuVarA.b() != null) {
                                                                                sSLSocket3.setEnabledProtocols(fexuVarA.f);
                                                                            }
                                                                            if (fexuVarA.a() != null) {
                                                                                sSLSocket3.setEnabledCipherSuites(fexuVarA.e);
                                                                            }
                                                                            boolean z7 = fexuVar.d;
                                                                            if (z7) {
                                                                                ffdi.b.d(sSLSocket3, str3, r112.j);
                                                                            }
                                                                            sSLSocket3.startHandshake();
                                                                            SSLSession session = sSLSocket3.getSession();
                                                                            session.getClass();
                                                                            final feyk feykVarA = feyj.a(session);
                                                                            HostnameVerifier hostnameVerifier = r112.d;
                                                                            hostnameVerifier.getClass();
                                                                            if (!hostnameVerifier.verify(str3, session)) {
                                                                                List listA = feykVarA.a();
                                                                                if (listA.isEmpty()) {
                                                                                    throw new SSLPeerUnverifiedException(a.a(str3, "Hostname ", " not verified (no certificates)"));
                                                                                }
                                                                                Object obj = listA.get(0);
                                                                                obj.getClass();
                                                                                X509Certificate x509Certificate = (X509Certificate) obj;
                                                                                fexn fexnVar = fexn.a;
                                                                                fffd fffdVar = fffd.a;
                                                                                byte[] encoded = x509Certificate.getPublicKey().getEncoded();
                                                                                encoded.getClass();
                                                                                int length2 = encoded.length;
                                                                                long j2 = length2;
                                                                                ffes.b(j2, 0L, j2);
                                                                                fffd fffdVar2 = new fffd(fcur.s(encoded, length2));
                                                                                byte[] bArr4 = fffdVar2.b;
                                                                                MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                                                                                messageDigest.update(bArr4, 0, fffdVar2.b());
                                                                                byte[] bArrDigest = messageDigest.digest();
                                                                                bArrDigest.getClass();
                                                                                throw new SSLPeerUnverifiedException(fdgn.c("\n              |Hostname " + str3 + " not verified:\n              |    certificate: " + "sha256/".concat(new fffd(bArrDigest).c()) + "\n              |    DN: " + x509Certificate.getSubjectDN().getName() + "\n              |    subjectAltNames: " + fcva.ah(ffeb.a(x509Certificate, 7), ffeb.a(x509Certificate, 2)) + "\n              ", "|"));
                                                                            }
                                                                            final fexn fexnVar2 = r112.e;
                                                                            fexnVar2.getClass();
                                                                            ffamVar.d = new feyk(feykVarA.a, feykVarA.b, feykVarA.c, new fdae() { // from class: ffak
                                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                                @Override // defpackage.fdae
                                                                                public final Object invoke() {
                                                                                    int i35 = ffam.n;
                                                                                    ffea ffeaVar = fexnVar2.b;
                                                                                    ffeaVar.getClass();
                                                                                    return ffeaVar.a(feykVarA.a(), r112.i.c);
                                                                                }
                                                                            });
                                                                            fexnVar2.b();
                                                                            String strA = z7 ? ffdi.b.a(sSLSocket3) : null;
                                                                            ffamVar.c = sSLSocket3;
                                                                            ffamVar.g = new fffv(fffk.c(sSLSocket3));
                                                                            ffamVar.h = fffl.a(fffk.a(sSLSocket3));
                                                                            if (strA != null) {
                                                                                feyzVar = feyz.a;
                                                                                if (!fdbq.f(strA, feyzVar.g)) {
                                                                                    feyzVar = feyz.b;
                                                                                    if (!fdbq.f(strA, feyzVar.g)) {
                                                                                        feyzVar = feyz.e;
                                                                                        if (!fdbq.f(strA, feyzVar.g)) {
                                                                                            feyzVar = feyz.d;
                                                                                            if (!fdbq.f(strA, feyzVar.g)) {
                                                                                                feyzVar = feyz.c;
                                                                                                if (!fdbq.f(strA, feyzVar.g)) {
                                                                                                    feyzVar = feyz.f;
                                                                                                    if (!fdbq.f(strA, feyzVar.g)) {
                                                                                                        throw new IOException("Unexpected protocol: ".concat(strA));
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                feyzVar = feyz.b;
                                                                            }
                                                                            ffamVar.e = feyzVar;
                                                                            try {
                                                                                ffdi.b.j(sSLSocket3);
                                                                                if (ffamVar.e == feyz.d) {
                                                                                    ffamVar.m();
                                                                                }
                                                                            } catch (IOException e10) {
                                                                                e = e10;
                                                                                feyyVar9 = feyyVar;
                                                                                r6 = fezlVar3;
                                                                                ffafVar2 = ffafVar5;
                                                                                ffafVar12 = ffafVar6;
                                                                                list = list6;
                                                                                fezlVarA = fezlVar5;
                                                                                ffafVar4 = r112;
                                                                                feyyVar4 = feyyVar5;
                                                                                sSLSocketFactory2 = sSLSocketFactory4;
                                                                                i9 = i12;
                                                                                i8 = i13;
                                                                                socket = ffamVar.c;
                                                                                if (socket != null) {
                                                                                }
                                                                                socket2 = ffamVar.b;
                                                                                if (socket2 != null) {
                                                                                }
                                                                                ffamVar.c = null;
                                                                                ffamVar.b = null;
                                                                                ffamVar.g = null;
                                                                                ffamVar.h = null;
                                                                                ffamVar.d = null;
                                                                                ffamVar.e = null;
                                                                                ffamVar.f = null;
                                                                                ffamVar.k = 1;
                                                                                if (feyyVar4 != null) {
                                                                                }
                                                                                if (z) {
                                                                                }
                                                                            }
                                                                        } catch (Throwable th8) {
                                                                            th = th8;
                                                                            sSLSocket = sSLSocket3;
                                                                            if (sSLSocket != null) {
                                                                            }
                                                                            if (sSLSocket != null) {
                                                                            }
                                                                            throw th;
                                                                        }
                                                                    } catch (Throwable th9) {
                                                                        th = th9;
                                                                        fezlVar5 = r12;
                                                                    }
                                                                } catch (Throwable th10) {
                                                                    th = th10;
                                                                    Object obj2 = r12;
                                                                }
                                                                sSLSocket2 = sSLSocket3;
                                                            } catch (Throwable th11) {
                                                                th = th11;
                                                            }
                                                            sSLSocket = sSLSocket2;
                                                        } catch (Throwable th12) {
                                                            th = th12;
                                                            sSLSocket = null;
                                                            if (sSLSocket != null) {
                                                            }
                                                            if (sSLSocket != null) {
                                                            }
                                                            throw th;
                                                        }
                                                    } catch (Throwable th13) {
                                                        th = th13;
                                                    }
                                                    if (sSLSocket != null) {
                                                        ffdi.b.j(sSLSocket);
                                                    }
                                                    if (sSLSocket != null) {
                                                        fezr.s(sSLSocket);
                                                    }
                                                    throw th;
                                                }
                                                try {
                                                    try {
                                                        List list7 = ffamVar.a.a.j;
                                                        feyz feyzVar2 = feyz.e;
                                                        if (list7.contains(feyzVar2)) {
                                                            ffamVar.c = ffamVar.b;
                                                            ffamVar.e = feyzVar2;
                                                            ffamVar.m();
                                                            sSLSocketFactory4 = sSLSocketFactory5;
                                                            i12 = i12;
                                                            i13 = i13;
                                                        } else {
                                                            ffamVar.c = ffamVar.b;
                                                            ffamVar.e = feyz.b;
                                                            sSLSocketFactory4 = sSLSocketFactory5;
                                                            i12 = i12;
                                                            i13 = i13;
                                                        }
                                                    } catch (IOException e11) {
                                                        e = e11;
                                                        i3 = i21;
                                                        fezlVarA = r12;
                                                        sSLSocketFactory3 = sSLSocketFactory7;
                                                        feyyVar9 = feyyVar;
                                                        fezlVar4 = fezlVar3;
                                                        ffafVar8 = ffafVar5;
                                                        ffafVar12 = ffafVar6;
                                                        ffafVar11 = ffafVar10;
                                                        feyyVar6 = feyyVar5;
                                                        i15 = i12;
                                                        i14 = i13;
                                                        ffafVar2 = ffafVar8;
                                                        r6 = fezlVar4;
                                                        ffafVar4 = ffafVar11;
                                                        feyyVar4 = feyyVar6;
                                                        sSLSocketFactory2 = sSLSocketFactory3;
                                                        i9 = i15;
                                                        i8 = i14;
                                                        socket = ffamVar.c;
                                                        if (socket != null) {
                                                        }
                                                        socket2 = ffamVar.b;
                                                        if (socket2 != null) {
                                                        }
                                                        ffamVar.c = null;
                                                        ffamVar.b = null;
                                                        ffamVar.g = null;
                                                        ffamVar.h = null;
                                                        ffamVar.d = null;
                                                        ffamVar.e = null;
                                                        ffamVar.f = null;
                                                        ffamVar.k = 1;
                                                        if (feyyVar4 != null) {
                                                        }
                                                        if (z) {
                                                        }
                                                    }
                                                } catch (Throwable th14) {
                                                    th = th14;
                                                    ffafVar2 = ffafVar5;
                                                    ffafVar2.c.n = null;
                                                    throw th;
                                                }
                                            } catch (IOException e12) {
                                                e = e12;
                                                ffafVar2 = r5;
                                                r6 = i26;
                                                ffafVar4 = ffafVar13;
                                                feyyVar4 = A;
                                                sSLSocketFactory2 = sSLSocketFactory8;
                                                i9 = i27;
                                                i8 = i28;
                                            }
                                        } catch (IOException e13) {
                                            e = e13;
                                            i4 = r5;
                                            i5 = i26;
                                            i3 = i21;
                                            feyyVar2 = feyyVar9;
                                        }
                                        feyyVar = feyyVar9;
                                        z5 = true;
                                        r9 = ffafVar4;
                                        feyyVar9 = ffaqVar;
                                        i21 = i3;
                                        sSLSocketFactory7 = sSLSocketFactory2;
                                        r12 = fezlVarA;
                                        ffafVar13 = ffafVar12;
                                        ffafVar12 = ffafVar2;
                                        fezlVarA = r6;
                                        r5 = i9;
                                        i26 = i8;
                                        sSLSocketFactory8 = sSLSocketFactory2;
                                        i27 = i9;
                                        i28 = i8;
                                    }
                                }
                            } else {
                                ffar ffarVar4 = ffafVar12.d;
                                ffarVar4.getClass();
                                fezlVarA2 = ffarVar4.a();
                            }
                        }
                        if (ffamVar.e == null) {
                        }
                    } catch (Throwable th15) {
                        th = th15;
                        ffafVar2 = ffafVar12;
                    }
                    fezlVarA = fezlVarA2;
                    feyyVar = feyyVar7;
                    z = z4;
                    z2 = zF;
                    ffamVar = new ffam(fezlVarA);
                    r10.n = ffamVar;
                }
            }
        } catch (ffaq e14) {
            e = e14;
            ffafVar = ffafVar12;
            ffafVar.a(e.b);
            throw e;
        } catch (IOException e15) {
            e = e15;
            ffafVar = ffafVar12;
            ffafVar.a(e);
            throw new ffaq(e);
        }
    }
}
