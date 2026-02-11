package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class cht implements bpu {
    public final lvy b;
    public boolean a = false;
    public final Object c = new Object();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cht(lvy lvyVar) {
        this.b = lvyVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bpu
    public final void a(Throwable th) {
        synchronized (this.c) {
            if (this.a) {
                return;
            }
            if (!(th instanceof ayw)) {
                bbs.b("CameraController", "Tap-to-focus failed.", th);
                this.b.j(new cjh(4));
            } else {
                bbs.b("CameraController", "Tap-to-focus canceled", th);
                this.b.j(new cjh(0));
                c();
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bpu
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        azz azzVar = (azz) obj;
        synchronized (this.c) {
            if (this.a) {
                return;
            }
            if (azzVar == null) {
                return;
            }
            StringBuilder sb = new StringBuilder("Tap-to-focus onSuccess: ");
            boolean z = azzVar.a;
            sb.append(z);
            bbs.a("CameraController", sb.toString());
            this.b.j(new cjh(true != z ? 3 : 2));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c() {
        synchronized (this.c) {
            this.a = true;
        }
    }
}
