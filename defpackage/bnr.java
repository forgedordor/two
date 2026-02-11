package defpackage;

import android.util.CloseGuard;

/* compiled from: PG */
/* loaded from: classes.dex */
final class bnr implements bns {
    private final CloseGuard a = new CloseGuard();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bns
    public final void a() {
        this.a.close();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bns
    public final void b(String str) {
        this.a.open(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bns
    public final void c() {
        this.a.warnIfOpen();
    }
}
