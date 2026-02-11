package defpackage;

import io.grpc.Status;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class essq extends fbng {
    public final fbng a;
    boolean b = false;
    final /* synthetic */ essu c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public essq(essu essuVar, fbng fbngVar) {
        this.c = essuVar;
        this.a = fbngVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fbng
    public final void a(final Status status, final fbrg fbrgVar) {
        this.c.a.execute(new Runnable() { // from class: essn
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                Status status2 = status;
                fbrg fbrgVar2 = fbrgVar;
                essq essqVar = this.a;
                if (essqVar.b) {
                    return;
                }
                try {
                    essqVar.a.a(status2, fbrgVar2);
                } finally {
                    essqVar.b = true;
                    essqVar.c.h.a();
                }
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fbng
    public final void b(final fbrg fbrgVar) {
        this.c.a.execute(new Runnable() { // from class: essm
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                essq essqVar = this.a;
                if (essqVar.b) {
                    return;
                }
                essqVar.a.b(fbrgVar);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fbng
    public final void c(final Object obj) {
        this.c.a.execute(new Runnable() { // from class: esso
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                essq essqVar = this.a;
                if (essqVar.b) {
                    return;
                }
                essqVar.a.c(obj);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fbng
    public final void d() {
        this.c.a.execute(new Runnable() { // from class: essp
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                essq essqVar = this.a;
                if (essqVar.b) {
                    return;
                }
                essqVar.a.d();
            }
        });
    }
}
