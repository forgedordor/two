package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class cvz extends fcvy {
    final /* synthetic */ cvx a;
    private int b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cvz(cvx cvxVar) {
        this.a = cvxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcvy
    public final int a() {
        int i = this.b;
        this.b = i + 1;
        return this.a.b(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b < this.a.c();
    }
}
