package defpackage;

import java.net.InetAddress;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fcrd {
    public String a;
    public String b;
    public int c = -1;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:100:?, code lost:
    
        return r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x008b, code lost:
    
        if ((r12 - r10) == 0) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x008d, code lost:
    
        r3[r7] = (byte) r14;
        r7 = r7 + 1;
        r10 = r12;
        r11 = r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00d5, code lost:
    
        r16 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00d7, code lost:
    
        if (r8 == 16) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00d9, code lost:
    
        if (r9 != (-1)) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00db, code lost:
    
        return r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00dc, code lost:
    
        r0 = r8 - r9;
        java.lang.System.arraycopy(r3, r9, r3, 16 - r0, r0);
        java.util.Arrays.fill(r3, r9, (16 - r8) + r9, (byte) 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x00ec, code lost:
    
        return java.net.InetAddress.getByAddress(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x00f2, code lost:
    
        throw new java.lang.AssertionError();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static InetAddress b(String str, int i) {
        InetAddress inetAddress;
        InetAddress inetAddress2;
        byte[] bArr = new byte[16];
        int i2 = 1;
        int i3 = -1;
        int i4 = -1;
        int i5 = 0;
        while (true) {
            InetAddress inetAddress3 = null;
            if (i2 >= i) {
                break;
            }
            if (i5 == 16) {
                return null;
            }
            int i6 = i2 + 2;
            if (i6 > i || !str.regionMatches(i2, "::", 0, 2)) {
                if (i5 == 0) {
                    inetAddress = null;
                    i4 = i2;
                } else if (str.regionMatches(i2, ":", 0, 1)) {
                    i4 = i2 + 1;
                    inetAddress = null;
                } else {
                    if (!str.regionMatches(i2, ".", 0, 1)) {
                        return null;
                    }
                    int i7 = i5 - 2;
                    int i8 = i7;
                    while (i4 < i) {
                        if (i8 != 16) {
                            if (i8 != i7) {
                                if (str.charAt(i4) == '.') {
                                    i4++;
                                }
                            }
                            int i9 = 0;
                            int i10 = i4;
                            while (true) {
                                if (i10 >= i) {
                                    inetAddress2 = inetAddress3;
                                    break;
                                }
                                char cCharAt = str.charAt(i10);
                                inetAddress2 = inetAddress3;
                                if (cCharAt < '0' || cCharAt > '9') {
                                    break;
                                }
                                if (i9 == 0) {
                                    if (i4 != i10) {
                                        return inetAddress2;
                                    }
                                    i9 = 0;
                                }
                                i9 = ((i9 * 10) + cCharAt) - 48;
                                if (i9 > 255) {
                                    return inetAddress2;
                                }
                                i10++;
                                inetAddress3 = inetAddress2;
                            }
                        }
                        return inetAddress3;
                    }
                    InetAddress inetAddress4 = inetAddress3;
                    if (i8 != i5 + 2) {
                        return inetAddress4;
                    }
                    i5 += 2;
                }
            } else {
                if (i3 != -1) {
                    return null;
                }
                i5 += 2;
                if (i6 == i) {
                    i3 = i5;
                    break;
                }
                i3 = i5;
                inetAddress = null;
                i4 = i6;
            }
            int i11 = 0;
            i2 = i4;
            while (i2 < i) {
                int iA = fcre.a(str.charAt(i2));
                if (iA == -1) {
                    break;
                }
                i2++;
                i11 = (i11 << 4) + iA;
            }
            int i12 = i2 - i4;
            if (i12 == 0 || i12 > 4) {
                break;
            }
            int i13 = i5 + 1;
            bArr[i5] = (byte) (255 & (i11 >>> 8));
            i5 += 2;
            bArr[i13] = (byte) (i11 & 255);
        }
        return inetAddress;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final int a() {
        int i = this.c;
        return i != -1 ? i : fcre.b(this.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append("://");
        if (this.b.indexOf(58) != -1) {
            sb.append('[');
            sb.append(this.b);
            sb.append(']');
        } else {
            sb.append(this.b);
        }
        int iA = a();
        if (iA != fcre.b(this.a)) {
            sb.append(':');
            sb.append(iA);
        }
        return sb.toString();
    }
}
