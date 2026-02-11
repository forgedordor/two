package defpackage;

import io.grpc.Status;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class estg extends fbng {
    public final fbng a;
    private final eiik b = eiik.b();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public estg(fbng fbngVar) {
        this.a = fbngVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void e(Runnable runnable) {
        if (eidc.v()) {
            runnable.run();
        } else {
            eiik.d(this.b, runnable).run();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fbng
    public final void a(final Status status, final fbrg fbrgVar) {
        e(new Runnable() { // from class: este
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                this.a.a.a(status, fbrgVar);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fbng
    public final void b(final fbrg fbrgVar) {
        e(new Runnable() { // from class: estc
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                this.a.a.b(fbrgVar);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fbng
    public final void c(final Object obj) {
        e(new Runnable() { // from class: estf
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                this.a.a.c(obj);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fbng
    public final void d() {
        final fbng fbngVar = this.a;
        fbngVar.getClass();
        e(new Runnable() { // from class: estd
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                fbngVar.d();
            }
        });
    }
}
