package defpackage;

import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class ffcl implements Closeable {
    public static final ffcz a;
    public final ffby b;
    public final Map c = new LinkedHashMap();
    public final String d;
    public int e;
    public int f;
    public boolean g;
    public final ffaa h;
    public final fezx i;
    public final fezx j;
    public final fezx k;
    public long l;
    public long m;
    public long n;
    public long o;
    public long p;
    public final ffcz q;
    public ffcz r;
    public long s;
    public long t;
    public final ffcu u;
    public final ffcd v;
    public final Set w;
    private long x;
    private long y;
    private final Socket z;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        ffcz ffczVar = new ffcz();
        ffczVar.g(7, 65535);
        ffczVar.g(5, 16384);
        a = ffczVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ffcl(ffbw ffbwVar) {
        this.b = ffbwVar.f;
        String str = ffbwVar.c;
        fffb fffbVar = null;
        if (str == null) {
            fdbq.c("connectionName");
            str = null;
        }
        this.d = str;
        this.f = 3;
        ffaa ffaaVar = ffbwVar.a;
        this.h = ffaaVar;
        this.i = ffaaVar.a();
        this.j = ffaaVar.a();
        this.k = ffaaVar.a();
        ffcz ffczVar = new ffcz();
        ffczVar.g(7, 16777216);
        this.q = ffczVar;
        this.r = a;
        this.t = r0.c();
        Socket socket = ffbwVar.b;
        if (socket == null) {
            fdbq.c("socket");
            socket = null;
        }
        this.z = socket;
        fffa fffaVar = ffbwVar.e;
        if (fffaVar == null) {
            fdbq.c("sink");
            fffaVar = null;
        }
        this.u = new ffcu(fffaVar);
        fffb fffbVar2 = ffbwVar.d;
        if (fffbVar2 == null) {
            fdbq.c("source");
        } else {
            fffbVar = fffbVar2;
        }
        this.v = new ffcd(this, new ffcp(fffbVar));
        this.w = new LinkedHashSet();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean j(int i) {
        return (i & 1) == 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final synchronized ffct a(int i) {
        return (ffct) this.c.get(Integer.valueOf(i));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final synchronized ffct b(int i) {
        ffct ffctVar;
        ffctVar = (ffct) this.c.remove(Integer.valueOf(i));
        notifyAll();
        return ffctVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(IOException iOException) throws IOException {
        k(2, 2, iOException);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        k(1, 9, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d() {
        this.u.d();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final synchronized void e(long j) {
        long j2 = this.x + j;
        this.x = j2;
        long j3 = j2 - this.y;
        if (j3 >= this.q.c() / 2) {
            h(0, j3);
            this.y += j3;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002d, code lost:
    
        r2 = (int) java.lang.Math.min(r13, r6 - r4);
        r4 = r9.u;
        r2 = java.lang.Math.min(r2, r4.a);
        r7 = r2;
        r9.s += r7;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(int i, boolean z, ffez ffezVar, long j) {
        ffcu ffcuVar;
        int iMin;
        long j2;
        if (j == 0) {
            this.u.c(z, i, ffezVar, 0);
            return;
        }
        while (j > 0) {
            synchronized (this) {
                while (true) {
                    try {
                        long j3 = this.s;
                        long j4 = this.t;
                        if (j3 < j4) {
                            break;
                        } else {
                            if (!this.c.containsKey(Integer.valueOf(i))) {
                                throw new IOException("stream closed");
                            }
                            wait();
                        }
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        throw new InterruptedIOException();
                    }
                }
            }
            j -= j2;
            ffcuVar.c(z && j == 0, i, ffezVar, iMin);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void g(boolean z, int i, int i2) throws IOException {
        try {
            this.u.g(z, i, i2);
        } catch (IOException e) {
            c(e);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void h(int i, long j) {
        this.i.f(new ffck(this.d + "[" + i + "] windowUpdate", this, i, j));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final synchronized boolean i(long j) {
        if (this.g) {
            return false;
        }
        if (this.n < this.m) {
            if (j >= this.p) {
                return false;
            }
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void k(int i, int i2, IOException iOException) throws IOException {
        int i3;
        Object[] array;
        byte[] bArr = fezr.a;
        try {
            l(i);
        } catch (IOException unused) {
        }
        synchronized (this) {
            Map map = this.c;
            if (map.isEmpty()) {
                array = null;
            } else {
                array = map.values().toArray(new ffct[0]);
                map.clear();
            }
        }
        ffct[] ffctVarArr = (ffct[]) array;
        if (ffctVarArr != null) {
            for (ffct ffctVar : ffctVarArr) {
                try {
                    ffctVar.k(i2, iOException);
                } catch (IOException unused2) {
                }
            }
        }
        try {
            this.u.close();
        } catch (IOException unused3) {
        }
        try {
            this.z.close();
        } catch (IOException unused4) {
        }
        this.i.b();
        this.j.b();
        this.k.b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void l(int i) {
        synchronized (this.u) {
            fdcg fdcgVar = new fdcg();
            synchronized (this) {
                if (this.g) {
                    return;
                }
                this.g = true;
                fdcgVar.a = this.e;
                ffcu ffcuVar = this.u;
                int i2 = fdcgVar.a;
                byte[] bArr = fezr.a;
                ffcuVar.k(i2, i);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void m(int i, int i2) {
        this.u.j(i, i2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void n(int i, int i2) {
        this.i.f(new ffcj(this.d + "[" + i + "] writeSynReset", this, i, i2));
    }
}
