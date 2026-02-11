package defpackage;

import androidx.car.app.model.Alert;
import java.util.concurrent.locks.LockSupport;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fdzw extends Thread {
    public final feag a;
    public final fdhx b;
    public boolean c;
    final /* synthetic */ fdzx d;
    public int e;
    private final fdci f;
    private long g;
    private long h;
    private int i;
    public volatile int indexInArray;
    public volatile Object nextParkedWorker;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fdzw(fdzx fdzxVar, int i) {
        this.d = fdzxVar;
        setDaemon(true);
        setContextClassLoader(fdzxVar.getClass().getClassLoader());
        this.a = new feag();
        this.f = new fdci();
        this.e = 4;
        this.b = new fdhx(0, fdia.a);
        this.nextParkedWorker = fdzx.a;
        int iNanoTime = (int) System.nanoTime();
        this.i = iNanoTime == 0 ? 42 : iNanoTime;
        c(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final feac e() {
        if (a(2) == 0) {
            fdzx fdzxVar = this.d;
            feac feacVar = (feac) fdzxVar.f.b();
            return feacVar != null ? feacVar : (feac) fdzxVar.g.b();
        }
        fdzx fdzxVar2 = this.d;
        feac feacVar2 = (feac) fdzxVar2.g.b();
        return feacVar2 != null ? feacVar2 : (feac) fdzxVar2.f.b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x006a, code lost:
    
        r8 = r4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final feac f(int i) {
        long j;
        feac feacVarD;
        long j2;
        long j3;
        long j4;
        fdzx fdzxVar = this.d;
        int i2 = (int) (fdzxVar.j.c & 2097151);
        feac feacVar = null;
        if (i2 < 2) {
            return null;
        }
        int iA = a(i2);
        int i3 = 0;
        long jMin = Long.MAX_VALUE;
        while (i3 < i2) {
            iA++;
            if (iA > i2) {
                iA = 1;
            }
            fdzw fdzwVar = (fdzw) fdzxVar.i.a(iA);
            if (fdzwVar != null && fdzwVar != this) {
                feag feagVar = fdzwVar.a;
                fdci fdciVar = this.f;
                if (i != 3) {
                    int i4 = feagVar.c.c;
                    int i5 = feagVar.b.c;
                    while (true) {
                        if (i4 == i5) {
                            j = 0;
                            break;
                        }
                        boolean z = i == 1;
                        j = 0;
                        if (!z || feagVar.d.c != 0) {
                            int i6 = i4 + 1;
                            feacVarD = feagVar.d(i4, z);
                            if (feacVarD != null) {
                                break;
                            }
                            i4 = i6;
                        } else {
                            break;
                        }
                    }
                } else {
                    feacVarD = feagVar.c();
                    j = 0;
                }
                if (feacVarD != null) {
                    fdciVar.a = feacVarD;
                    j4 = -1;
                    j3 = -1;
                } else {
                    while (true) {
                        fdhz fdhzVar = feagVar.a;
                        feac feacVar2 = (feac) fdhzVar.a;
                        j2 = -2;
                        j3 = -1;
                        if (feacVar2 == null) {
                            break;
                        }
                        if (((true != feacVar2.h ? 2 : 1) & i) == 0) {
                            break;
                        }
                        String str = feae.a;
                        feag feagVar2 = feagVar;
                        long jNanoTime = System.nanoTime() - feacVar2.g;
                        long j5 = feae.b;
                        if (jNanoTime < j5) {
                            j2 = j5 - jNanoTime;
                            feacVar = null;
                            break;
                        }
                        feacVar = null;
                        if (fdhzVar.d(feacVar2, null)) {
                            fdciVar.a = feacVar2;
                            j2 = -1;
                            break;
                        }
                        feagVar = feagVar2;
                    }
                    j4 = j2;
                }
                if (j4 == j3) {
                    feac feacVar3 = (feac) fdciVar.a;
                    fdciVar.a = feacVar;
                    return feacVar3;
                }
                if (j4 > j) {
                    jMin = Math.min(jMin, j4);
                }
            }
            i3++;
            feacVar = null;
        }
        if (jMin == Long.MAX_VALUE) {
            jMin = 0;
        }
        this.h = jMin;
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean g() {
        return this.nextParkedWorker != fdzx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int a(int i) {
        int i2 = this.i;
        int i3 = i2 ^ (i2 << 13);
        int i4 = i3 ^ (i3 >> 17);
        int i5 = i4 ^ (i4 << 5);
        this.i = i5;
        int i6 = i - 1;
        return (i6 & i) == 0 ? i5 & i6 : (i5 & Alert.DURATION_SHOW_INDEFINITELY) % i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005b A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final feac b(boolean z) {
        feac feacVarE;
        feac feacVarE2;
        fdhy fdhyVar;
        long j;
        fdhz fdhzVar;
        feac feacVar;
        feac feacVar2 = null;
        if (this.e != 1) {
            fdzx fdzxVar = this.d;
            do {
                fdhyVar = fdzxVar.j;
                j = fdhyVar.c;
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    feag feagVar = this.a;
                    do {
                        fdhzVar = feagVar.a;
                        feacVar = (feac) fdhzVar.a;
                        if (feacVar == null || !feacVar.h) {
                            int i = feagVar.c.c;
                            int i2 = feagVar.b.c;
                            while (true) {
                                if (i == i2 || feagVar.d.c == 0) {
                                    break;
                                }
                                i2--;
                                feac feacVarD = feagVar.d(i2, true);
                                if (feacVarD != null) {
                                    feacVar2 = feacVarD;
                                    break;
                                }
                            }
                            if (feacVar2 == null) {
                                return feacVar2;
                            }
                            feac feacVar3 = (feac) fdzxVar.g.b();
                            return feacVar3 == null ? f(1) : feacVar3;
                        }
                    } while (!fdhzVar.d(feacVar, null));
                    feacVar2 = feacVar;
                    if (feacVar2 == null) {
                    }
                }
            } while (!fdhyVar.c(j, (-4398046511104L) + j));
            this.e = 1;
        }
        if (z) {
            int i3 = this.d.b;
            boolean z2 = a(i3 + i3) == 0;
            if (z2 && (feacVarE2 = e()) != null) {
                return feacVarE2;
            }
            feag feagVar2 = this.a;
            feac feacVarC = (feac) feagVar2.a.a(null);
            if (feacVarC == null) {
                feacVarC = feagVar2.c();
            }
            if (feacVarC != null) {
                return feacVarC;
            }
            if (!z2 && (feacVarE = e()) != null) {
                return feacVarE;
            }
        } else {
            feac feacVarE3 = e();
            if (feacVarE3 != null) {
                return feacVarE3;
            }
        }
        return f(3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(int i) {
        String strValueOf = i == 0 ? "TERMINATED" : String.valueOf(i);
        setName(this.d.e + "-worker-" + strValueOf);
        this.indexInArray = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean d(int i) {
        int i2 = this.e;
        boolean z = i2 == 1;
        if (z) {
            this.d.j.a(4398046511104L);
        }
        if (i2 != i) {
            this.e = i;
        }
        return z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        loop0: while (true) {
            boolean z = false;
            while (true) {
                fdzx fdzxVar = this.d;
                if (fdzxVar.d() || this.e == 5) {
                    break loop0;
                }
                feac feacVarB = b(this.c);
                long j = -2097152;
                if (feacVarB != null) {
                    this.h = 0L;
                    this.g = 0L;
                    if (this.e == 3) {
                        boolean z2 = fdkb.a;
                        this.e = 2;
                    }
                    if (feacVarB.h) {
                        if (d(2)) {
                            fdzxVar.c();
                        }
                        fdzx.f(feacVarB);
                        fdzxVar.j.a(-2097152L);
                        if (this.e != 5) {
                            boolean z3 = fdkb.a;
                            this.e = 4;
                        }
                    } else {
                        fdzx.f(feacVarB);
                    }
                } else {
                    this.c = false;
                    if (this.h == 0) {
                        long j2 = 2097151;
                        if (g()) {
                            fdhx fdhxVar = this.b;
                            fdhxVar.c = -1;
                            while (g() && fdhxVar.c == -1 && !fdzxVar.d() && this.e != 5) {
                                d(3);
                                Thread.interrupted();
                                if (this.g == 0) {
                                    this.g = System.nanoTime() + fdzxVar.d;
                                }
                                LockSupport.parkNanos(fdzxVar.d);
                                long j3 = j2;
                                if (System.nanoTime() - this.g >= 0) {
                                    this.g = 0L;
                                    fdzd fdzdVar = fdzxVar.i;
                                    synchronized (fdzdVar) {
                                        if (!fdzxVar.d()) {
                                            fdhy fdhyVar = fdzxVar.j;
                                            if (((int) (fdhyVar.c & j3)) > fdzxVar.b) {
                                                if (fdhxVar.c(-1, 1)) {
                                                    int i = this.indexInArray;
                                                    c(0);
                                                    fdzxVar.b(this, i, 0);
                                                    int andDecrement = (int) (fdhy.a.getAndDecrement(fdhyVar) & j3);
                                                    if (andDecrement != i) {
                                                        Object objA = fdzdVar.a(andDecrement);
                                                        objA.getClass();
                                                        fdzw fdzwVar = (fdzw) objA;
                                                        fdzdVar.b(i, fdzwVar);
                                                        fdzwVar.c(i);
                                                        fdzxVar.b(fdzwVar, andDecrement, i);
                                                    }
                                                    fdzdVar.b(andDecrement, null);
                                                    this.e = 5;
                                                }
                                            }
                                        }
                                    }
                                }
                                j2 = j3;
                            }
                        } else if (this.nextParkedWorker == fdzx.a) {
                            fdhy fdhyVar2 = fdzxVar.h;
                            while (true) {
                                long j4 = fdhyVar2.c;
                                int i2 = this.indexInArray;
                                boolean z4 = fdkb.a;
                                long j5 = j;
                                this.nextParkedWorker = fdzxVar.i.a((int) (j4 & 2097151));
                                if (fdhyVar2.c(j4, ((2097152 + j4) & j5) | i2)) {
                                    break;
                                } else {
                                    j = j5;
                                }
                            }
                        }
                    } else {
                        if (z) {
                            d(3);
                            Thread.interrupted();
                            LockSupport.parkNanos(this.h);
                            this.h = 0L;
                            break;
                        }
                        z = true;
                    }
                }
            }
        }
        d(5);
    }
}
