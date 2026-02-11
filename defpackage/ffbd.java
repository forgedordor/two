package defpackage;

import androidx.car.app.model.Alert;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import java.util.List;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocketFactory;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class ffbd implements feyr {
    private final feyy a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ffbd(feyy feyyVar) {
        this.a = feyyVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean b(IOException iOException, ffaj ffajVar, fezb fezbVar, boolean z) {
        ffas ffasVar;
        ffam ffamVar;
        fezf fezfVar;
        if (!this.a.g) {
            return false;
        }
        if ((z && (((fezfVar = fezbVar.d) != null && fezfVar.d()) || (iOException instanceof FileNotFoundException))) || (iOException instanceof ProtocolException) || (!(iOException instanceof InterruptedIOException) ? !(((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException)) : (iOException instanceof SocketTimeoutException) && !z)) {
            return false;
        }
        ffaf ffafVar = ffajVar.f;
        ffafVar.getClass();
        int i = ffafVar.f;
        if (i != 0) {
            if (ffafVar.i == null) {
                fezl fezlVar = null;
                if (i <= 1 && ffafVar.g <= 1 && ffafVar.h <= 0 && (ffamVar = ffafVar.c.g) != null) {
                    synchronized (ffamVar) {
                        if (ffamVar.j == 0) {
                            fezl fezlVar2 = ffamVar.a;
                            if (fezr.u(fezlVar2.a.i, ffafVar.b.i)) {
                                fezlVar = fezlVar2;
                            }
                        }
                    }
                }
                if (fezlVar != null) {
                    ffafVar.i = fezlVar;
                } else {
                    ffar ffarVar = ffafVar.d;
                    if ((ffarVar == null || !ffarVar.b()) && (ffasVar = ffafVar.e) != null && !ffasVar.a()) {
                    }
                }
            }
            return true;
        }
        if (ffafVar.g != 0 || ffafVar.h != 0) {
            i = 0;
            if (ffafVar.i == null) {
            }
            return true;
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final int c(fezh fezhVar, int i) {
        String strB = fezh.b(fezhVar, "Retry-After");
        return strB == null ? i : new fdgl("\\d+").e(strB) ? Integer.valueOf(strB).intValue() : Alert.DURATION_SHOW_INDEFINITELY;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x0201, code lost:
    
        r10.j(false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x0205, code lost:
    
        return r8;
     */
    /* JADX WARN: Removed duplicated region for block: B:107:0x019b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01a9 A[Catch: all -> 0x0246, TryCatch #1 {all -> 0x0246, blocks: (B:18:0x0075, B:20:0x0079, B:22:0x007f, B:24:0x0094, B:25:0x009b, B:26:0x00a2, B:27:0x00a3, B:29:0x00a8, B:31:0x00b4, B:44:0x00d6, B:46:0x00db, B:49:0x00e3, B:51:0x00e7, B:54:0x00ef, B:56:0x00f3, B:59:0x00f8, B:123:0x01d8, B:125:0x01dc, B:127:0x01e2, B:129:0x01e6, B:133:0x01f5, B:134:0x0200, B:62:0x0100, B:65:0x010e, B:66:0x0115, B:67:0x0116, B:69:0x011a, B:72:0x011f, B:75:0x0129, B:77:0x012d, B:81:0x0136, B:83:0x014e, B:87:0x0157, B:90:0x015e, B:93:0x0167, B:96:0x0170, B:98:0x0182, B:105:0x0193, B:109:0x019f, B:116:0x01b2, B:118:0x01c3, B:120:0x01c9, B:121:0x01ce, B:112:0x01a9, B:114:0x01ad, B:152:0x023e, B:153:0x0245, B:139:0x0208, B:141:0x0212, B:143:0x021c, B:144:0x021f, B:146:0x0221, B:148:0x022b, B:150:0x0238, B:151:0x023d), top: B:166:0x0075, inners: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01b2 A[Catch: all -> 0x0246, TryCatch #1 {all -> 0x0246, blocks: (B:18:0x0075, B:20:0x0079, B:22:0x007f, B:24:0x0094, B:25:0x009b, B:26:0x00a2, B:27:0x00a3, B:29:0x00a8, B:31:0x00b4, B:44:0x00d6, B:46:0x00db, B:49:0x00e3, B:51:0x00e7, B:54:0x00ef, B:56:0x00f3, B:59:0x00f8, B:123:0x01d8, B:125:0x01dc, B:127:0x01e2, B:129:0x01e6, B:133:0x01f5, B:134:0x0200, B:62:0x0100, B:65:0x010e, B:66:0x0115, B:67:0x0116, B:69:0x011a, B:72:0x011f, B:75:0x0129, B:77:0x012d, B:81:0x0136, B:83:0x014e, B:87:0x0157, B:90:0x015e, B:93:0x0167, B:96:0x0170, B:98:0x0182, B:105:0x0193, B:109:0x019f, B:116:0x01b2, B:118:0x01c3, B:120:0x01c9, B:121:0x01ce, B:112:0x01a9, B:114:0x01ad, B:152:0x023e, B:153:0x0245, B:139:0x0208, B:141:0x0212, B:143:0x021c, B:144:0x021f, B:146:0x0221, B:148:0x022b, B:150:0x0238, B:151:0x023d), top: B:166:0x0075, inners: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0157 A[Catch: all -> 0x0246, TryCatch #1 {all -> 0x0246, blocks: (B:18:0x0075, B:20:0x0079, B:22:0x007f, B:24:0x0094, B:25:0x009b, B:26:0x00a2, B:27:0x00a3, B:29:0x00a8, B:31:0x00b4, B:44:0x00d6, B:46:0x00db, B:49:0x00e3, B:51:0x00e7, B:54:0x00ef, B:56:0x00f3, B:59:0x00f8, B:123:0x01d8, B:125:0x01dc, B:127:0x01e2, B:129:0x01e6, B:133:0x01f5, B:134:0x0200, B:62:0x0100, B:65:0x010e, B:66:0x0115, B:67:0x0116, B:69:0x011a, B:72:0x011f, B:75:0x0129, B:77:0x012d, B:81:0x0136, B:83:0x014e, B:87:0x0157, B:90:0x015e, B:93:0x0167, B:96:0x0170, B:98:0x0182, B:105:0x0193, B:109:0x019f, B:116:0x01b2, B:118:0x01c3, B:120:0x01c9, B:121:0x01ce, B:112:0x01a9, B:114:0x01ad, B:152:0x023e, B:153:0x0245, B:139:0x0208, B:141:0x0212, B:143:0x021c, B:144:0x021f, B:146:0x0221, B:148:0x022b, B:150:0x0238, B:151:0x023d), top: B:166:0x0075, inners: #4 }] */
    @Override // defpackage.feyr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final fezh a(ffba ffbaVar) {
        ffae ffaeVar;
        fezl fezlVar;
        String strB;
        feyq feyqVar;
        feyq feyqVarJ;
        boolean z;
        fezf fezfVar;
        fezf fezfVar2;
        fezh fezhVar;
        SSLSocketFactory sSLSocketFactoryA;
        HostnameVerifier hostnameVerifier;
        fexn fexnVar;
        fcvo fcvoVar = fcvo.a;
        fezb fezbVarA = ffbaVar.c;
        fezh fezhVar2 = null;
        int i = 0;
        List listAi = fcvoVar;
        while (true) {
            boolean z2 = true;
            while (true) {
                ffaj ffajVar = ffbaVar.a;
                fezbVarA.getClass();
                if (ffajVar.h != null) {
                    throw new IllegalStateException("Check failed.");
                }
                synchronized (ffajVar) {
                    if (ffajVar.j) {
                        throw new IllegalStateException("cannot make a new request because the previous response is still open: please call response.close()");
                    }
                    if (ffajVar.i) {
                        throw new IllegalStateException("Check failed.");
                    }
                }
                if (z2) {
                    ffao ffaoVar = ffajVar.c;
                    feyq feyqVar2 = fezbVarA.a;
                    if (feyqVar2.h) {
                        feyy feyyVar = ffajVar.a;
                        fexn fexnVar2 = feyyVar.u;
                        HostnameVerifier hostnameVerifier2 = feyyVar.t;
                        sSLSocketFactoryA = feyyVar.a();
                        fexnVar = fexnVar2;
                        hostnameVerifier = hostnameVerifier2;
                    } else {
                        sSLSocketFactoryA = null;
                        hostnameVerifier = null;
                        fexnVar = null;
                    }
                    String str = feyqVar2.c;
                    int i2 = feyqVar2.d;
                    feyy feyyVar2 = ffajVar.a;
                    ffajVar.f = new ffaf(ffaoVar, new fexe(str, i2, feyyVar2.k, feyyVar2.o, sSLSocketFactoryA, hostnameVerifier, fexnVar, feyyVar2.n, feyyVar2.l, feyyVar2.s, feyyVar2.r, feyyVar2.m), ffajVar);
                }
                try {
                    if (ffajVar.l) {
                        throw new IOException("Canceled");
                    }
                    try {
                        fezh fezhVarB = ffbaVar.b(fezbVarA);
                        if (fezhVar2 != null) {
                            fezg fezgVar = new fezg(fezhVarB);
                            fezg fezgVar2 = new fezg(fezhVar2);
                            fezgVar2.f = null;
                            fezh fezhVarA = fezgVar2.a();
                            if (fezhVarA.g != null) {
                                throw new IllegalArgumentException("priorResponse.body != null");
                            }
                            fezgVar.i = fezhVarA;
                            fezhVarB = fezgVar.a();
                        }
                        fezhVar2 = fezhVarB;
                        ffae ffaeVar2 = ffajVar.h;
                        if (ffaeVar2 != null) {
                            fezlVar = ffaeVar2.e.a;
                            ffaeVar = ffaeVar2;
                        } else {
                            ffaeVar = null;
                            fezlVar = null;
                        }
                        int i3 = fezhVar2.d;
                        fezb fezbVar = fezhVar2.a;
                        String str2 = fezbVar.b;
                        if (i3 == 307 || i3 == 308) {
                            if (this.a.i && (strB = fezh.b(fezhVar2, "Location")) != null && (feyqVarJ = (feyqVar = fezbVar.a).j(strB)) != null) {
                                fdbq.f(feyqVarJ.b, feyqVar.b);
                                feza fezaVar = new feza(fezbVar);
                                if (ffaz.a(str2)) {
                                    if (fdbq.f(str2, "PROPFIND") || i3 == 308) {
                                        z = true;
                                        if (fdbq.f(str2, "PROPFIND") || i3 == 308 || i3 == 307) {
                                            fezaVar.e(str2, !z ? fezbVar.d : null);
                                        } else {
                                            fezaVar.e("GET", null);
                                        }
                                        if (!z) {
                                            fezaVar.f("Transfer-Encoding");
                                            fezaVar.f("Content-Length");
                                            fezaVar.f(ffho.a);
                                        }
                                    } else if (i3 == 307) {
                                        i3 = 307;
                                        z = true;
                                        if (fdbq.f(str2, "PROPFIND")) {
                                            fezaVar.e(str2, !z ? fezbVar.d : null);
                                            if (!z) {
                                            }
                                        }
                                    } else {
                                        z = false;
                                        if (fdbq.f(str2, "PROPFIND")) {
                                        }
                                    }
                                }
                                if (!fezr.u(feyqVar, feyqVarJ)) {
                                    fezaVar.f("Authorization");
                                }
                                fezaVar.h(feyqVarJ);
                                fezbVarA = fezaVar.a();
                            }
                        } else if (i3 != 401) {
                            if (i3 == 421) {
                                fezf fezfVar3 = fezbVar.d;
                                if ((fezfVar3 == null || !fezfVar3.d()) && ffaeVar != null) {
                                    String str3 = ffaeVar.b.b.i.c;
                                    ffam ffamVar = ffaeVar.e;
                                    if (!fdbq.f(str3, ffamVar.a.a.i.c)) {
                                        ffamVar.d();
                                    }
                                }
                            } else if (i3 != 503) {
                                if (i3 == 407) {
                                    fezlVar.getClass();
                                    if (fezlVar.b.type() != Proxy.Type.HTTP) {
                                        throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                                    }
                                } else if (i3 != 408) {
                                    switch (i3) {
                                    }
                                } else {
                                    if (!this.a.g || (((fezfVar2 = fezbVar.d) != null && fezfVar2.d()) || (((fezhVar = fezhVar2.j) != null && fezhVar.d == 408) || c(fezhVar2, 0) > 0))) {
                                    }
                                }
                            } else {
                                fezh fezhVar3 = fezhVar2.j;
                                fezbVarA = ((fezhVar3 == null || fezhVar3.d != 503) && c(fezhVar2, Alert.DURATION_SHOW_INDEFINITELY) == 0) ? fezbVar : null;
                            }
                        }
                        if (fezbVarA != null && ((fezfVar = fezbVarA.d) == null || !fezfVar.d())) {
                            fezk fezkVar = fezhVar2.g;
                            if (fezkVar != null) {
                                fezr.r(fezkVar);
                            }
                            i++;
                            if (i > 20) {
                                throw new ProtocolException(a.g(i, "Too many follow-up requests: "));
                            }
                        }
                    } catch (ffaq e) {
                        if (!b(e.b, ffajVar, fezbVarA, false)) {
                            IOException iOException = e.a;
                            fezr.F(iOException, listAi);
                            throw iOException;
                        }
                        listAi = fcva.ai(listAi, e.a);
                        ffajVar.j(true);
                        z2 = false;
                    } catch (IOException e2) {
                        if (!b(e2, ffajVar, fezbVarA, !(e2 instanceof ffbo))) {
                            fezr.F(e2, listAi);
                            throw e2;
                        }
                        listAi = fcva.ai(listAi, e2);
                        ffajVar.j(true);
                        z2 = false;
                    }
                } finally {
                    ffajVar.j(true);
                }
            }
        }
    }
}
