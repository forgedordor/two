package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fdza {
    public static final fdzi a = new fdzi("REMOVE_FROZEN");
    public final fdhy b;
    private final int c;
    private final boolean d;
    private final int e;
    private final fdhz f;
    private final fdhv g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fdza(int i, boolean z) {
        this.c = i;
        this.d = z;
        int i2 = i - 1;
        this.e = i2;
        fdia fdiaVar = fdia.a;
        this.f = new fdhz(null, fdiaVar);
        this.b = new fdhy(0L, fdiaVar);
        this.g = new fdhv(i);
        if (i2 > 1073741823) {
            throw new IllegalStateException("Check failed.");
        }
        if ((i & i2) != 0) {
            throw new IllegalStateException("Check failed.");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0058, code lost:
    
        return 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int a(Object obj) {
        while (true) {
            fdhy fdhyVar = this.b;
            long j = fdhyVar.c;
            if ((3458764513820540928L & j) != 0) {
                return (2305843009213693952L & j) != 0 ? 2 : 1;
            }
            int i = this.e;
            int i2 = (int) ((j & 1152921503533105152L) >> 30);
            int i3 = (int) (1073741823 & j);
            if (((i2 + 2) & i) == (i3 & i)) {
                return 1;
            }
            if (!this.d) {
                if (this.g.a(i2 & i).a != null) {
                    int i4 = this.c;
                    if (i4 < 1024 || ((i2 - i3) & 1073741823) > (i4 >> 1)) {
                        break;
                    }
                }
            }
            if (fdhyVar.c(j, fdyy.a(j, 1152921503533105152L) | (((i2 + 1) & 1073741823) << 30))) {
                this.g.a(i2 & i).c(obj);
                fdza fdzaVarC = this;
                while ((fdzaVarC.b.c & 1152921504606846976L) != 0) {
                    fdzaVarC = fdzaVarC.c();
                    fdhv fdhvVar = fdzaVarC.g;
                    int i5 = fdzaVarC.e & i2;
                    Object obj2 = fdhvVar.a(i5).a;
                    if ((obj2 instanceof fdyz) && ((fdyz) obj2).a == i2) {
                        fdhvVar.a(i5).c(obj);
                    } else {
                        fdzaVarC = null;
                    }
                    if (fdzaVarC == null) {
                        return 0;
                    }
                }
                return 0;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object b() {
        while (true) {
            fdhy fdhyVar = this.b;
            long j = fdhyVar.c;
            if ((j & 1152921504606846976L) != 0) {
                return a;
            }
            long j2 = 1073741823;
            int i = this.e;
            int i2 = (int) (j & 1073741823);
            int i3 = i2 & i;
            if ((((int) ((1152921503533105152L & j) >> 30)) & i) == i3) {
                return null;
            }
            fdhv fdhvVar = this.g;
            Object obj = fdhvVar.a(i3).a;
            if (obj == null) {
                if (this.d) {
                    return null;
                }
            } else {
                if (obj instanceof fdyz) {
                    return null;
                }
                int i4 = (i2 + 1) & 1073741823;
                if (fdhyVar.c(j, fdyy.b(j, i4))) {
                    fdhvVar.a(i3).c(null);
                    return obj;
                }
                if (this.d) {
                    fdza fdzaVarC = this;
                    while (true) {
                        fdhy fdhyVar2 = fdzaVarC.b;
                        while (true) {
                            long j3 = fdhyVar2.c;
                            long j4 = j3 & j2;
                            boolean z = fdkb.a;
                            if ((j3 & 1152921504606846976L) != 0) {
                                fdzaVarC = fdzaVarC.c();
                                break;
                            }
                            if (fdhyVar2.c(j3, fdyy.b(j3, i4))) {
                                fdzaVarC.g.a(fdzaVarC.e & ((int) j4)).c(null);
                                fdzaVarC = null;
                                break;
                            }
                            j2 = 1073741823;
                        }
                        if (fdzaVarC == null) {
                            return obj;
                        }
                        j2 = 1073741823;
                    }
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final fdza c() {
        long j;
        while (true) {
            fdhy fdhyVar = this.b;
            j = fdhyVar.c;
            if ((j & 1152921504606846976L) != 0) {
                break;
            }
            long j2 = j | 1152921504606846976L;
            if (fdhyVar.c(j, j2)) {
                j = j2;
                break;
            }
        }
        fdhz fdhzVar = this.f;
        while (true) {
            fdza fdzaVar = (fdza) fdhzVar.a;
            if (fdzaVar != null) {
                return fdzaVar;
            }
            int i = this.c;
            fdza fdzaVar2 = new fdza(i + i, this.d);
            long j3 = 1152921503533105152L & j;
            int i2 = (int) (1073741823 & j);
            while (true) {
                int i3 = this.e;
                int i4 = i2 & i3;
                if (i4 != (i3 & ((int) (j3 >> 30)))) {
                    Object fdyzVar = this.g.a(i4).a;
                    if (fdyzVar == null) {
                        fdyzVar = new fdyz(i2);
                    }
                    fdzaVar2.g.a(fdzaVar2.e & i2).c(fdyzVar);
                    i2++;
                }
            }
            fdzaVar2.b.c = fdyy.a(j, 1152921504606846976L);
            fdhzVar.d(null, fdzaVar2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean d() {
        fdhy fdhyVar;
        long j;
        do {
            fdhyVar = this.b;
            j = fdhyVar.c;
            if ((j & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & j) != 0) {
                return false;
            }
        } while (!fdhyVar.c(j, 2305843009213693952L | j));
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean e() {
        long j = this.b.c;
        return ((int) (1073741823 & j)) == ((int) ((j & 1152921503533105152L) >> 30));
    }
}
