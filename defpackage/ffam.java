package defpackage;

import java.io.IOException;
import java.net.ConnectException;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLPeerUnverifiedException;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class ffam extends ffby implements fexr {
    public static final /* synthetic */ int n = 0;
    public final fezl a;
    public Socket b;
    public Socket c;
    public feyk d;
    public feyz e;
    public ffcl f;
    public fffb g;
    public fffa h;
    public boolean i;
    public int j;
    public int k;
    public final List l;
    public long m;
    private boolean p;
    private int q;
    private int r;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ffam(fezl fezlVar) {
        fezlVar.getClass();
        this.a = fezlVar;
        this.k = 1;
        this.l = new ArrayList();
        this.m = Long.MAX_VALUE;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Socket a() {
        Socket socket = this.c;
        socket.getClass();
        return socket;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b() {
        Socket socket = this.b;
        if (socket != null) {
            fezr.s(socket);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final synchronized void c() {
        this.q++;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final synchronized void d() {
        this.p = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final synchronized void e() {
        this.i = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ffby
    public final void f(ffct ffctVar) {
        ffctVar.k(8, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final synchronized void g(ffaj ffajVar, IOException iOException) {
        if (iOException instanceof ffda) {
            int i = ((ffda) iOException).a;
            if (i == 8) {
                int i2 = this.r + 1;
                this.r = i2;
                if (i2 > 1) {
                    this.i = true;
                    this.j++;
                }
            } else if (i != 9 || !ffajVar.l) {
                this.i = true;
                this.j++;
            }
        } else if (!i() || (iOException instanceof ffbo)) {
            this.i = true;
            if (this.q == 0) {
                feyy feyyVar = ffajVar.a;
                fezl fezlVar = this.a;
                Proxy proxy = fezlVar.b;
                if (proxy.type() != Proxy.Type.DIRECT) {
                    fexe fexeVar = fezlVar.a;
                    fexeVar.h.connectFailed(fexeVar.i.f(), proxy.address(), iOException);
                }
                feyyVar.z.b(fezlVar);
                this.j++;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:48:0x009f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean h(fexe fexeVar, List list) {
        feyk feykVar;
        byte[] bArr = fezr.a;
        if (this.l.size() < this.k && !this.i) {
            fezl fezlVar = this.a;
            fexe fexeVar2 = fezlVar.a;
            if (fexeVar2.a(fexeVar)) {
                feyq feyqVar = fexeVar.i;
                feyq feyqVar2 = fexeVar2.i;
                String str = feyqVar.c;
                String str2 = feyqVar2.c;
                if (fdbq.f(str, str2)) {
                    return true;
                }
                if (this.f != null && list != null && !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        fezl fezlVar2 = (fezl) it.next();
                        if (fezlVar2.b.type() == Proxy.Type.DIRECT && fezlVar.b.type() == Proxy.Type.DIRECT && fdbq.f(fezlVar.c, fezlVar2.c)) {
                            if (fexeVar.d == ffeb.a && feyqVar.d == feyqVar2.d) {
                                if (!fdbq.f(str, str2)) {
                                    if (!this.p && (feykVar = this.d) != null) {
                                        List listA = feykVar.a();
                                        if (!listA.isEmpty()) {
                                            Object obj = listA.get(0);
                                            obj.getClass();
                                            if (ffeb.b(str, (X509Certificate) obj)) {
                                                try {
                                                    fexn fexnVar = fexeVar.e;
                                                    fexnVar.getClass();
                                                    feyk feykVar2 = this.d;
                                                    feykVar2.getClass();
                                                    feykVar2.a().getClass();
                                                    fexnVar.b();
                                                    return true;
                                                } catch (SSLPeerUnverifiedException unused) {
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean i() {
        return this.f != null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void j(int i, int i2) throws IOException {
        Socket socket;
        int i3;
        fezl fezlVar = this.a;
        Proxy proxy = fezlVar.b;
        Proxy.Type type = proxy.type();
        if (type != null && ((i3 = ffal.a[type.ordinal()]) == 1 || i3 == 2)) {
            socket = fezlVar.a.b.createSocket();
            socket.getClass();
        } else {
            socket = new Socket(proxy);
        }
        this.b = socket;
        socket.setSoTimeout(i2);
        try {
            ffdi.b.g(socket, fezlVar.c, i);
            try {
                this.g = new fffv(fffk.c(socket));
                this.h = fffl.a(fffk.a(socket));
            } catch (NullPointerException e) {
                if (fdbq.f(e.getMessage(), "throw with null exception")) {
                    throw new IOException(e);
                }
            }
        } catch (ConnectException e2) {
            InetSocketAddress inetSocketAddress = this.a.c;
            Objects.toString(inetSocketAddress);
            ConnectException connectException = new ConnectException("Failed to connect to ".concat(inetSocketAddress.toString()));
            connectException.initCause(e2);
            throw connectException;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ffby
    public final synchronized void k(ffcz ffczVar) {
        ffczVar.getClass();
        this.k = ffczVar.d();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void l() {
        this.i = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void m() throws SocketException {
        Socket socket = this.c;
        socket.getClass();
        fffb fffbVar = this.g;
        fffbVar.getClass();
        fffa fffaVar = this.h;
        fffaVar.getClass();
        socket.setSoTimeout(0);
        ffaa ffaaVar = ffaa.a;
        ffbw ffbwVar = new ffbw(ffaaVar);
        ffbwVar.b = socket;
        ffbwVar.c = fezr.e + " " + this.a.a.i.c;
        ffbwVar.d = fffbVar;
        ffbwVar.e = fffaVar;
        ffbwVar.f = this;
        ffcl ffclVar = new ffcl(ffbwVar);
        this.f = ffclVar;
        this.k = ffcl.a.d();
        ffaaVar.getClass();
        ffcu ffcuVar = ffclVar.u;
        ffcuVar.b();
        ffcz ffczVar = ffclVar.q;
        ffcuVar.h(ffczVar);
        if (ffczVar.c() != 65535) {
            ffcuVar.i(0, r2 - 65535);
        }
        ffaaVar.a().f(new fezw(ffclVar.d, ffclVar.v));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        feyk feykVar = this.d;
        String str = feykVar != null ? feykVar.b : "none";
        fezl fezlVar = this.a;
        feyz feyzVar = this.e;
        StringBuilder sb = new StringBuilder("Connection{");
        feyq feyqVar = fezlVar.a.i;
        sb.append(feyqVar.c);
        sb.append(":");
        sb.append(feyqVar.d);
        sb.append(", proxy=");
        sb.append(fezlVar.b);
        sb.append(" hostAddress=");
        sb.append(fezlVar.c);
        sb.append(" cipherSuite=");
        sb.append(str);
        sb.append(" protocol=");
        sb.append(feyzVar);
        sb.append("}");
        return sb.toString();
    }
}
