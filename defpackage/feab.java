package defpackage;

import java.util.concurrent.Executor;

/* compiled from: PG */
/* loaded from: classes6.dex */
public class feab extends fdlg {
    private final String a;
    private final fdzx b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public feab(int i, int i2, long j, String str) {
        this.a = str;
        this.b = new fdzx(i, i2, j, str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdjq
    public final void a(fcyh fcyhVar, Runnable runnable) {
        fdzx.e(this.b, runnable, false, 6);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(Runnable runnable, boolean z) {
        this.b.a(runnable, true, z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void close() {
        this.b.close();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdlg
    public final Executor g() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdjq
    public final void h(fcyh fcyhVar, Runnable runnable) {
        fdzx.e(this.b, runnable, true, 2);
    }
}
