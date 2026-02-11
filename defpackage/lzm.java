package defpackage;

import android.os.SystemClock;

/* compiled from: PG */
/* loaded from: classes.dex */
final class lzm extends lzt implements Runnable {
    boolean a;
    final /* synthetic */ lzn b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public lzm(lzn lznVar) {
        this.b = lznVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.lzt
    protected final Object a() {
        try {
            return this.b.b();
        } catch (laj e) {
            if (f()) {
                return null;
            }
            throw e;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.lzt
    protected final void b(Object obj) {
        this.b.c(this, obj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.lzt
    protected final void c(Object obj) {
        lzn lznVar = this.b;
        if (lznVar.a != this) {
            lznVar.c(this, obj);
            return;
        }
        if (lznVar.e) {
            lznVar.e(obj);
            return;
        }
        lznVar.i();
        SystemClock.uptimeMillis();
        lznVar.a = null;
        lznVar.j(obj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        this.a = false;
        this.b.d();
    }
}
