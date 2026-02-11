package defpackage;

import io.grpc.Status;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Map;
import java.util.logging.Level;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fcoz implements fbzc {
    final /* synthetic */ fcpb a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fcoz(fcpb fcpbVar) {
        this.a = fcpbVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fbzc
    public final void a(Status status) {
        int i = fcsr.a;
        fcpa fcpaVar = this.a.f;
        int i2 = fcpa.z;
        synchronized (fcpaVar.a) {
            fcpaVar.r(status, true, null);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fbzc
    public final void b(fcmv fcmvVar, boolean z, boolean z2, int i) {
        ffez ffezVar;
        int i2 = fcsr.a;
        if (fcmvVar == null) {
            ffezVar = fcpb.a;
        } else {
            ffezVar = ((fcpr) fcmvVar).a;
            int i3 = (int) ffezVar.b;
            if (i3 > 0) {
                this.a.w(i3);
            }
        }
        fcpb fcpbVar = this.a;
        fcpa fcpaVar = fcpbVar.f;
        int i4 = fcpa.z;
        synchronized (fcpaVar.a) {
            if (!fcpaVar.f) {
                if (fcpaVar.u) {
                    fcpaVar.c.hO(ffezVar, (int) ffezVar.b);
                    fcpaVar.d |= z;
                    fcpaVar.e |= z2;
                } else {
                    ejwl.m(fcpaVar.x != -1, "streamId should be set");
                    fcpaVar.h.a(z, fcpaVar.w, ffezVar, z2);
                }
            }
            fcmu fcmuVar = fcpbVar.r;
            if (i != 0) {
                fcmuVar.g += i;
                fcmuVar.b.a();
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0152 A[Catch: all -> 0x016a, TryCatch #0 {, blocks: (B:4:0x0015, B:6:0x0043, B:8:0x004e, B:9:0x0081, B:11:0x0084, B:13:0x0090, B:15:0x0098, B:16:0x00a8, B:17:0x00ab, B:19:0x00b2, B:50:0x0168, B:20:0x00c0, B:22:0x00c6, B:24:0x00ce, B:26:0x00d6, B:41:0x013b, B:43:0x0141, B:45:0x0145, B:27:0x00dd, B:29:0x00ed, B:31:0x0100, B:33:0x0106, B:35:0x010a, B:36:0x011f, B:38:0x0125, B:40:0x0137, B:30:0x00f0, B:46:0x0152, B:48:0x015c, B:49:0x0165, B:7:0x0049), top: B:55:0x0015 }] */
    @Override // defpackage.fbzc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(fbrg fbrgVar) {
        Status status;
        int i = fcsr.a;
        fcpb fcpbVar = this.a;
        String strV = a.v(fcpbVar.b.b, "/");
        fcpa fcpaVar = fcpbVar.f;
        int i2 = fcpa.z;
        synchronized (fcpaVar.a) {
            fcpb fcpbVar2 = fcpaVar.y;
            String str = fcpbVar2.e;
            String str2 = fcpbVar2.c;
            fcpj fcpjVar = fcpaVar.i;
            SSLSocketFactory sSLSocketFactory = fcpjVar.w;
            fcqr fcqrVar = fcoq.a;
            fbrgVar.getClass();
            str.getClass();
            fbrgVar.f(fcdy.h);
            fbrgVar.f(fcdy.i);
            fbrb fbrbVar = fcdy.j;
            fbrgVar.f(fbrbVar);
            Charset charset = fbpp.a;
            ArrayList arrayList = new ArrayList(fbrgVar.e + 7);
            if (sSLSocketFactory == null) {
                arrayList.add(fcoq.b);
            } else {
                arrayList.add(fcoq.a);
            }
            arrayList.add(fcoq.c);
            arrayList.add(new fcqr(fcqr.e, str));
            arrayList.add(new fcqr(fcqr.c, strV));
            arrayList.add(new fcqr(fbrbVar.a, str2));
            arrayList.add(fcoq.e);
            arrayList.add(fcoq.f);
            byte[][] bArrA = fcmr.a(fbrgVar);
            for (int i3 = 0; i3 < bArrA.length; i3 += 2) {
                fffd fffdVarF = fffd.f(bArrA[i3]);
                if (fffdVarF.b() != 0 && fffdVarF.a(0) != 58) {
                    arrayList.add(new fcqr(fffdVarF, fffd.f(bArrA[i3 + 1])));
                }
            }
            fcpaVar.b = arrayList;
            Status status2 = fcpjVar.s;
            if (status2 == null) {
                if ((fcpjVar.y instanceof SSLSocket) && !str.equals(fcpjVar.f)) {
                    Map map = fcpjVar.J;
                    if (map.containsKey(str)) {
                        status = (Status) map.get(str);
                    } else {
                        Status statusWithDescription = fcpjVar.x.verify(str, ((SSLSocket) fcpjVar.y).getSession()) ? Status.b : Status.p.withDescription(String.format("HostNameVerifier verification failed for authority '%s'", str));
                        if (!statusWithDescription.f() && !fcpj.b) {
                            fcpj.a.logp(Level.WARNING, "io.grpc.okhttp.OkHttpClientTransport", "verifyAuthority", String.format("HostNameVerifier verification failed for authority '%s'. This will be an error in the future.", str));
                        }
                        Status statusWithDescription2 = statusWithDescription.f() ? Status.p.withDescription(String.format("Could not verify authority '%s' for the rpc with no X509TrustManager available", str)) : statusWithDescription;
                        map.put(str, statusWithDescription2);
                        status = statusWithDescription2;
                    }
                    if (!status.f() && fcpj.b) {
                        fcpbVar2.f.k(status, fcao.PROCESSED, true, new fbrg());
                    }
                } else if (fcpjVar.n.size() >= fcpjVar.z) {
                    fcpjVar.A.add(fcpbVar2);
                    fcpjVar.k(fcpbVar2);
                } else {
                    fcpjVar.m(fcpbVar2);
                }
            }
            fcpbVar2.f.k(status2, fcao.MISCARRIED, true, new fbrg());
        }
    }
}
