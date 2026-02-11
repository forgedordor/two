package defpackage;

import androidx.car.app.model.Alert;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.List;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class ffcp implements Closeable {
    public static final Logger a;
    public final fffb b;
    private final ffco c;
    private final ffbs d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        Logger logger = Logger.getLogger(ffbv.class.getName());
        logger.getClass();
        a = logger;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ffcp(fffb fffbVar) {
        fffbVar.getClass();
        this.b = fffbVar;
        ffco ffcoVar = new ffco(fffbVar);
        this.c = ffcoVar;
        this.d = new ffbs(ffcoVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0070, code lost:
    
        throw new java.io.IOException("Header index too large " + r3);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final List b(int i, int i2, int i3, int i4) throws IOException {
        int iB;
        ffco ffcoVar = this.c;
        ffcoVar.d = i;
        ffcoVar.a = i;
        ffcoVar.e = i2;
        ffcoVar.b = i3;
        ffcoVar.c = i4;
        while (true) {
            ffbs ffbsVar = this.d;
            fffb fffbVar = ffbsVar.c;
            if (fffbVar.E()) {
                List list = ffbsVar.b;
                List listAo = fcva.ao(list);
                list.clear();
                return listAo;
            }
            int iA = fezr.A(fffbVar.d());
            if (iA == 128) {
                throw new IOException("index == 0");
            }
            if ((iA & 128) == 128) {
                int iB2 = ffbsVar.b(iA, 127);
                int i5 = iB2 - 1;
                if (!ffbs.h(i5)) {
                    ffbr[] ffbrVarArr = ffbu.a;
                    int length = ffbu.a.length;
                    int iA2 = ffbsVar.a(iB2 - 62);
                    if (iA2 < 0) {
                        break;
                    }
                    ffbr[] ffbrVarArr2 = ffbsVar.d;
                    if (iA2 >= ffbrVarArr2.length) {
                        break;
                    }
                    List list2 = ffbsVar.b;
                    ffbr ffbrVar = ffbrVarArr2[iA2];
                    ffbrVar.getClass();
                    list2.add(ffbrVar);
                } else {
                    ffbr[] ffbrVarArr3 = ffbu.a;
                    ffbsVar.b.add(ffbu.a[i5]);
                }
            } else if (iA == 64) {
                ffbr[] ffbrVarArr4 = ffbu.a;
                fffd fffdVarD = ffbsVar.d();
                ffbu.a(fffdVarD);
                ffbsVar.g(new ffbr(fffdVarD, ffbsVar.d()));
            } else if ((iA & 64) == 64) {
                ffbsVar.g(new ffbr(ffbsVar.c(ffbsVar.b(iA, 63) - 1), ffbsVar.d()));
            } else if ((iA & 32) == 32) {
                iB = ffbsVar.b(iA, 31);
                ffbsVar.a = iB;
                if (iB < 0 || iB > 4096) {
                    break;
                }
                int i6 = ffbsVar.f;
                if (iB < i6) {
                    if (iB == 0) {
                        ffbsVar.e();
                    } else {
                        ffbsVar.f(i6 - iB);
                    }
                }
            } else if (iA == 16 || iA == 0) {
                ffbr[] ffbrVarArr5 = ffbu.a;
                fffd fffdVarD2 = ffbsVar.d();
                ffbu.a(fffdVarD2);
                ffbsVar.b.add(new ffbr(fffdVarD2, ffbsVar.d()));
            } else {
                ffbsVar.b.add(new ffbr(ffbsVar.c(ffbsVar.b(iA, 15) - 1), ffbsVar.d()));
            }
        }
        throw new IOException(a.g(iB, "Invalid dynamic table size update "));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void c() {
        fffb fffbVar = this.b;
        fffbVar.f();
        fffbVar.d();
        byte[] bArr = fezr.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r14v6, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r14v8, resolved type: boolean */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x024f, code lost:
    
        throw new java.io.IOException(defpackage.a.g(r9, "PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: "));
     */
    /* JADX WARN: Code restructure failed: missing block: B:275:0x04cb, code lost:
    
        if (r21 == 0) goto L277;
     */
    /* JADX WARN: Code restructure failed: missing block: B:276:0x04cd, code lost:
    
        r0.f(defpackage.fezr.b, true);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(boolean z, ffcd ffcdVar) throws Throwable {
        int i;
        boolean z2;
        ffez ffezVar;
        long j;
        long j2;
        ffcl ffclVar;
        boolean z3;
        Object[] array;
        try {
            this.b.C(9L);
            fffb fffbVar = this.b;
            int iG = fezr.g(fffbVar);
            if (iG > 16384) {
                throw new IOException(a.g(iG, "FRAME_SIZE_ERROR: "));
            }
            int iA = fezr.A(fffbVar.d());
            int iA2 = fezr.A(fffbVar.d());
            int iF = fffbVar.f();
            int i2 = iF & Alert.DURATION_SHOW_INDEFINITELY;
            Logger logger = a;
            if (logger.isLoggable(Level.FINE)) {
                fffd fffdVar = ffbv.a;
                logger.fine(ffbv.b(true, i2, iG, iA, iA2));
            }
            if (!z) {
                switch (iA) {
                    case 0:
                        if (i2 == 0) {
                            throw new IOException("PROTOCOL_ERROR: TYPE_DATA streamId == 0");
                        }
                        int i3 = iA2 & 1;
                        if ((iA2 & 32) != 0) {
                            throw new IOException("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA");
                        }
                        iA = (iA2 & 8) != 0 ? fezr.A(fffbVar.d()) : 0;
                        int iA3 = ffcn.a(iG, iA2, iA);
                        long j3 = iA3;
                        ffcl ffclVar2 = ffcdVar.a;
                        if (!ffcl.j(i2)) {
                            ffct ffctVarA = ffclVar2.a(i2);
                            if (ffctVarA != null) {
                                ffcr ffcrVar = ffctVarA.g;
                                ffct ffctVar = ffcrVar.f;
                                long j4 = j3;
                                while (true) {
                                    if (j4 <= 0) {
                                        i = i3;
                                        ffcrVar.c(j3);
                                        break;
                                    } else {
                                        synchronized (ffctVar) {
                                            z2 = ffcrVar.b;
                                            ffezVar = ffcrVar.d;
                                            i = i3;
                                            j = ffezVar.b + j4;
                                            j2 = ffcrVar.a;
                                        }
                                        if (j > j2) {
                                            fffbVar.D(j4);
                                            ffcrVar.f.l(4);
                                            break;
                                        } else if (z2) {
                                            fffbVar.D(j4);
                                            break;
                                        } else {
                                            ffez ffezVar2 = ffcrVar.c;
                                            long jB = fffbVar.b(ffezVar2, j4);
                                            if (jB == -1) {
                                                throw new EOFException();
                                            }
                                            j4 -= jB;
                                            synchronized (ffctVar) {
                                                if (ffcrVar.e) {
                                                    ffezVar2.B();
                                                } else {
                                                    long j5 = ffezVar.b;
                                                    ffezVar.O(ffezVar2);
                                                    if (j5 == 0) {
                                                        ffctVar.notifyAll();
                                                    }
                                                }
                                            }
                                            i3 = i;
                                        }
                                    }
                                }
                            } else {
                                ffclVar2.n(i2, 2);
                                ffclVar2.e(j3);
                                fffbVar.D(j3);
                            }
                        } else {
                            ffez ffezVar3 = new ffez();
                            fffbVar.C(j3);
                            fffbVar.b(ffezVar3, j3);
                            ffclVar2.j.f(new ffce(ffclVar2.d + "[" + i2 + "] onData", ffclVar2, i2, ffezVar3, iA3));
                        }
                        fffbVar.D(iA);
                        return true;
                    case 1:
                        if (i2 == 0) {
                            throw new IOException("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0");
                        }
                        int i4 = iA2 & 1;
                        int i5 = iA2 & 32;
                        int iA4 = (iA2 & 8) != 0 ? fezr.A(fffbVar.d()) : 0;
                        if (i5 != 0) {
                            c();
                            iG -= 5;
                        }
                        List listB = b(ffcn.a(iG, iA2, iA4), iA4, iA2, i2);
                        ffcl ffclVar3 = ffcdVar.a;
                        if (ffcl.j(i2)) {
                            ffclVar3.j.f(new ffcf(ffclVar3.d + "[" + i2 + "] onHeaders", ffclVar3, i2));
                        } else {
                            synchronized (ffclVar3) {
                                try {
                                    ffct ffctVarA2 = ffclVar3.a(i2);
                                    if (1 == i4) {
                                        iA = 1;
                                    }
                                    if (ffctVarA2 != null) {
                                        z3 = true;
                                        ffctVarA2.f(fezr.q(listB), iA);
                                    } else if (!ffclVar3.g && i2 > ffclVar3.e && (iF & 1) != ffclVar3.f % 2) {
                                        z3 = true;
                                        ffclVar = ffclVar3;
                                        try {
                                            ffct ffctVar2 = new ffct(i2, ffclVar, false, iA, fezr.q(listB));
                                            ffclVar.e = i2;
                                            ffclVar.c.put(Integer.valueOf(i2), ffctVar2);
                                            ffclVar.h.a().f(new ffca(ffclVar.d + "[" + i2 + "] onStream", ffclVar, ffctVar2));
                                        } catch (Throwable th) {
                                            th = th;
                                            throw th;
                                        }
                                    }
                                    return z3;
                                } catch (Throwable th2) {
                                    th = th2;
                                    ffclVar = ffclVar3;
                                }
                            }
                        }
                        return true;
                    case 2:
                        if (iG != 5) {
                            throw new IOException(a.e(iG, "TYPE_PRIORITY length: ", " != 5"));
                        }
                        if (i2 == 0) {
                            throw new IOException("TYPE_PRIORITY streamId == 0");
                        }
                        c();
                        return true;
                    case 3:
                        if (iG != 4) {
                            throw new IOException(a.e(iG, "TYPE_RST_STREAM length: ", " != 4"));
                        }
                        if (i2 == 0) {
                            throw new IOException("TYPE_RST_STREAM streamId == 0");
                        }
                        int iF2 = fffbVar.f();
                        int iA5 = ffbp.a(iF2);
                        if (iA5 == 0) {
                            throw new IOException(a.g(iF2, "TYPE_RST_STREAM unexpected error code: "));
                        }
                        ffcl ffclVar4 = ffcdVar.a;
                        if (ffcl.j(i2)) {
                            ffclVar4.j.f(new ffch(ffclVar4.d + "[" + i2 + "] onReset", ffclVar4, i2));
                        } else {
                            ffct ffctVarB = ffclVar4.b(i2);
                            if (ffctVarB != null) {
                                ffctVarB.m(iA5);
                            }
                        }
                        return true;
                    case 4:
                        break;
                    case 5:
                        if (i2 == 0) {
                            throw new IOException("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0");
                        }
                        iA = (iA2 & 8) != 0 ? fezr.A(fffbVar.d()) : 0;
                        int iF3 = fffbVar.f() & Alert.DURATION_SHOW_INDEFINITELY;
                        b(ffcn.a(iG - 4, iA2, iA), iA, iA2, i2);
                        ffcl ffclVar5 = ffcdVar.a;
                        synchronized (ffclVar5) {
                            Set set = ffclVar5.w;
                            Integer numValueOf = Integer.valueOf(iF3);
                            if (set.contains(numValueOf)) {
                                ffclVar5.n(iF3, 2);
                            } else {
                                set.add(numValueOf);
                                ffclVar5.j.f(new ffcg(ffclVar5.d + "[" + iF3 + "] onRequest", ffclVar5, iF3));
                            }
                        }
                        return true;
                    case 6:
                        if (iG != 8) {
                            throw new IOException(a.g(iG, "TYPE_PING length != 8: "));
                        }
                        if (i2 != 0) {
                            throw new IOException("TYPE_PING streamId != 0");
                        }
                        int i6 = iA2 & 1;
                        int iF4 = fffbVar.f();
                        int iF5 = fffbVar.f();
                        if (i6 != 0) {
                            ffcl ffclVar6 = ffcdVar.a;
                            synchronized (ffclVar6) {
                                if (iF4 == 1) {
                                    ffclVar6.l++;
                                } else if (iF4 == 2) {
                                    ffclVar6.n++;
                                } else if (iF4 == 3) {
                                    ffclVar6.o++;
                                    ffclVar6.notifyAll();
                                }
                            }
                        } else {
                            ffcl ffclVar7 = ffcdVar.a;
                            ffclVar7.i.f(new ffcb(String.valueOf(ffclVar7.d).concat(" ping"), ffclVar7, iF4, iF5));
                        }
                        return true;
                    case 7:
                        if (iG < 8) {
                            throw new IOException(a.g(iG, "TYPE_GOAWAY length < 8: "));
                        }
                        if (i2 != 0) {
                            throw new IOException("TYPE_GOAWAY streamId != 0");
                        }
                        int i7 = iG - 8;
                        int iF6 = fffbVar.f();
                        int iF7 = fffbVar.f();
                        if (ffbp.a(iF7) == 0) {
                            throw new IOException(a.g(iF7, "TYPE_GOAWAY unexpected error code: "));
                        }
                        fffd fffdVarV = fffd.a;
                        if (i7 > 0) {
                            fffdVarV = fffbVar.v(i7);
                        }
                        fffdVarV.b();
                        ffcl ffclVar8 = ffcdVar.a;
                        synchronized (ffclVar8) {
                            array = ffclVar8.c.values().toArray(new ffct[0]);
                            ffclVar8.g = true;
                        }
                        ffct[] ffctVarArr = (ffct[]) array;
                        int length = ffctVarArr.length;
                        while (iA < length) {
                            ffct ffctVar3 = ffctVarArr[iA];
                            int i8 = ffctVar3.a;
                            if (i8 > iF6 && ffctVar3.h()) {
                                ffctVar3.m(8);
                                ffcdVar.a.b(i8);
                            }
                            iA++;
                        }
                        return true;
                    case 8:
                        if (iG != 4) {
                            throw new IOException(a.g(iG, "TYPE_WINDOW_UPDATE length !=4: "));
                        }
                        long jF = fffbVar.f() & 2147483647L;
                        if (jF == 0) {
                            throw new IOException("windowSizeIncrement was 0");
                        }
                        if (i2 == 0) {
                            ffcl ffclVar9 = ffcdVar.a;
                            synchronized (ffclVar9) {
                                ffclVar9.t += jF;
                                ffclVar9.notifyAll();
                            }
                        } else {
                            ffct ffctVarA3 = ffcdVar.a.a(i2);
                            if (ffctVarA3 != null) {
                                synchronized (ffctVarA3) {
                                    ffctVarA3.c(jF);
                                }
                            }
                        }
                        return true;
                    default:
                        fffbVar.D(iG);
                        return true;
                }
            } else if (iA != 4) {
                fffd fffdVar2 = ffbv.a;
                throw new IOException("Expected a SETTINGS frame but was ".concat(String.valueOf(ffbv.a(iA))));
            }
            if (i2 != 0) {
                throw new IOException("TYPE_SETTINGS streamId != 0");
            }
            if ((iA2 & 1) != 0) {
                if (iG != 0) {
                    throw new IOException("FRAME_SIZE_ERROR ack frame should be empty!");
                }
            } else {
                if (iG % 6 != 0) {
                    throw new IOException(a.g(iG, "TYPE_SETTINGS length % 6 != 0: "));
                }
                ffcz ffczVar = new ffcz();
                fddo fddoVarQ = fddu.q(fddu.r(0, iG), 6);
                int i9 = fddoVarQ.a;
                int i10 = fddoVarQ.b;
                int i11 = fddoVarQ.c;
                if ((i11 > 0 && i9 <= i10) || (i11 < 0 && i10 <= i9)) {
                    while (true) {
                        char cZ = (char) fffbVar.z();
                        int iF8 = fffbVar.f();
                        if (cZ != 2) {
                            if (cZ == 3) {
                                cZ = 4;
                            } else if (cZ != 4) {
                                if (cZ == 5 && (iF8 < 16384 || iF8 > 16777215)) {
                                }
                            } else {
                                if (iF8 < 0) {
                                    throw new IOException("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1");
                                }
                                cZ = 7;
                            }
                        } else if (iF8 != 0 && iF8 != 1) {
                            throw new IOException("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1");
                        }
                        ffczVar.g(cZ, iF8);
                        if (i9 != i10) {
                            i9 += i11;
                        }
                    }
                }
                ffcl ffclVar10 = ffcdVar.a;
                ffclVar10.i.f(new ffcc(String.valueOf(ffclVar10.d).concat(" applyAndAckSettings"), ffcdVar, ffczVar));
            }
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.b.close();
    }
}
