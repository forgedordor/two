package defpackage;

import io.grpc.Status;
import java.util.ArrayList;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fcbv extends fbng {
    public final fbng a;
    public volatile boolean b;
    public List c = new ArrayList();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fcbv(fbng fbngVar) {
        this.a = fbngVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void e(Runnable runnable) {
        synchronized (this) {
            if (this.b) {
                runnable.run();
            } else {
                this.c.add(runnable);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fbng
    public final void a(Status status, fbrg fbrgVar) {
        e(new fcbt(this, status, fbrgVar));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fbng
    public final void b(fbrg fbrgVar) {
        if (this.b) {
            this.a.b(fbrgVar);
        } else {
            e(new fcbr(this, fbrgVar));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fbng
    public final void c(Object obj) {
        if (this.b) {
            this.a.c(obj);
        } else {
            e(new fcbs(this, obj));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fbng
    public final void d() {
        if (this.b) {
            this.a.d();
        } else {
            e(new fcbu(this));
        }
    }
}
