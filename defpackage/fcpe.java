package defpackage;

import com.android.vcard.VCardBuilder;
import io.grpc.Status;
import io.grpc.StatusException;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.IDN;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.ProtocolException;
import java.net.Socket;
import java.net.SocketAddress;
import java.net.URI;
import java.security.cert.Certificate;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.logging.Level;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fcpe implements Runnable {
    final /* synthetic */ CountDownLatch a;
    final /* synthetic */ CyclicBarrier b;
    final /* synthetic */ fcom c;
    final /* synthetic */ CountDownLatch d;
    final /* synthetic */ fcpj e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fcpe(fcpj fcpjVar, CountDownLatch countDownLatch, CyclicBarrier cyclicBarrier, fcom fcomVar, CountDownLatch countDownLatch2) {
        this.a = countDownLatch;
        this.b = cyclicBarrier;
        this.c = fcomVar;
        this.d = countDownLatch2;
        this.e = fcpjVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00d7, code lost:
    
        r8 = new defpackage.ffez();
        r8.V(r14, 0, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00df, code lost:
    
        if (r7 >= r15) goto L337;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00e1, code lost:
    
        r2 = r14.codePointAt(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00e5, code lost:
    
        if (r2 != r6) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00e7, code lost:
    
        r2 = r7 + 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00e9, code lost:
    
        if (r2 >= r15) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00eb, code lost:
    
        r6 = defpackage.fcre.a(r14.charAt(r7 + 1));
        r2 = defpackage.fcre.a(r14.charAt(r2));
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00ff, code lost:
    
        r20 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0102, code lost:
    
        if (r6 == (-1)) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0104, code lost:
    
        if (r2 == (-1)) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0109, code lost:
    
        r8.P((r6 << 4) + r2);
        r7 = r2;
        r2 = 37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0111, code lost:
    
        r2 = 37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0114, code lost:
    
        r2 = 37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0116, code lost:
    
        r20 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0118, code lost:
    
        r8.W(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x011b, code lost:
    
        r7 = r7 + java.lang.Character.charCount(r2);
        r3 = r20;
        r6 = 37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0126, code lost:
    
        r2 = r8.n();
     */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0577 A[Catch: all -> 0x0579, DONT_GENERATE, TryCatch #13 {, blocks: (B:229:0x0535, B:231:0x0540, B:233:0x0549, B:236:0x0550, B:238:0x0556, B:242:0x055b, B:243:0x0577), top: B:324:0x0535, inners: #9 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() throws Throwable {
        fcpj fcpjVar;
        fcph fcphVar;
        Socket socket;
        Socket socketCreateSocket;
        ffgb ffgbVarC;
        fffa fffaVarA;
        fcrd fcrdVar;
        String hostName;
        int i;
        String strSubstring;
        int i2;
        String lowerCase;
        int i3;
        byte[] bArr;
        char c;
        Certificate[] peerCertificates;
        List list;
        fffv fffvVar = new fffv(new fcpd());
        try {
            try {
                try {
                    this.a.await();
                    this.b.await(1000L, TimeUnit.MILLISECONDS);
                } catch (Throwable th) {
                    th = th;
                    fcpj fcpjVar2 = this.e;
                    fcpjVar2.q = new fcph(fcpjVar2, new fcqx(fffvVar));
                    this.d.countDown();
                    throw th;
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            } catch (BrokenBarrierException | TimeoutException unused2) {
                fcpjVar = this.e;
                fcpjVar.l(0, fcqp.INTERNAL_ERROR, Status.p.withDescription("Timed out waiting for second handshake thread. The transport executor pool may have run out of threads"));
                fcphVar = new fcph(fcpjVar, new fcqx(fffvVar));
                fcpjVar.q = fcphVar;
                this.d.countDown();
            }
            fcpj fcpjVar3 = this.e;
            fbpd fbpdVar = fcpjVar3.K;
            int i4 = 1;
            try {
                if (fbpdVar == null) {
                    SocketFactory socketFactory = fcpjVar3.v;
                    InetSocketAddress inetSocketAddress = fcpjVar3.e;
                    fcpjVar3.c = socketFactory.createSocket(inetSocketAddress.getAddress(), inetSocketAddress.getPort());
                } else {
                    SocketAddress socketAddress = fbpdVar.a;
                    if (!(socketAddress instanceof InetSocketAddress)) {
                        throw Status.o.withDescription("Unsupported SocketAddress implementation " + String.valueOf(this.e.K.a.getClass())).asException();
                    }
                    InetSocketAddress inetSocketAddress2 = fbpdVar.b;
                    String str = fbpdVar.c;
                    String str2 = fbpdVar.d;
                    try {
                        socketCreateSocket = ((InetSocketAddress) socketAddress).getAddress() != null ? fcpjVar3.v.createSocket(((InetSocketAddress) socketAddress).getAddress(), ((InetSocketAddress) socketAddress).getPort()) : fcpjVar3.v.createSocket(((InetSocketAddress) socketAddress).getHostName(), ((InetSocketAddress) socketAddress).getPort());
                        try {
                            socketCreateSocket.setTcpNoDelay(true);
                            socketCreateSocket.setSoTimeout(fcpjVar3.L);
                            ffgbVarC = fffk.c(socketCreateSocket);
                            fffaVarA = fffl.a(fffk.a(socketCreateSocket));
                            fcrdVar = new fcrd();
                            fcrdVar.a = "https";
                            hostName = inetSocketAddress2.getHostName();
                        } catch (IOException e) {
                            e = e;
                        }
                    } catch (IOException e2) {
                        e = e2;
                        socket = null;
                    }
                    try {
                        if (hostName == null) {
                            throw new IllegalArgumentException("host == null");
                        }
                        int length = hostName.length();
                        int iCharCount = 0;
                        while (true) {
                            if (iCharCount >= length) {
                                i = i4;
                                strSubstring = hostName.substring(0, length);
                                break;
                            }
                            i = i4;
                            int i5 = 37;
                            if (hostName.charAt(iCharCount) == '%') {
                                break;
                            }
                            iCharCount++;
                            i4 = i;
                        }
                        if (!strSubstring.startsWith("[") || !strSubstring.endsWith("]")) {
                            i2 = 8;
                            try {
                                lowerCase = IDN.toASCII(strSubstring).toLowerCase(Locale.US);
                                if (!lowerCase.isEmpty()) {
                                    for (int i6 = 0; i6 < lowerCase.length(); i6++) {
                                        char cCharAt = lowerCase.charAt(i6);
                                        if (cCharAt > 31 && cCharAt < 127 && " #%/:?@[\\]".indexOf(cCharAt) == -1) {
                                        }
                                    }
                                }
                            } catch (IllegalArgumentException unused3) {
                            }
                            lowerCase = null;
                            break;
                        }
                        InetAddress inetAddressB = fcrd.b(strSubstring, strSubstring.length() - 1);
                        if (inetAddressB == null) {
                            lowerCase = null;
                            i2 = 8;
                        } else {
                            byte[] address = inetAddressB.getAddress();
                            int i7 = 16;
                            if (address.length != 16) {
                                throw new AssertionError();
                            }
                            int i8 = -1;
                            int i9 = 0;
                            int i10 = 0;
                            i2 = 8;
                            while (i9 < address.length) {
                                int i11 = i9;
                                while (i11 < i7 && address[i11] == 0 && address[i11 + 1] == 0) {
                                    i11 += 2;
                                }
                                int i12 = i11 - i9;
                                int i13 = i12 > i10 ? i12 : i10;
                                if (i12 > i10) {
                                    i8 = i9;
                                }
                                i9 = i11 + 2;
                                i10 = i13;
                                i7 = 16;
                            }
                            ffez ffezVar = new ffez();
                            int i14 = 0;
                            while (i14 < address.length) {
                                if (i14 == i8) {
                                    ffezVar.P(58);
                                    i14 += i10;
                                    bArr = address;
                                    if (i14 == 16) {
                                        ffezVar.P(58);
                                    }
                                } else {
                                    bArr = address;
                                    if (i14 > 0) {
                                        ffezVar.P(58);
                                    }
                                    ffezVar.Y((bArr[i14 + 1] & 255) | ((bArr[i14] & 255) << 8));
                                    i14 += 2;
                                    i8 = i8;
                                }
                                address = bArr;
                            }
                            lowerCase = ffezVar.n();
                        }
                        if (lowerCase == null) {
                            throw new IllegalArgumentException("unexpected host: ".concat(hostName));
                        }
                        fcrdVar.b = lowerCase;
                        int port = inetSocketAddress2.getPort();
                        if (port <= 0 || port > 65535) {
                            throw new IllegalArgumentException(a.g(port, "unexpected port: "));
                        }
                        fcrdVar.c = port;
                        if (fcrdVar.a == null) {
                            throw new IllegalStateException("scheme == null");
                        }
                        if (fcrdVar.b == null) {
                            throw new IllegalStateException("host == null");
                        }
                        fcre fcreVar = new fcre(fcrdVar);
                        fcqd fcqdVar = new fcqd();
                        fcrf.a("Host", fcreVar.a + ":" + fcreVar.b, fcqdVar);
                        fcrf.a("User-Agent", fcpjVar3.g, fcqdVar);
                        if (str != null && str2 != null) {
                            try {
                                fcrf.a("Proxy-Authorization", "Basic " + fffd.f(a.q(str2, str, ":").getBytes("ISO-8859-1")).c(), fcqdVar);
                            } catch (UnsupportedEncodingException unused4) {
                                throw new AssertionError();
                            }
                        }
                        List list2 = fcqdVar.a;
                        String[] strArr = (String[]) list2.toArray(new String[list2.size()]);
                        Locale locale = Locale.US;
                        String str3 = fcreVar.a;
                        Integer numValueOf = Integer.valueOf(fcreVar.b);
                        Object[] objArr = new Object[2];
                        objArr[0] = str3;
                        objArr[i] = numValueOf;
                        fffaVarA.ac(String.format(locale, "CONNECT %s:%d HTTP/1.1", objArr));
                        fffaVarA.ac(VCardBuilder.VCARD_END_OF_LINE);
                        int iA = fcqe.a(strArr);
                        for (int i15 = 0; i15 < iA; i15++) {
                            fffaVarA.ac(fcqe.b(i15, strArr));
                            fffaVarA.ac(": ");
                            fffaVarA.ac(fcqe.c(i15, strArr));
                            fffaVarA.ac(VCardBuilder.VCARD_END_OF_LINE);
                        }
                        fffaVarA.ac(VCardBuilder.VCARD_END_OF_LINE);
                        fffaVarA.flush();
                        String strG = fcpj.g(ffgbVarC);
                        if (strG.startsWith("HTTP/1.")) {
                            i3 = 9;
                            if (strG.length() < 9 || strG.charAt(i2) != ' ') {
                                throw new ProtocolException("Unexpected status line: ".concat(strG));
                            }
                            int iCharAt = strG.charAt(7) - '0';
                            if (iCharAt != 0 && iCharAt != i) {
                                throw new ProtocolException("Unexpected status line: ".concat(strG));
                            }
                            fcqm fcqmVar = fcqm.HTTP_1_0;
                        } else {
                            if (!strG.startsWith("ICY ")) {
                                throw new ProtocolException("Unexpected status line: ".concat(strG));
                            }
                            fcqm fcqmVar2 = fcqm.HTTP_1_0;
                            i3 = 4;
                        }
                        int i16 = i3 + 3;
                        if (strG.length() < i16) {
                            throw new ProtocolException("Unexpected status line: ".concat(strG));
                        }
                        try {
                            int i17 = Integer.parseInt(strG.substring(i3, i16));
                            String strSubstring2 = "";
                            if (strG.length() > i16) {
                                if (strG.charAt(i16) != ' ') {
                                    throw new ProtocolException("Unexpected status line: ".concat(strG));
                                }
                                strSubstring2 = strG.substring(i3 + 4);
                            }
                            while (!fcpj.g(ffgbVarC).equals("")) {
                            }
                            if (i17 < 200 || i17 >= 300) {
                                ffez ffezVar2 = new ffez();
                                try {
                                    socketCreateSocket.shutdownOutput();
                                    ffgbVarC.b(ffezVar2, 1024L);
                                } catch (IOException e3) {
                                    ffezVar2.ac("Unable to read body: " + e3.toString());
                                }
                                try {
                                    socketCreateSocket.close();
                                } catch (IOException unused5) {
                                }
                                throw Status.p.withDescription(String.format(Locale.US, "Response returned from proxy was not successful (expected 2xx, got %d %s). Response body:\n%s", Integer.valueOf(i17), strSubstring2, ffezVar2.n())).asException();
                            }
                            socketCreateSocket.setSoTimeout(0);
                            fcpjVar3.c = socketCreateSocket;
                        } catch (NumberFormatException unused6) {
                            throw new ProtocolException("Unexpected status line: ".concat(strG));
                        }
                    } catch (IOException e4) {
                        e = e4;
                        socket = socketCreateSocket;
                        if (socket != null) {
                            fcdy.h(socket);
                        }
                        throw Status.p.withDescription("Failed trying to connect with proxy").d(e).asException();
                    }
                }
                fcpj fcpjVar4 = this.e;
                SSLSocketFactory sSLSocketFactory = fcpjVar4.w;
                if (sSLSocketFactory != null) {
                    HostnameVerifier hostnameVerifier = fcpjVar4.x;
                    Socket socket2 = fcpjVar4.c;
                    String str4 = fcpjVar4.f;
                    URI uriF = fcdy.f(str4);
                    String host = uriF.getHost() != null ? uriF.getHost() : str4;
                    URI uriF2 = fcdy.f(str4);
                    int port2 = uriF2.getPort() != -1 ? uriF2.getPort() : fcpjVar4.e.getPort();
                    fcqb fcqbVar = fcpjVar4.B;
                    int i18 = fcpq.b;
                    socket2.getClass();
                    fcqbVar.getClass();
                    SSLSocket sSLSocket = (SSLSocket) sSLSocketFactory.createSocket(socket2, host, port2, true);
                    String[] strArr2 = fcqbVar.c;
                    String[] strArr3 = strArr2 != null ? (String[]) fcqo.b(String.class, strArr2, sSLSocket.getEnabledCipherSuites()) : null;
                    String[] strArr4 = (String[]) fcqo.b(String.class, fcqbVar.d, sSLSocket.getEnabledProtocols());
                    fcqa fcqaVar = new fcqa(fcqbVar);
                    if (strArr3 == null) {
                        fcqaVar.a = null;
                    } else {
                        fcqaVar.a = (String[]) strArr3.clone();
                    }
                    if (strArr4 == null) {
                        list = null;
                        fcqaVar.b = null;
                    } else {
                        list = null;
                        fcqaVar.b = (String[]) strArr4.clone();
                    }
                    fcqb fcqbVar2 = new fcqb(fcqaVar);
                    sSLSocket.setEnabledProtocols(fcqbVar2.d);
                    String[] strArr5 = fcqbVar2.c;
                    if (strArr5 != null) {
                        sSLSocket.setEnabledCipherSuites(strArr5);
                    }
                    String strB = fcpo.b.b(sSLSocket, host, fcqbVar.e ? fcpq.a : list);
                    List list3 = fcpq.a;
                    fcqm fcqmVar3 = fcqm.HTTP_1_0;
                    if (!strB.equals(fcqmVar3.e)) {
                        fcqmVar3 = fcqm.HTTP_1_1;
                        if (!strB.equals(fcqmVar3.e)) {
                            fcqmVar3 = fcqm.HTTP_2;
                            if (!strB.equals(fcqmVar3.e)) {
                                fcqmVar3 = fcqm.SPDY_3;
                                if (!strB.equals(fcqmVar3.e)) {
                                    throw new IOException("Unexpected protocol: ".concat(strB));
                                }
                            }
                        }
                    }
                    ejwl.p(list3.contains(fcqmVar3), "Only " + String.valueOf(list3) + " are supported, but negotiated protocol is %s", strB);
                    if (!hostnameVerifier.verify((host.startsWith("[") && host.endsWith("]")) ? host.substring(1, host.length() - 1) : host, sSLSocket.getSession())) {
                        throw new SSLPeerUnverifiedException("Cannot verify hostname: ".concat(String.valueOf(host)));
                    }
                    fcpjVar4.d = sSLSocket.getSession();
                    fcpjVar4.c = sSLSocket;
                }
                fcpjVar4.c.setTcpNoDelay(true);
                fffvVar = new fffv(fffk.c(fcpjVar4.c));
                try {
                    fcom fcomVar = this.c;
                    fffz fffzVarA = fffk.a(fcpjVar4.c);
                    Socket socket3 = fcpjVar4.c;
                    ejwl.m(fcomVar.f == null, "AsyncSink's becomeConnected should only be called once.");
                    fcomVar.f = fffzVarA;
                    socket3.getClass();
                    fcomVar.g = socket3;
                    fbmu fbmuVar = new fbmu(fcpjVar4.r);
                    fbmuVar.b(fbpb.a, fcpjVar4.c.getRemoteSocketAddress());
                    fbmuVar.b(fbpb.b, fcpjVar4.c.getLocalSocketAddress());
                    fbmuVar.b(fbpb.c, fcpjVar4.d);
                    fbmuVar.b(fcdq.a, fcpjVar4.d == null ? fbsi.NONE : fbsi.PRIVACY_AND_INTEGRITY);
                    fcpjVar4.r = fbmuVar.a();
                    fcpjVar4.q = new fcph(fcpjVar4, new fcqx(fffvVar));
                    this.d.countDown();
                    synchronized (fcpjVar4.m) {
                        Socket socket4 = fcpjVar4.c;
                        socket4.getClass();
                        fcpjVar4.y = socket4;
                        SSLSession sSLSession = fcpjVar4.d;
                        if (sSLSession != null) {
                            sSLSession.getCipherSuite();
                            Certificate[] localCertificates = sSLSession.getLocalCertificates();
                            if (localCertificates != null) {
                                c = 0;
                                Certificate certificate = localCertificates[0];
                            } else {
                                c = 0;
                            }
                            try {
                                peerCertificates = sSLSession.getPeerCertificates();
                            } catch (SSLPeerUnverifiedException e5) {
                                fbpi.a.logp(Level.FINE, "io.grpc.InternalChannelz$Tls", "<init>", String.format("Peer cert not available for peerHost=%s", sSLSession.getPeerHost()), (Throwable) e5);
                            }
                            if (peerCertificates != null) {
                                Certificate certificate2 = peerCertificates[c];
                            }
                        }
                    }
                } catch (StatusException e6) {
                    e = e6;
                    this.e.l(0, fcqp.INTERNAL_ERROR, e.a);
                    fcpjVar = this.e;
                    fcphVar = new fcph(fcpjVar, new fcqx(fffvVar));
                    fcpjVar.q = fcphVar;
                    this.d.countDown();
                } catch (Exception e7) {
                    e = e7;
                    fcpj fcpjVar5 = this.e;
                    fcpjVar5.a(e);
                    fcpjVar = fcpjVar5;
                    fcphVar = new fcph(fcpjVar, new fcqx(fffvVar));
                    fcpjVar.q = fcphVar;
                    this.d.countDown();
                }
            } catch (StatusException e8) {
                e = e8;
                fffvVar = fffvVar;
                this.e.l(0, fcqp.INTERNAL_ERROR, e.a);
                fcpjVar = this.e;
                fcphVar = new fcph(fcpjVar, new fcqx(fffvVar));
                fcpjVar.q = fcphVar;
                this.d.countDown();
            } catch (Exception e9) {
                e = e9;
                fffvVar = fffvVar;
                fcpj fcpjVar52 = this.e;
                fcpjVar52.a(e);
                fcpjVar = fcpjVar52;
                fcphVar = new fcph(fcpjVar, new fcqx(fffvVar));
                fcpjVar.q = fcphVar;
                this.d.countDown();
            } catch (Throwable th2) {
                th = th2;
                fffvVar = fffvVar;
                fcpj fcpjVar22 = this.e;
                fcpjVar22.q = new fcph(fcpjVar22, new fcqx(fffvVar));
                this.d.countDown();
                throw th;
            }
        } catch (StatusException e10) {
            e = e10;
            fffvVar = fffvVar;
            this.e.l(0, fcqp.INTERNAL_ERROR, e.a);
            fcpjVar = this.e;
            fcphVar = new fcph(fcpjVar, new fcqx(fffvVar));
            fcpjVar.q = fcphVar;
            this.d.countDown();
        } catch (Exception e11) {
            e = e11;
            fffvVar = fffvVar;
            fcpj fcpjVar522 = this.e;
            fcpjVar522.a(e);
            fcpjVar = fcpjVar522;
            fcphVar = new fcph(fcpjVar, new fcqx(fffvVar));
            fcpjVar.q = fcphVar;
            this.d.countDown();
        } catch (Throwable th3) {
            th = th3;
            fffvVar = fffvVar;
            fcpj fcpjVar222 = this.e;
            fcpjVar222.q = new fcph(fcpjVar222, new fcqx(fffvVar));
            this.d.countDown();
            throw th;
        }
    }
}
