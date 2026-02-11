package defpackage;

import java.io.EOFException;
import java.io.IOException;

/* compiled from: PG */
/* loaded from: classes.dex */
final class nuc implements nui {
    public final long a;
    public final long b;
    public final num c;
    public long d;
    private final nuh e;
    private int f;
    private long g;
    private long h;
    private long i;
    private long j;
    private long k;
    private long l;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public nuc(num numVar, long j, long j2, long j3, long j4, boolean z) {
        mee.a(j >= 0 && j2 > j);
        this.c = numVar;
        this.a = j;
        this.b = j2;
        if (j3 == j2 - j || z) {
            this.d = j4;
            this.f = 4;
        } else {
            this.f = 0;
        }
        this.e = new nuh();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00bf A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c0  */
    @Override // defpackage.nui
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long a(nns nnsVar) throws IOException {
        long j;
        int i;
        long j2;
        long j3;
        long jS;
        int i2 = this.f;
        if (i2 == 0) {
            long j4 = ((nni) nnsVar).b;
            this.g = j4;
            this.f = 1;
            long j5 = this.b - 65307;
            if (j5 > j4) {
                return j5;
            }
        } else if (i2 != 1) {
            if (i2 == 2) {
                long j6 = this.i;
                long j7 = this.j;
                if (j6 == j7) {
                    jS = -1;
                    j = -1;
                } else {
                    nni nniVar = (nni) nnsVar;
                    long j8 = nniVar.b;
                    nuh nuhVar = this.e;
                    if (nuhVar.d(nnsVar, j7)) {
                        nuhVar.b(nnsVar, false);
                        nnsVar.k();
                        long j9 = this.h;
                        long j10 = nuhVar.b;
                        long j11 = j9 - j10;
                        j = -1;
                        int i3 = nuhVar.d + nuhVar.e;
                        int i4 = (j11 > 0L ? 1 : (j11 == 0L ? 0 : -1));
                        if (i4 < 0 || j11 >= 72000) {
                            if (i4 < 0) {
                                this.j = j8;
                                this.l = j10;
                                i = i4;
                            } else {
                                i = i4;
                                this.i = nniVar.b + i3;
                                this.k = j10;
                            }
                            long j12 = this.j;
                            long j13 = this.i;
                            long j14 = j12 - j13;
                            if (j14 < 100000) {
                                this.j = j13;
                                jS = j13;
                                j3 = 2;
                            } else {
                                long j15 = i3;
                                if (i <= 0) {
                                    j2 = 2;
                                    j3 = 2;
                                } else {
                                    j2 = 1;
                                    j3 = 2;
                                }
                                jS = mgb.s((nniVar.b - (j15 * j2)) + ((j14 * j11) / (this.l - this.k)), j13, j12 - 1);
                            }
                        } else {
                            j3 = 2;
                            jS = -1;
                        }
                        if (jS == j) {
                            return jS;
                        }
                        this.f = 3;
                    } else {
                        jS = this.i;
                        if (jS == j8) {
                            throw new IOException("No ogg page can be found.");
                        }
                        j = -1;
                    }
                }
                j3 = 2;
                if (jS == j) {
                }
            } else {
                if (i2 != 3) {
                    return -1L;
                }
                j3 = 2;
            }
            while (true) {
                nuh nuhVar2 = this.e;
                nuhVar2.c(nnsVar);
                nuhVar2.b(nnsVar, false);
                if (nuhVar2.b > this.h) {
                    nnsVar.k();
                    this.f = 4;
                    return -(this.k + j3);
                }
                nnsVar.l(nuhVar2.d + nuhVar2.e);
                this.i = ((nni) nnsVar).b;
                this.k = nuhVar2.b;
            }
        }
        nuh nuhVar3 = this.e;
        nuhVar3.a();
        if (!nuhVar3.c(nnsVar)) {
            throw new EOFException();
        }
        nuhVar3.b(nnsVar, false);
        nnsVar.l(nuhVar3.d + nuhVar3.e);
        long j16 = nuhVar3.b;
        while ((nuhVar3.a & 4) != 4 && nuhVar3.c(nnsVar) && ((nni) nnsVar).b < this.b && nuhVar3.b(nnsVar, true) && nnv.d(nnsVar, nuhVar3.d + nuhVar3.e)) {
            j16 = nuhVar3.b;
        }
        this.d = j16;
        this.f = 4;
        return this.g;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nui
    public final /* bridge */ /* synthetic */ noq b() {
        if (this.d != 0) {
            return new nub(this);
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nui
    public final void c(long j) {
        this.h = mgb.s(j, 0L, this.d - 1);
        this.f = 2;
        this.i = this.a;
        this.j = this.b;
        this.k = 0L;
        this.l = this.d;
    }
}
