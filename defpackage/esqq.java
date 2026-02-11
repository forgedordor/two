package defpackage;

import java.util.ArrayDeque;
import java.util.Queue;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class esqq extends fbnh {
    public final Object a = new Object();
    public final Queue b = new ArrayDeque();
    public fbnh c;
    final /* synthetic */ fbnd d;
    final /* synthetic */ fbrk e;
    final /* synthetic */ fbnc f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public esqq(fbnd fbndVar, fbrk fbrkVar, fbnc fbncVar) {
        this.d = fbndVar;
        this.e = fbrkVar;
        this.f = fbncVar;
        this.c = fbndVar.a(fbrkVar, fbncVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fbnh
    public final void a(final fbng fbngVar, fbrg fbrgVar) {
        synchronized (this.a) {
            final fbrg fbrgVar2 = new fbrg();
            fbrgVar2.g(fbrgVar);
            this.b.add(new Runnable() { // from class: esqo
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.b().a(fbngVar, fbrgVar2);
                }
            });
            b().a(new esqp(this, fbngVar), fbrgVar);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final fbnh b() {
        fbnh fbnhVar;
        synchronized (this.a) {
            fbnhVar = this.c;
        }
        return fbnhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fbnh
    public final void c(final String str, final Throwable th) {
        synchronized (this.a) {
            this.b.add(new Runnable() { // from class: esqm
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.b().c(str, th);
                }
            });
            b().c(str, th);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fbnh
    public final void d() {
        synchronized (this.a) {
            this.b.add(new Runnable() { // from class: esqk
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.b().d();
                }
            });
            b().d();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fbnh
    public final void e(final int i) {
        synchronized (this.a) {
            this.b.add(new Runnable() { // from class: esql
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.b().e(i);
                }
            });
            b().e(i);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fbnh
    public final void f(final Object obj) {
        synchronized (this.a) {
            this.b.add(new Runnable() { // from class: esqn
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.b().f(obj);
                }
            });
            b().f(obj);
        }
    }
}
