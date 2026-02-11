package defpackage;

import io.grpc.Status;
import io.grpc.StatusException;
import java.io.InputStream;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fbxe implements fcan {
    private final fbvx a;
    private final fbwn b;
    private InputStream c;
    private fbol d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fbxe(fbvx fbvxVar, fbwn fbwnVar) {
        this.a = fbvxVar;
        this.b = fbwnVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcan
    public final fbmw a() {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcan
    public final void c(Status status) {
        fbvx fbvxVar = this.a;
        synchronized (fbvxVar) {
            fbvxVar.i(status);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcan
    public final void e() {
        try {
            fbwn fbwnVar = this.b;
            synchronized (fbwnVar) {
                fbol fbolVar = this.d;
                if (fbolVar != null) {
                    fbwnVar.c(fbolVar);
                }
                fbwnVar.e();
                InputStream inputStream = this.c;
                if (inputStream != null) {
                    fbwnVar.d(inputStream);
                }
                fbwnVar.f();
                fbwnVar.g();
            }
        } catch (StatusException e) {
            fbvx fbvxVar = this.a;
            synchronized (fbvxVar) {
                fbvxVar.h(e.a);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcmn
    public final void g(int i) {
        fbvx fbvxVar = this.a;
        synchronized (fbvxVar) {
            fbvxVar.n(i);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcan
    public final void i(fbol fbolVar) {
        this.d = fbolVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcan
    public final void m(fcap fcapVar) {
        fbvx fbvxVar = this.a;
        synchronized (fbvxVar) {
            fbvxVar.l(this.b, fcapVar);
        }
        if (this.b.h()) {
            fcapVar.e();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcmn
    public final void n(InputStream inputStream) {
        if (this.c == null) {
            this.c = inputStream;
            return;
        }
        fbvx fbvxVar = this.a;
        synchronized (fbvxVar) {
            fbvxVar.h(Status.o.withDescription("too many messages"));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcmn
    public final boolean o() {
        return this.b.h();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        fbwn fbwnVar = this.b;
        return "SingleMessageClientStream[" + this.a.toString() + "/" + fbwnVar.toString() + "]";
    }

    @Override // defpackage.fcmn
    public final void d() {
    }

    @Override // defpackage.fcmn
    public final void f() {
    }

    @Override // defpackage.fcan
    public final void b(fceg fcegVar) {
    }

    @Override // defpackage.fcmn
    public final void h(fbnr fbnrVar) {
    }

    @Override // defpackage.fcan
    public final void j(fboo fbooVar) {
    }

    @Override // defpackage.fcan
    public final void k(int i) {
    }

    @Override // defpackage.fcan
    public final void l(int i) {
    }
}
