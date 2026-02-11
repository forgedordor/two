package defpackage;

import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.UnknownHostException;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fgwj {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static int a(int i) {
        if (i == 1) {
            return 4;
        }
        if (i == 2) {
            return 16;
        }
        throw new IllegalArgumentException("unknown address family");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static int b(InetAddress inetAddress) {
        if (inetAddress instanceof Inet4Address) {
            return 1;
        }
        if (inetAddress instanceof Inet6Address) {
            return 2;
        }
        throw new IllegalArgumentException("unknown address family");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String c(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(bArr[0] & 255);
        stringBuffer.append(".");
        stringBuffer.append(bArr[1] & 255);
        stringBuffer.append(".");
        stringBuffer.append(bArr[2] & 255);
        stringBuffer.append(".");
        stringBuffer.append(bArr[3] & 255);
        return stringBuffer.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static InetAddress d(InetAddress inetAddress, int i) {
        int i2;
        int iA = a(b(inetAddress)) * 8;
        if (i > iA) {
            throw new IllegalArgumentException("invalid mask length");
        }
        if (i == iA) {
            return inetAddress;
        }
        byte[] address = inetAddress.getAddress();
        int i3 = i >> 3;
        int i4 = i3 + 1;
        while (true) {
            if (i4 >= address.length) {
                break;
            }
            address[i4] = 0;
            i4++;
        }
        int i5 = 0;
        for (i2 = 0; i2 < (i & 7); i2++) {
            i5 |= 1 << (7 - i2);
        }
        address[i3] = (byte) (address[i3] & i5);
        try {
            return InetAddress.getByAddress(address);
        } catch (UnknownHostException unused) {
            throw new IllegalArgumentException("invalid address");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0085, code lost:
    
        if (r13[r8].length() == 0) goto L44;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static byte[] e(String str, int i) throws NumberFormatException {
        int i2;
        byte[] bArrE;
        if (i == 1) {
            byte[] bArr = new byte[4];
            int length = str.length();
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            int i6 = 0;
            while (true) {
                if (i3 < length) {
                    char cCharAt = str.charAt(i3);
                    if (cCharAt >= '0' && cCharAt <= '9') {
                        if (i5 == 3 || (i5 > 0 && i6 == 0)) {
                            break;
                        }
                        i5++;
                        i6 = (i6 * 10) + (cCharAt - '0');
                        if (i6 > 255) {
                            break;
                        }
                        i3++;
                    } else {
                        if (cCharAt != '.' || i4 == 3 || i5 == 0) {
                            break;
                        }
                        bArr[i4] = (byte) i6;
                        i5 = 0;
                        i4++;
                        i6 = 0;
                        i3++;
                    }
                } else if (i4 == 3 && i5 != 0) {
                    bArr[3] = (byte) i6;
                    return bArr;
                }
            }
            return null;
        }
        byte[] bArr2 = new byte[16];
        int i7 = -1;
        String[] strArrSplit = str.split(":", -1);
        int length2 = strArrSplit.length;
        int i8 = length2 - 1;
        if (strArrSplit[0].length() != 0) {
            i2 = 0;
        } else {
            if (i8 <= 0 || strArrSplit[1].length() != 0) {
                return null;
            }
            i2 = 1;
        }
        if (strArrSplit[i8].length() == 0) {
            if (i8 - i2 > 0) {
                i8 = length2 - 2;
            }
            return null;
        }
        if ((i8 - i2) + 1 > 8) {
            return null;
        }
        int i9 = 0;
        while (true) {
            if (i2 > i8) {
                break;
            }
            if (strArrSplit[i2].length() == 0) {
                if (i7 >= 0) {
                    return null;
                }
                i7 = i9;
            } else if (strArrSplit[i2].indexOf(46) < 0) {
                for (int i10 = 0; i10 < strArrSplit[i2].length(); i10++) {
                    try {
                        if (Character.digit(strArrSplit[i2].charAt(i10), 16) < 0) {
                            return null;
                        }
                    } catch (NumberFormatException unused) {
                    }
                }
                int i11 = Integer.parseInt(strArrSplit[i2], 16);
                if (i11 > 65535 || i11 < 0) {
                    return null;
                }
                int i12 = i9 + 1;
                bArr2[i9] = (byte) (i11 >>> 8);
                i9 += 2;
                bArr2[i12] = (byte) (i11 & 255);
            } else {
                if (i2 < i8 || i2 > 6 || (bArrE = e(strArrSplit[i2], 1)) == null) {
                    return null;
                }
                int i13 = 0;
                while (i13 < 4) {
                    bArr2[i9] = bArrE[i13];
                    i13++;
                    i9++;
                }
            }
            i2++;
        }
        if (i9 < 16 && i7 < 0) {
            return null;
        }
        if (i7 >= 0) {
            int i14 = (16 - i9) + i7;
            System.arraycopy(bArr2, i7, bArr2, i14, i9 - i7);
            while (i7 < i14) {
                bArr2[i7] = 0;
                i7++;
            }
        }
        return bArr2;
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static InetAddress[] f(String str) throws NumberFormatException, UnknownHostException {
        InetAddress byAddress;
        try {
            try {
                byte[] bArrE = e(str, 1);
                if (bArrE != null) {
                    byAddress = InetAddress.getByAddress(str, bArrE);
                } else {
                    byte[] bArrE2 = e(str, 2);
                    if (bArrE2 == null) {
                        StringBuffer stringBuffer = new StringBuffer("Invalid address: ");
                        stringBuffer.append(str);
                        throw new UnknownHostException(stringBuffer.toString());
                    }
                    byAddress = InetAddress.getByAddress(str, bArrE2);
                }
                return new InetAddress[]{byAddress};
            } catch (UnknownHostException unused) {
                fgya fgyaVar = new fgya(str, 1);
                fgzh[] fgzhVarArrE = fgyaVar.e();
                if (fgzhVarArrE != null) {
                    fgzh[] fgzhVarArrE2 = new fgya(str, 28).e();
                    if (fgzhVarArrE2 != null) {
                        int length = fgzhVarArrE.length;
                        int length2 = fgzhVarArrE2.length;
                        fgzh[] fgzhVarArr = new fgzh[length + length2];
                        System.arraycopy(fgzhVarArrE, 0, fgzhVarArr, 0, length);
                        System.arraycopy(fgzhVarArrE2, 0, fgzhVarArr, length, length2);
                        fgzhVarArrE = fgzhVarArr;
                    }
                } else if (fgyaVar.a() != 4 || (fgzhVarArrE = new fgya(str, 28).e()) == null) {
                    throw new UnknownHostException("unknown host");
                }
                InetAddress[] inetAddressArr = new InetAddress[fgzhVarArrE.length];
                for (int i = 0; i < fgzhVarArrE.length; i++) {
                    fgzh fgzhVar = fgzhVarArrE[i];
                    inetAddressArr[i] = InetAddress.getByAddress(str, (fgzhVar instanceof fgwi ? ((fgwi) fgzhVar).e() : ((fgwe) fgzhVar).e()).getAddress());
                }
                return inetAddressArr;
            }
        } catch (fhae unused2) {
            throw new UnknownHostException("invalid name");
        }
    }
}
