package defpackage;

import java.io.EOFException;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class qwo extends qwn {
    private static final fffd f;
    private static final fffd g;
    private static final fffd h;
    private static final fffd i;
    private static final fffd j;
    private final fffb k;
    private final ffez l;
    private int m = 0;
    private long n;
    private int o;
    private String p;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        fffd fffdVar = fffd.a;
        f = fffc.b("'\\");
        g = fffc.b("\"\\");
        h = fffc.b("{}[]:, \n\t\r\f/\\;#=");
        i = fffc.b("\n\r");
        j = fffc.b("*/");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public qwo(fffb fffbVar) {
        this.k = fffbVar;
        this.l = ((fffv) fffbVar).b;
        l(6);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void A() throws EOFException {
        long j2 = this.k.j(h);
        ffez ffezVar = this.l;
        if (j2 == -1) {
            j2 = ffezVar.b;
        }
        ffezVar.D(j2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean B(int i2) throws qwk {
        if (i2 == 9 || i2 == 10 || i2 == 12 || i2 == 13 || i2 == 32) {
            return false;
        }
        if (i2 != 35) {
            if (i2 == 44) {
                return false;
            }
            if (i2 != 47 && i2 != 61) {
                if (i2 == 123 || i2 == 125 || i2 == 58) {
                    return false;
                }
                if (i2 != 59) {
                    switch (i2) {
                        case 91:
                        case 93:
                            return false;
                        case 92:
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        x();
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final char r() throws qwk, EOFException {
        int i2;
        fffb fffbVar = this.k;
        if (!fffbVar.F(1L)) {
            throw d("Unterminated escape sequence");
        }
        ffez ffezVar = this.l;
        byte bD = ffezVar.d();
        if (bD == 10 || bD == 34 || bD == 39 || bD == 47 || bD == 92) {
            return (char) bD;
        }
        if (bD == 98) {
            return '\b';
        }
        if (bD == 102) {
            return '\f';
        }
        if (bD == 110) {
            return '\n';
        }
        if (bD == 114) {
            return '\r';
        }
        if (bD == 116) {
            return '\t';
        }
        if (bD != 117) {
            throw d("Invalid escape sequence: \\" + ((char) bD));
        }
        if (!fffbVar.F(4L)) {
            throw new EOFException("Unterminated escape sequence at path ".concat(e()));
        }
        char c = 0;
        for (int i3 = 0; i3 < 4; i3++) {
            byte bC = ffezVar.c(i3);
            char c2 = (char) (c << 4);
            if (bC >= 48 && bC <= 57) {
                i2 = bC - 48;
            } else if (bC >= 97 && bC <= 102) {
                i2 = bC - 87;
            } else {
                if (bC < 65 || bC > 70) {
                    throw d("\\u".concat(ffezVar.o(4L)));
                }
                i2 = bC - 55;
            }
            c = (char) (c2 + i2);
        }
        ffezVar.D(4L);
        return c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x01be, code lost:
    
        r18 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x01c4, code lost:
    
        if (B(r11) == false) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x01c6, code lost:
    
        r11 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x01ca, code lost:
    
        if (r4 != 2) goto L157;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x01cc, code lost:
    
        if (r10 == false) goto L156;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x01d2, code lost:
    
        if (r6 != Long.MIN_VALUE) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x01d4, code lost:
    
        if (r9 == 0) goto L145;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x01d7, code lost:
    
        r4 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x01d9, code lost:
    
        r3 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x01dc, code lost:
    
        if (r6 != r16) goto L151;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x01de, code lost:
    
        if (r3 != 0) goto L145;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x01e0, code lost:
    
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x01e1, code lost:
    
        r1 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x01e2, code lost:
    
        if (r3 == 0) goto L154;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x01e5, code lost:
    
        r6 = -r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x01e6, code lost:
    
        r22.n = r6;
        r11 = r18;
        r11.D(r1);
        r22.m = 16;
        r3 = 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x01f4, code lost:
    
        r11 = r18;
        r4 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x01f8, code lost:
    
        r11 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x01fa, code lost:
    
        if (r4 == 2) goto L162;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x01fd, code lost:
    
        if (r4 == 4) goto L162;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x01ff, code lost:
    
        if (r4 != 7) goto L181;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x0201, code lost:
    
        r22.o = r5;
        r3 = 17;
        r22.m = 17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x0230, code lost:
    
        r3 = 0;
     */
    /* JADX WARN: Removed duplicated region for block: B:190:0x024f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:208:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0133  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final int s() throws qwk, EOFException {
        int iU;
        int i2;
        int iU2;
        int i3;
        String str;
        String str2;
        long j2;
        char c;
        ffez ffezVar;
        int i4;
        int i5;
        ffez ffezVar2;
        int[] iArr = this.c;
        int i6 = this.b - 1;
        int i7 = iArr[i6];
        long j3 = 0;
        int i8 = 4;
        int i9 = 1;
        if (i7 != 1) {
            if (i7 != 2) {
                if (i7 == 3 || i7 == 5) {
                    iArr[i6] = 4;
                    if (i7 == 5) {
                        int iU3 = u(true);
                        this.l.d();
                        if (iU3 == 44) {
                            iU = u(true);
                            if (iU != 34) {
                                this.l.d();
                                this.m = 13;
                                return 13;
                            }
                            if (iU == 39) {
                                this.l.d();
                                x();
                                this.m = 12;
                                return 12;
                            }
                            if (iU == 125) {
                                if (i7 == 5) {
                                    throw d("Expected name");
                                }
                                this.l.d();
                                this.m = 2;
                                return 2;
                            }
                            x();
                            if (!B((char) iU)) {
                                throw d("Expected name");
                            }
                            i8 = 14;
                        } else if (iU3 == 59) {
                            x();
                            iU = u(true);
                            if (iU != 34) {
                            }
                        } else {
                            if (iU3 != 125) {
                                throw d("Unterminated object");
                            }
                            i8 = 2;
                        }
                    }
                } else if (i7 == 4) {
                    iArr[i6] = 5;
                    int iU4 = u(true);
                    ffez ffezVar3 = this.l;
                    ffezVar3.d();
                    if (iU4 != 58) {
                        if (iU4 != 61) {
                            throw d("Expected ':'");
                        }
                        x();
                        if (this.k.F(1L) && ffezVar3.c(0L) == 62) {
                            ffezVar3.d();
                        }
                    }
                } else if (i7 == 6) {
                    iArr[i6] = 7;
                } else if (i7 == 7) {
                    i2 = 0;
                    if (u(false) == -1) {
                        i8 = 18;
                    } else {
                        x();
                    }
                } else {
                    i2 = 0;
                    if (i7 == 8) {
                        throw new IllegalStateException("JsonReader is closed");
                    }
                }
                this.m = i8;
                return i8;
            }
            int iU5 = u(true);
            this.l.d();
            if (iU5 != 44) {
                if (iU5 != 59) {
                    if (iU5 != 93) {
                        throw d("Unterminated array");
                    }
                    this.m = i8;
                    return i8;
                }
                x();
            }
            iU2 = u(true);
            if (iU2 != 34) {
                this.l.d();
                this.m = 9;
                return 9;
            }
            if (iU2 == 39) {
                x();
                this.l.d();
                this.m = 8;
                return 8;
            }
            if (iU2 != 44 && iU2 != 59) {
                if (iU2 == 91) {
                    this.l.d();
                    this.m = 3;
                    return 3;
                }
                if (iU2 != 93) {
                    if (iU2 == 123) {
                        this.l.d();
                        this.m = 1;
                        return 1;
                    }
                    ffez ffezVar4 = this.l;
                    byte bC = ffezVar4.c(0L);
                    if (bC == 116 || bC == 84) {
                        i3 = 5;
                        str2 = "TRUE";
                        str = "true";
                    } else if (bC == 102 || bC == 70) {
                        i3 = 6;
                        str2 = "FALSE";
                        str = "false";
                    } else {
                        if (bC != 110 && bC != 78) {
                            i3 = i2;
                            j2 = 0;
                            if (i3 == 0) {
                                return i3;
                            }
                            int i10 = i2;
                            int i11 = i10;
                            int i12 = i11;
                            boolean z = true;
                            long j4 = j2;
                            while (true) {
                                int i13 = i11 + 1;
                                if (!this.k.F(i13)) {
                                    ffez ffezVar5 = ffezVar4;
                                    break;
                                }
                                byte bC2 = ffezVar4.c(i11);
                                if (bC2 == 43) {
                                    ffezVar = ffezVar4;
                                    i5 = 6;
                                    if (i10 != 5) {
                                        break;
                                    }
                                    i10 = i5;
                                    ffezVar4 = ffezVar;
                                    i11 = i13;
                                    i2 = 0;
                                } else if (bC2 == 69 || bC2 == 101) {
                                    ffezVar = ffezVar4;
                                    i5 = 6;
                                    if (i10 != 2 && i10 != 4) {
                                        break;
                                    }
                                    i10 = 5;
                                    ffezVar4 = ffezVar;
                                    i11 = i13;
                                    i2 = 0;
                                } else if (bC2 == 45) {
                                    ffezVar = ffezVar4;
                                    i5 = 6;
                                    if (i10 == 0) {
                                        i10 = 1;
                                        i12 = 1;
                                        ffezVar4 = ffezVar;
                                        i11 = i13;
                                        i2 = 0;
                                    } else {
                                        if (i10 != 5) {
                                            break;
                                        }
                                        i10 = i5;
                                        ffezVar4 = ffezVar;
                                        i11 = i13;
                                        i2 = 0;
                                    }
                                } else if (bC2 == 46) {
                                    ffezVar = ffezVar4;
                                    i5 = 6;
                                    if (i10 != 2) {
                                        break;
                                    }
                                    i10 = 3;
                                    ffezVar4 = ffezVar;
                                    i11 = i13;
                                    i2 = 0;
                                } else {
                                    if (bC2 < 48 || bC2 > 57) {
                                        break;
                                    }
                                    if (i10 == 1 || i10 == 0) {
                                        ffezVar2 = ffezVar4;
                                        i5 = 6;
                                        j4 = -(bC2 - 48);
                                        i10 = 2;
                                    } else {
                                        if (i10 != 2) {
                                            ffezVar2 = ffezVar4;
                                            if (i10 == 3) {
                                                ffezVar = ffezVar2;
                                                i5 = 6;
                                                i10 = 4;
                                            } else {
                                                if (i10 != 5) {
                                                    i5 = 6;
                                                    if (i10 == 6) {
                                                    }
                                                } else {
                                                    i5 = 6;
                                                }
                                                i10 = 7;
                                            }
                                        } else {
                                            if (j4 == j2) {
                                                i4 = i2;
                                                ffezVar = ffezVar4;
                                                break;
                                            }
                                            ffez ffezVar6 = ffezVar4;
                                            long j5 = (10 * j4) - (bC2 - 48);
                                            z &= j4 > -922337203685477580L || (j4 == -922337203685477580L && j5 < j4);
                                            j4 = j5;
                                            ffezVar = ffezVar6;
                                            i5 = 6;
                                        }
                                        ffezVar4 = ffezVar;
                                        i11 = i13;
                                        i2 = 0;
                                    }
                                    ffezVar = ffezVar2;
                                    ffezVar4 = ffezVar;
                                    i11 = i13;
                                    i2 = 0;
                                }
                            }
                            if (i4 != 0) {
                                return i4;
                            }
                            if (!B(ffezVar.c(j2))) {
                                throw d("Expected value");
                            }
                            x();
                            this.m = 10;
                            return 10;
                        }
                        i3 = 7;
                        str2 = "NULL";
                        str = "null";
                    }
                    int i14 = 1;
                    while (true) {
                        int length = str.length();
                        if (i14 < length) {
                            int i15 = i14 + 1;
                            j2 = j3;
                            if (!this.k.F(i15) || ((c = ffezVar4.c(i14)) != str.charAt(i14) && c != str2.charAt(i14))) {
                                break;
                            }
                            i14 = i15;
                            j3 = j2;
                        } else {
                            j2 = j3;
                            int i16 = length + 1;
                            long j6 = length;
                            if (!this.k.F(i16) || !B(ffezVar4.c(j6))) {
                                ffezVar4.D(j6);
                                this.m = i3;
                            }
                        }
                    }
                    i3 = i2;
                    if (i3 == 0) {
                    }
                } else if (i7 == 1) {
                    this.l.d();
                    this.m = 4;
                    return 4;
                }
            }
            if (i7 != 1 && i7 != 2) {
                throw d("Unexpected value");
            }
            x();
            this.m = 7;
            return 7;
        }
        iArr[i6] = 2;
        i2 = 0;
        iU2 = u(true);
        if (iU2 != 34) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final int t(String str, qwl qwlVar) {
        String[] strArr = qwlVar.a;
        int length = strArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (str.equals(strArr[i2])) {
                this.m = 0;
                this.d[this.b - 1] = str;
                return i2;
            }
        }
        return -1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0045, code lost:
    
        if (r4 == 47) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0047, code lost:
    
        return 47;
     */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01ab A[EDGE_INSN: B:128:0x01ab->B:81:0x01ab BREAK  A[LOOP:2: B:28:0x0066->B:93:0x01cb], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x019b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final int u(boolean z) throws qwk, EOFException {
        ffez ffezVar;
        int i2;
        long j2;
        long j3;
        fffd fffdVar;
        long j4;
        while (true) {
            int i3 = 0;
            while (true) {
                fffb fffbVar = this.k;
                int i4 = i3 + 1;
                if (!fffbVar.F(i4)) {
                    if (z) {
                        throw new EOFException("End of input");
                    }
                    return -1;
                }
                ffezVar = this.l;
                byte bC = ffezVar.c(i3);
                if (bC == 10 || bC == 32 || bC == 13 || bC == 9) {
                    i3 = i4;
                } else {
                    ffezVar.D(i3);
                    if (bC != 47) {
                        i2 = 0;
                        if (bC != 35) {
                            return bC;
                        }
                        x();
                        z();
                    } else {
                        if (!fffbVar.F(2L)) {
                            return 47;
                        }
                        x();
                        long j5 = 1;
                        byte bC2 = ffezVar.c(1L);
                        if (bC2 != 42) {
                            break;
                        }
                        ffezVar.d();
                        ffezVar.d();
                        fffd fffdVar2 = j;
                        fffdVar2.getClass();
                        fffv fffvVar = (fffv) fffbVar;
                        if (fffvVar.c) {
                            throw new IllegalStateException("closed");
                        }
                        long j6 = 0;
                        long jMax = 0;
                        while (true) {
                            ffez ffezVar2 = fffvVar.b;
                            if (fffdVar2.b() <= 0) {
                                throw new IllegalArgumentException("bytes is empty");
                            }
                            if (jMax < j6) {
                                throw new IllegalArgumentException(a.u(jMax, "fromIndex < 0: "));
                            }
                            fffw fffwVar = ffezVar2.a;
                            if (fffwVar == null) {
                                fffdVar = fffdVar2;
                                j2 = j5;
                                j4 = -1;
                                i2 = 0;
                            } else {
                                long j7 = j5;
                                long j8 = ffezVar2.b;
                                if (j8 - jMax < jMax) {
                                    while (j8 > jMax) {
                                        fffwVar = fffwVar.g;
                                        fffwVar.getClass();
                                        j8 -= fffwVar.c - fffwVar.b;
                                    }
                                    i2 = 0;
                                    if (fffwVar == null) {
                                        fffdVar = fffdVar2;
                                        j2 = j7;
                                        j4 = -1;
                                    } else {
                                        byte[] bArr = fffdVar2.b;
                                        byte b = bArr[0];
                                        int iB = fffdVar2.b();
                                        j3 = -1;
                                        long j9 = (ffezVar2.b - iB) + j7;
                                        long j10 = j8;
                                        long j11 = jMax;
                                        while (j10 < j9) {
                                            j2 = j7;
                                            byte[] bArr2 = fffwVar.a;
                                            long j12 = j10;
                                            long j13 = j9;
                                            int iMin = (int) Math.min(fffwVar.c, (fffwVar.b + j13) - j12);
                                            int i5 = (int) ((fffwVar.b + j11) - j12);
                                            while (i5 < iMin) {
                                                int i6 = i5 + 1;
                                                if (bArr2[i5] == b && ffgf.c(fffwVar, i6, bArr, iB)) {
                                                    j4 = (i5 - fffwVar.b) + j12;
                                                    fffdVar = fffdVar2;
                                                    break;
                                                }
                                                i5 = i6;
                                            }
                                            j11 = j12 + (fffwVar.c - fffwVar.b);
                                            fffwVar = fffwVar.f;
                                            fffwVar.getClass();
                                            j10 = j11;
                                            j7 = j2;
                                            j9 = j13;
                                        }
                                        j2 = j7;
                                        fffdVar = fffdVar2;
                                        j4 = j3;
                                        if (j4 == j3) {
                                            break;
                                        }
                                        long j14 = ffezVar2.b;
                                        if (fffvVar.a.b(ffezVar2, 8192L) == j3) {
                                            j4 = j3;
                                            break;
                                        }
                                        jMax = Math.max(jMax, (j14 - fffdVar.b()) + j2);
                                        fffdVar2 = fffdVar;
                                        j5 = j2;
                                        j6 = 0;
                                    }
                                } else {
                                    j2 = j7;
                                    i2 = 0;
                                    j3 = -1;
                                    long j15 = 0;
                                    while (true) {
                                        long j16 = (fffwVar.c - fffwVar.b) + j15;
                                        if (j16 > jMax) {
                                            break;
                                        }
                                        fffwVar = fffwVar.f;
                                        fffwVar.getClass();
                                        j15 = j16;
                                    }
                                    if (fffwVar == null) {
                                        fffdVar = fffdVar2;
                                        j4 = j3;
                                        if (j4 == j3) {
                                        }
                                    } else {
                                        byte[] bArr3 = fffdVar2.b;
                                        byte b2 = bArr3[0];
                                        int iB2 = fffdVar2.b();
                                        long j17 = (ffezVar2.b - iB2) + j2;
                                        long j18 = j15;
                                        long j19 = jMax;
                                        while (j18 < j17) {
                                            fffdVar = fffdVar2;
                                            byte[] bArr4 = fffwVar.a;
                                            long j20 = j18;
                                            long j21 = j17;
                                            int iMin2 = (int) Math.min(fffwVar.c, (fffwVar.b + j17) - j20);
                                            int i7 = (int) ((fffwVar.b + j19) - j20);
                                            while (i7 < iMin2) {
                                                int i8 = i7 + 1;
                                                if (bArr4[i7] == b2 && ffgf.c(fffwVar, i8, bArr3, iB2)) {
                                                    j4 = (i7 - fffwVar.b) + j20;
                                                    break;
                                                }
                                                i7 = i8;
                                            }
                                            j19 = j20 + (fffwVar.c - fffwVar.b);
                                            fffwVar = fffwVar.f;
                                            fffwVar.getClass();
                                            j18 = j19;
                                            fffdVar2 = fffdVar;
                                            j17 = j21;
                                        }
                                        fffdVar = fffdVar2;
                                        j4 = j3;
                                        if (j4 == j3) {
                                        }
                                    }
                                }
                            }
                            j3 = -1;
                            if (j4 == j3) {
                            }
                        }
                        int i9 = j4 != j3 ? 1 : i2;
                        ffezVar.D(i9 != 0 ? j4 + fffdVar.b() : ffezVar.b);
                        if (i9 == 0) {
                            throw d("Unterminated comment");
                        }
                    }
                    i3 = i2;
                }
            }
            ffezVar.d();
            ffezVar.d();
            z();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final String v(fffd fffdVar) throws qwk {
        StringBuilder sb = null;
        while (true) {
            long j2 = this.k.j(fffdVar);
            if (j2 == -1) {
                throw d("Unterminated string");
            }
            ffez ffezVar = this.l;
            if (ffezVar.c(j2) != 92) {
                if (sb == null) {
                    String strO = ffezVar.o(j2);
                    ffezVar.d();
                    return strO;
                }
                sb.append(ffezVar.o(j2));
                ffezVar.d();
                return sb.toString();
            }
            if (sb == null) {
                sb = new StringBuilder();
            }
            sb.append(ffezVar.o(j2));
            ffezVar.d();
            sb.append(r());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final String w() {
        long j2 = this.k.j(h);
        return j2 != -1 ? this.l.o(j2) : this.l.n();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void x() throws qwk {
        throw d("Use JsonReader.setLenient(true) to accept malformed JSON");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void y(fffd fffdVar) throws qwk, EOFException {
        while (true) {
            long j2 = this.k.j(fffdVar);
            if (j2 == -1) {
                throw d("Unterminated string");
            }
            long j3 = 1 + j2;
            ffez ffezVar = this.l;
            if (ffezVar.c(j2) != 92) {
                ffezVar.D(j3);
                return;
            } else {
                ffezVar.D(j3);
                r();
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void z() throws EOFException {
        long j2 = this.k.j(i);
        ffez ffezVar = this.l;
        ffezVar.D(j2 != -1 ? j2 + 1 : ffezVar.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.qwn
    public final double a() throws qwk, NumberFormatException, EOFException {
        int iS = this.m;
        if (iS == 0) {
            iS = s();
        }
        if (iS == 16) {
            this.m = 0;
            int[] iArr = this.e;
            int i2 = this.b - 1;
            iArr[i2] = iArr[i2] + 1;
            return this.n;
        }
        if (iS == 17) {
            this.p = this.l.o(this.o);
        } else if (iS == 9) {
            this.p = v(g);
        } else if (iS == 8) {
            this.p = v(f);
        } else if (iS == 10) {
            this.p = w();
        } else if (iS != 11) {
            throw new qwj(qwl.b(this, "Expected a double but was "));
        }
        this.m = 11;
        try {
            double d = Double.parseDouble(this.p);
            if (Double.isNaN(d) || Double.isInfinite(d)) {
                throw new qwk("JSON forbids NaN and infinities: " + d + " at path " + e());
            }
            this.p = null;
            this.m = 0;
            int[] iArr2 = this.e;
            int i3 = this.b - 1;
            iArr2[i3] = iArr2[i3] + 1;
            return d;
        } catch (NumberFormatException unused) {
            throw new qwj("Expected a double but was " + this.p + " at path " + e());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.qwn
    public final int b() throws qwk, NumberFormatException, EOFException {
        String strV;
        int iS = this.m;
        if (iS == 0) {
            iS = s();
        }
        if (iS == 16) {
            long j2 = this.n;
            int i2 = (int) j2;
            if (j2 == i2) {
                this.m = 0;
                int[] iArr = this.e;
                int i3 = this.b - 1;
                iArr[i3] = iArr[i3] + 1;
                return i2;
            }
            throw new qwj("Expected an int but was " + j2 + " at path " + e());
        }
        if (iS == 17) {
            this.p = this.l.o(this.o);
        } else {
            if (iS == 9) {
                strV = v(g);
            } else if (iS == 8) {
                strV = v(f);
            } else if (iS != 11) {
                throw new qwj(qwl.b(this, "Expected an int but was "));
            }
            this.p = strV;
            try {
                int i4 = Integer.parseInt(strV);
                this.m = 0;
                int[] iArr2 = this.e;
                int i5 = this.b - 1;
                iArr2[i5] = iArr2[i5] + 1;
                return i4;
            } catch (NumberFormatException unused) {
            }
        }
        this.m = 11;
        try {
            double d = Double.parseDouble(this.p);
            int i6 = (int) d;
            if (i6 == d) {
                this.p = null;
                this.m = 0;
                int[] iArr3 = this.e;
                int i7 = this.b - 1;
                iArr3[i7] = iArr3[i7] + 1;
                return i6;
            }
            throw new qwj("Expected an int but was " + this.p + " at path " + e());
        } catch (NumberFormatException unused2) {
            throw new qwj("Expected an int but was " + this.p + " at path " + e());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.qwn
    public final int c(qwl qwlVar) throws qwk, EOFException {
        int iS = this.m;
        if (iS == 0) {
            iS = s();
        }
        if (iS < 12 || iS > 15) {
            return -1;
        }
        if (iS == 15) {
            return t(this.p, qwlVar);
        }
        int iG = this.k.g(qwlVar.b);
        if (iG != -1) {
            this.m = 0;
            this.d[this.b - 1] = qwlVar.a[iG];
            return iG;
        }
        String str = this.d[this.b - 1];
        String strF = f();
        int iT = t(strF, qwlVar);
        if (iT != -1) {
            return iT;
        }
        this.m = 15;
        this.p = strF;
        this.d[this.b - 1] = str;
        return -1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws EOFException {
        this.m = 0;
        this.c[0] = 8;
        this.b = 1;
        this.l.B();
        this.k.close();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.qwn
    public final String f() throws qwk, EOFException {
        String strV;
        int iS = this.m;
        if (iS == 0) {
            iS = s();
        }
        if (iS == 14) {
            strV = w();
        } else if (iS == 13) {
            strV = v(g);
        } else if (iS == 12) {
            strV = v(f);
        } else {
            if (iS != 15) {
                throw new qwj(qwl.b(this, "Expected a name but was "));
            }
            strV = this.p;
        }
        this.m = 0;
        this.d[this.b - 1] = strV;
        return strV;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.qwn
    public final String g() throws qwk, EOFException {
        String strO;
        int iS = this.m;
        if (iS == 0) {
            iS = s();
        }
        if (iS == 10) {
            strO = w();
        } else if (iS == 9) {
            strO = v(g);
        } else if (iS == 8) {
            strO = v(f);
        } else if (iS == 11) {
            strO = this.p;
            this.p = null;
        } else if (iS == 16) {
            strO = Long.toString(this.n);
        } else {
            if (iS != 17) {
                throw new qwj(qwl.b(this, "Expected a string but was "));
            }
            strO = this.l.o(this.o);
        }
        this.m = 0;
        int[] iArr = this.e;
        int i2 = this.b - 1;
        iArr[i2] = iArr[i2] + 1;
        return strO;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.qwn
    public final void h() throws qwk, EOFException {
        int iS = this.m;
        if (iS == 0) {
            iS = s();
        }
        if (iS != 3) {
            throw new qwj(qwl.b(this, "Expected BEGIN_ARRAY but was "));
        }
        l(1);
        this.e[this.b - 1] = 0;
        this.m = 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.qwn
    public final void i() throws qwk, EOFException {
        int iS = this.m;
        if (iS == 0) {
            iS = s();
        }
        if (iS != 1) {
            throw new qwj(qwl.b(this, "Expected BEGIN_OBJECT but was "));
        }
        l(3);
        this.m = 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.qwn
    public final void j() throws qwk, EOFException {
        int iS = this.m;
        if (iS == 0) {
            iS = s();
        }
        if (iS != 4) {
            throw new qwj(qwl.b(this, "Expected END_ARRAY but was "));
        }
        int i2 = this.b;
        this.b = i2 - 1;
        int[] iArr = this.e;
        int i3 = i2 - 2;
        iArr[i3] = iArr[i3] + 1;
        this.m = 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.qwn
    public final void k() throws qwk, EOFException {
        int iS = this.m;
        if (iS == 0) {
            iS = s();
        }
        if (iS != 2) {
            throw new qwj(qwl.b(this, "Expected END_OBJECT but was "));
        }
        int i2 = this.b;
        int i3 = i2 - 1;
        this.b = i3;
        this.d[i3] = null;
        int[] iArr = this.e;
        int i4 = i2 - 2;
        iArr[i4] = iArr[i4] + 1;
        this.m = 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.qwn
    public final void m() throws qwk, EOFException {
        int iS = this.m;
        if (iS == 0) {
            iS = s();
        }
        if (iS == 14) {
            A();
        } else if (iS == 13) {
            y(g);
        } else if (iS == 12) {
            y(f);
        } else if (iS != 15) {
            throw new qwj(qwl.b(this, "Expected a name but was "));
        }
        this.m = 0;
        this.d[this.b - 1] = "null";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.qwn
    public final void n() throws qwk, EOFException {
        int i2 = 0;
        do {
            int iS = this.m;
            if (iS == 0) {
                iS = s();
            }
            if (iS == 3) {
                l(1);
            } else if (iS == 1) {
                l(3);
            } else {
                if (iS == 4) {
                    i2--;
                    if (i2 < 0) {
                        throw new qwj(qwl.b(this, "Expected a value but was "));
                    }
                    this.b--;
                } else if (iS == 2) {
                    i2--;
                    if (i2 < 0) {
                        throw new qwj(qwl.b(this, "Expected a value but was "));
                    }
                    this.b--;
                } else if (iS == 14 || iS == 10) {
                    A();
                } else if (iS == 9 || iS == 13) {
                    y(g);
                } else if (iS == 8 || iS == 12) {
                    y(f);
                } else if (iS == 17) {
                    this.l.D(this.o);
                } else if (iS == 18) {
                    throw new qwj(qwl.b(this, "Expected a value but was "));
                }
                this.m = 0;
            }
            i2++;
            this.m = 0;
        } while (i2 != 0);
        int[] iArr = this.e;
        int i3 = this.b - 1;
        iArr[i3] = iArr[i3] + 1;
        this.d[i3] = "null";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.qwn
    public final boolean o() throws qwk, EOFException {
        int iS = this.m;
        if (iS == 0) {
            iS = s();
        }
        return (iS == 2 || iS == 4 || iS == 18) ? false : true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.qwn
    public final boolean p() throws qwk, EOFException {
        int iS = this.m;
        if (iS == 0) {
            iS = s();
        }
        if (iS == 5) {
            this.m = 0;
            int[] iArr = this.e;
            int i2 = this.b - 1;
            iArr[i2] = iArr[i2] + 1;
            return true;
        }
        if (iS != 6) {
            throw new qwj(qwl.b(this, "Expected a boolean but was "));
        }
        this.m = 0;
        int[] iArr2 = this.e;
        int i3 = this.b - 1;
        iArr2[i3] = iArr2[i3] + 1;
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.qwn
    public final int q() throws qwk, EOFException {
        int iS = this.m;
        if (iS == 0) {
            iS = s();
        }
        switch (iS) {
            case 1:
                return 3;
            case 2:
                return 4;
            case 3:
                return 1;
            case 4:
                return 2;
            case 5:
            case 6:
                return 8;
            case 7:
                return 9;
            case 8:
            case 9:
            case 10:
            case 11:
                return 6;
            case 12:
            case 13:
            case 14:
            case 15:
                return 5;
            case 16:
            case 17:
                return 7;
            default:
                return 10;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "JsonReader(" + this.k.toString() + ")";
    }
}
