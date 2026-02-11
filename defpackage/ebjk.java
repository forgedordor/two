package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ebjk {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0068 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ebjw a(InputStream inputStream) throws IOException, NumberFormatException {
        int i;
        long j;
        int i2 = inputStream.read();
        StringBuilder sb = new StringBuilder();
        while (i2 != 32) {
            if (i2 == -1) {
                return null;
            }
            i2 = inputStream.read();
        }
        do {
            i = inputStream.read();
            if (i != 32) {
                sb.append((char) i);
            }
            if (i == 32) {
                break;
            }
        } while (i != -1);
        if (i == -1) {
            return null;
        }
        String string = sb.toString();
        int i3 = 0;
        sb.setLength(0);
        int i4 = inputStream.read();
        int i5 = -1;
        while (i4 != 13 && i4 != -1) {
            if (i4 != 32) {
                sb.append((char) i4);
            } else if (i5 == -1) {
                try {
                    i5 = Integer.parseInt(sb.toString());
                    sb.setLength(0);
                } catch (NumberFormatException unused) {
                    return null;
                }
            } else {
                i4 = 32;
                sb.append((char) i4);
            }
            i4 = inputStream.read();
        }
        String string2 = "";
        if (i5 == -1) {
            try {
                i5 = Integer.parseInt(sb.toString());
            } catch (NumberFormatException unused2) {
                i5 = -1;
            }
            try {
                sb.setLength(0);
            } catch (NumberFormatException unused3) {
                string2 = sb.toString();
                inputStream.read();
                if (i4 != -1) {
                }
            }
        }
        inputStream.read();
        if (i4 != -1) {
            return null;
        }
        ebjw ebjnVar = i5 >= 0 ? new ebjn(string, i5, sb.toString()) : new ebjm(string, string2);
        sb.setLength(0);
        int i6 = inputStream.read();
        while (true) {
            if (i6 == 13 || i6 == -1) {
                break;
            }
            while (i6 != 58 && i6 != -1) {
                sb.append((char) i6);
                i6 = inputStream.read();
            }
            String string3 = sb.toString();
            sb.setLength(0);
            inputStream.read();
            while (true) {
                int i7 = inputStream.read();
                if (i7 == 13 || i7 == -1) {
                    break;
                }
                sb.append((char) i7);
            }
            String string4 = sb.toString();
            sb.setLength(0);
            ebjnVar.g(string3, string4);
            inputStream.read();
            i6 = inputStream.read();
            int i8 = 45;
            if (i6 == 45) {
                inputStream.skip((ebjb.d - 1) + ebjnVar.d.length());
                ebjnVar.e = inputStream.read();
                while (i8 != 13 && i8 != -1) {
                    i8 = inputStream.read();
                }
            }
        }
        if (!ebjnVar.c()) {
            return null;
        }
        int i9 = inputStream.read();
        if (ebjnVar.e < 0) {
            if (i9 == -1) {
                return null;
            }
            if ("SEND".equals(string2)) {
                ebjm ebjmVar = (ebjm) ebjnVar;
                String strE = ebjmVar.e("Byte-Range");
                if (strE != null && strE.endsWith("/0")) {
                    return null;
                }
                String strE2 = ebjmVar.e("Byte-Range");
                if (strE2 == null) {
                    throw new IllegalStateException("expected non-null byteRange");
                }
                int iIndexOf = strE2.indexOf("-");
                int iIndexOf2 = strE2.indexOf("/");
                int i10 = Integer.MIN_VALUE;
                if (iIndexOf != -1 && iIndexOf2 != -1) {
                    String strSubstring = strE2.substring(0, iIndexOf);
                    String strSubstring2 = strE2.substring(iIndexOf + 1, iIndexOf2);
                    if ("*".equals(strSubstring2)) {
                        i10 = -1;
                    } else {
                        try {
                            int i11 = Integer.parseInt(strSubstring);
                            int i12 = Integer.parseInt(strSubstring2);
                            if (i11 <= i12) {
                                i10 = (i12 - i11) + 1;
                            }
                        } catch (NumberFormatException unused4) {
                        }
                    }
                }
                int iIndexOf3 = strE2.indexOf("/");
                if (iIndexOf3 == -1) {
                    j = -2147483648L;
                    if (j != -2147483648L) {
                    }
                    throw new IOException("Invalid byte range: ".concat(strE2));
                }
                int i13 = iIndexOf3 + 1;
                if ("*".equals(strE2.substring(i13))) {
                    j = -1;
                } else {
                    try {
                        j = Long.parseLong(strE2.substring(i13));
                    } catch (NumberFormatException unused5) {
                    }
                }
                if (j != -2147483648L || i10 < -1) {
                    throw new IOException("Invalid byte range: ".concat(strE2));
                }
                if (i10 == -1) {
                    String str = ebjmVar.d;
                    byte[] bArr = new byte[4096];
                    byte[] bytes = "\r\n-------".concat(String.valueOf(str)).getBytes();
                    ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
                    int i14 = 0;
                    while (true) {
                        int i15 = inputStream.read();
                        if (i15 < 0) {
                            throw new IOException("EOS reached");
                        }
                        i14 = i15 == bytes[i14] ? i14 + 1 : i15 == bytes[0] ? 1 : 0;
                        byteBufferWrap.put((byte) i15);
                        int length = bytes.length;
                        if (i14 == length) {
                            dhja.c("End of transaction: %s", str);
                            ebjmVar.a.f(bArr, byteBufferWrap.position() - length);
                            break;
                        }
                        if (byteBufferWrap.remaining() == 0) {
                            if (i14 > 0) {
                                ebjmVar.a.f(bArr, 4096 - i14);
                                System.arraycopy(bytes, 0, bArr, 0, i14);
                                byteBufferWrap.position(i14);
                            } else {
                                ebjmVar.a.f(bArr, 4096);
                                byteBufferWrap.rewind();
                            }
                        }
                    }
                } else {
                    byte[] bArr2 = new byte[i10];
                    while (i3 < i10) {
                        int i16 = inputStream.read(bArr2, i3, i10 - i3);
                        if (i16 == -1) {
                            break;
                        }
                        i3 += i16;
                    }
                    ebjmVar.a.a(bArr2);
                    inputStream.read();
                    inputStream.read();
                    b(inputStream, new byte[256], ebjb.d + ebjmVar.d.length());
                }
                ebjmVar.e = inputStream.read();
                inputStream.read();
                inputStream.read();
            }
        }
        return ebjnVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static void b(InputStream inputStream, byte[] bArr, int i) throws IOException {
        int i2 = 0;
        while (i2 < i) {
            try {
                i2 += inputStream.read(bArr, i2, i - i2);
            } catch (IndexOutOfBoundsException e) {
                throw new IOException("Invalid ID length", e);
            }
        }
    }
}
