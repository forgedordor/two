package defpackage;

import android.util.SparseArray;

/* compiled from: PG */
/* loaded from: classes.dex */
final class nym {
    public final nox a;
    public final byte[] d;
    public int e;
    public long f;
    public boolean g;
    public long h;
    public boolean j;
    public long k;
    public long l;
    public boolean m;
    public boolean n;
    public final boolean b = false;
    public final boolean c = false;
    private final SparseArray o = new SparseArray();
    private final SparseArray p = new SparseArray();
    public final nyl i = new nyl();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public nym(nox noxVar) {
        this.a = noxVar;
        byte[] bArr = new byte[128];
        this.d = bArr;
        new mgz(bArr, 0, 0);
        c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(mgw mgwVar) {
        this.p.append(mgwVar.a, mgwVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(mgx mgxVar) {
        this.o.append(mgxVar.d, mgxVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c() {
        this.g = false;
        this.j = false;
    }
}
