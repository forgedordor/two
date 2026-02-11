package defpackage;

import j$.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fbwy extends fbsl {
    private final ConcurrentLinkedQueue b = new ConcurrentLinkedQueue();
    public final AtomicReference a = new AtomicReference(null);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fbsl
    public final void a() {
        this.b.offer(new fbwx() { // from class: fbwv
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fbwx
            public final void a(fbsl fbslVar) {
                fbslVar.a();
            }
        });
        f();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fbsl
    public final void b() {
        this.b.offer(new fbwx() { // from class: fbwt
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fbwx
            public final void a(fbsl fbslVar) {
                fbslVar.b();
            }
        });
        f();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fbsl
    public final void c() {
        this.b.offer(new fbwx() { // from class: fbws
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fbwx
            public final void a(fbsl fbslVar) {
                fbslVar.c();
            }
        });
        f();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fbsl
    public final void d(final Object obj) {
        this.b.offer(new fbwx() { // from class: fbww
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fbwx
            public final void a(fbsl fbslVar) {
                fbslVar.d(obj);
            }
        });
        f();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fbsl
    public final void e() {
        this.b.offer(new fbwx() { // from class: fbwu
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fbwx
            public final void a(fbsl fbslVar) {
                fbslVar.e();
            }
        });
        f();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f() {
        fbsl fbslVar = (fbsl) this.a.get();
        if (fbslVar == null) {
            return;
        }
        synchronized (this) {
            while (true) {
                fbwx fbwxVar = (fbwx) this.b.poll();
                if (fbwxVar != null) {
                    fbwxVar.a(fbslVar);
                }
            }
        }
    }
}
