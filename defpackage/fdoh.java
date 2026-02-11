package defpackage;

import java.util.Objects;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fdoh extends fdzf {
    private final fdnw c;
    private final fdhv d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fdoh(long j, fdoh fdohVar, fdnw fdnwVar, int i) {
        super(j, fdohVar, i);
        this.c = fdnwVar;
        int i2 = fdny.b;
        this.d = new fdhv(i2 + i2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdzf
    public final int a() {
        return fdny.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object b(int i, Object obj) {
        return this.d.a(i + i + 1).a(obj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object c(int i) {
        return this.d.a(i + i).a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object d(int i) {
        return this.d.a(i + i + 1).a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object e(int i) {
        Object objC = c(i);
        g(i);
        return objC;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final fdnw f() {
        fdnw fdnwVar = this.c;
        fdnwVar.getClass();
        return fdnwVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void g(int i) {
        i(i, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void h(int i, boolean z) {
        if (z) {
            f().w((this.b * fdny.b) + i);
        }
        t();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void i(int i, Object obj) {
        this.d.a(i + i).b(obj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void j(int i, Object obj) {
        this.d.a(i + i + 1).c(obj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean k(int i, Object obj, Object obj2) {
        return this.d.a(i + i + 1).d(obj, obj2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x004b, code lost:
    
        g(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x004e, code lost:
    
        if (r1 == false) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0050, code lost:
    
        f();
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0053, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:?, code lost:
    
        return;
     */
    @Override // defpackage.fdzf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l(int i) {
        int i2 = fdny.b;
        boolean z = i >= i2;
        if (z) {
            i -= i2;
        }
        c(i);
        while (true) {
            Object objD = d(i);
            if ((objD instanceof fdne) || (objD instanceof fdox)) {
                if (k(i, objD, z ? fdny.j : fdny.k)) {
                    g(i);
                    h(i, !z);
                    if (z) {
                        f();
                        return;
                    }
                    return;
                }
            } else {
                if (objD == fdny.j || objD == fdny.k) {
                    break;
                }
                if (objD != fdny.g && objD != fdny.f) {
                    if (objD == fdny.i || objD == fdny.d || objD == fdny.l) {
                        return;
                    }
                    Objects.toString(objD);
                    throw new IllegalStateException("unexpected state: ".concat(String.valueOf(objD)));
                }
            }
        }
    }
}
