package defpackage;

import java.io.BufferedOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class boi extends FilterOutputStream {
    private static final byte[] a = "Exif\u0000\u0000".getBytes(boc.a);
    private final boh b;
    private final byte[] c;
    private final ByteBuffer d;
    private int e;
    private int f;
    private int g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boi(OutputStream outputStream, boh bohVar) {
        super(new BufferedOutputStream(outputStream, 65536));
        this.c = new byte[1];
        this.d = ByteBuffer.allocate(4);
        this.e = 0;
        this.b = bohVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final int a(int i, byte[] bArr, int i2, int i3) {
        ByteBuffer byteBuffer = this.d;
        int iMin = Math.min(i3, i - byteBuffer.position());
        byteBuffer.put(bArr, i2, iMin);
        return iMin;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(int i) throws IOException {
        byte[] bArr = this.c;
        bArr[0] = (byte) (i & 255);
        write(bArr);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    /* JADX WARN: Code restructure failed: missing block: B:119:0x0336, code lost:
    
        if (r3 <= 0) goto L155;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x0338, code lost:
    
        r17.out.write(r18, r2, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x033d, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:?, code lost:
    
        return;
     */
    @Override // java.io.FilterOutputStream, java.io.OutputStream
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void write(byte[] bArr, int i, int i2) throws IOException {
        int[] iArr;
        int[] iArr2;
        int i3 = i;
        int i4 = i2;
        while (true) {
            int i5 = this.f;
            int i6 = 2;
            if ((i5 <= 0 && this.g <= 0 && this.e == 2) || i4 <= 0) {
                break;
            }
            if (i5 > 0) {
                int iMin = Math.min(i4, i5);
                i4 -= iMin;
                this.f -= iMin;
                i3 += iMin;
            }
            int i7 = this.g;
            if (i7 > 0) {
                int iMin2 = Math.min(i4, i7);
                this.out.write(bArr, i3, iMin2);
                i4 -= iMin2;
                this.g -= iMin2;
                i3 += iMin2;
            }
            if (i4 == 0) {
                return;
            }
            int i8 = this.e;
            int i9 = 4;
            if (i8 == 0) {
                int iA = a(2, bArr, i3, i4);
                i3 += iA;
                i4 -= iA;
                ByteBuffer byteBuffer = this.d;
                if (byteBuffer.position() < 2) {
                    return;
                }
                byteBuffer.rewind();
                if (byteBuffer.getShort() == -40) {
                    this.out.write(byteBuffer.array(), 0, 2);
                    this.e = 1;
                    byteBuffer.rewind();
                    bnp bnpVar = new bnp(this.out, ByteOrder.BIG_ENDIAN);
                    bnpVar.b((short) -31);
                    String str = boh.d;
                    int[] iArr3 = new int[4];
                    int[] iArr4 = new int[4];
                    boj[] bojVarArr = boh.a;
                    int i10 = 0;
                    while (i10 < i9) {
                        boj bojVar = bojVarArr[i10];
                        int i11 = 0;
                        while (i11 < i9) {
                            this.b.a(i11).remove(bojVar.b);
                            i11++;
                            i9 = 4;
                        }
                        i10++;
                        i9 = 4;
                    }
                    boh bohVar = this.b;
                    if (!bohVar.a(1).isEmpty()) {
                        bohVar.a(0).put(bojVarArr[1].b, boc.b(0L, bohVar.e));
                    }
                    if (!bohVar.a(2).isEmpty()) {
                        bohVar.a(0).put(bojVarArr[2].b, boc.b(0L, bohVar.e));
                    }
                    if (!bohVar.a(3).isEmpty()) {
                        bohVar.a(1).put(bojVarArr[3].b, boc.b(0L, bohVar.e));
                    }
                    int i12 = 0;
                    for (int i13 = 4; i12 < i13; i13 = 4) {
                        Iterator it = bohVar.a(i12).entrySet().iterator();
                        int i14 = 0;
                        while (it.hasNext()) {
                            int iA2 = ((boc) ((Map.Entry) it.next()).getValue()).a();
                            if (iA2 > 4) {
                                i14 += iA2;
                            }
                        }
                        iArr4[i12] = iArr4[i12] + i14;
                        i12++;
                    }
                    int size = 8;
                    for (int i15 = 0; i15 < 4; i15++) {
                        if (!bohVar.a(i15).isEmpty()) {
                            iArr3[i15] = size;
                            size += (bohVar.a(i15).size() * 12) + 6 + iArr4[i15];
                        }
                    }
                    int i16 = size + 8;
                    if (!bohVar.a(1).isEmpty()) {
                        bohVar.a(0).put(bojVarArr[1].b, boc.b(iArr3[1], bohVar.e));
                    }
                    if (!bohVar.a(2).isEmpty()) {
                        bohVar.a(0).put(bojVarArr[2].b, boc.b(iArr3[2], bohVar.e));
                    }
                    if (!bohVar.a(3).isEmpty()) {
                        bohVar.a(1).put(bojVarArr[3].b, boc.b(iArr3[3], bohVar.e));
                    }
                    bnpVar.d(i16);
                    bnpVar.write(a);
                    ByteOrder byteOrder = bohVar.e;
                    bnpVar.b(byteOrder == ByteOrder.BIG_ENDIAN ? (short) 19789 : (short) 18761);
                    bnpVar.b = byteOrder;
                    bnpVar.d(42);
                    bnpVar.c(8L);
                    int i17 = 0;
                    int i18 = 4;
                    while (i17 < i18) {
                        if (bohVar.a(i17).isEmpty()) {
                            iArr = iArr3;
                        } else {
                            bnpVar.d(bohVar.a(i17).size());
                            int size2 = iArr3[i17] + i6 + (bohVar.a(i17).size() * 12) + 4;
                            for (Map.Entry entry : bohVar.a(i17).entrySet()) {
                                boj bojVar2 = (boj) ((HashMap) bog.a.get(i17)).get(entry.getKey());
                                lcg.j(bojVar2, "Tag not supported: " + ((String) entry.getKey()) + ". Tag needs to be ported from ExifInterface to ExifData.");
                                boc bocVar = (boc) entry.getValue();
                                int iA3 = bocVar.a();
                                bnpVar.d(bojVar2.a);
                                bnpVar.d(bocVar.d);
                                bnpVar.a(bocVar.e);
                                if (iA3 > 4) {
                                    iArr2 = iArr3;
                                    bnpVar.c(size2);
                                    size2 += iA3;
                                } else {
                                    iArr2 = iArr3;
                                    bnpVar.write(bocVar.f);
                                    if (iA3 < 4) {
                                        for (int i19 = 4; iA3 < i19; i19 = 4) {
                                            bnpVar.a.write(0);
                                            iA3++;
                                        }
                                    }
                                }
                                iArr3 = iArr2;
                            }
                            iArr = iArr3;
                            bnpVar.c(0L);
                            Iterator it2 = bohVar.a(i17).entrySet().iterator();
                            while (it2.hasNext()) {
                                byte[] bArr2 = ((boc) ((Map.Entry) it2.next()).getValue()).f;
                                int length = bArr2.length;
                                if (length > 4) {
                                    bnpVar.write(bArr2, 0, length);
                                }
                            }
                        }
                        i18 = 4;
                        i17++;
                        iArr3 = iArr;
                        i6 = 2;
                    }
                    bnpVar.b = ByteOrder.BIG_ENDIAN;
                } else {
                    throw new IOException("Not a valid jpeg image, cannot write exif");
                }
            } else if (i8 != 1) {
                continue;
            } else {
                int iA4 = a(4, bArr, i3, i4);
                i3 += iA4;
                i4 -= iA4;
                ByteBuffer byteBuffer2 = this.d;
                if (byteBuffer2.position() == 2 && byteBuffer2.getShort() == -39) {
                    this.out.write(byteBuffer2.array(), 0, 2);
                    byteBuffer2.rewind();
                }
                if (byteBuffer2.position() < 4) {
                    return;
                }
                byteBuffer2.rewind();
                short s = byteBuffer2.getShort();
                if (s == -31) {
                    this.f = ((char) byteBuffer2.getShort()) - 2;
                    this.e = 2;
                } else if (s >= -64 && s <= -49 && s != -60 && s != -56 && s != -52) {
                    this.out.write(byteBuffer2.array(), 0, 4);
                    this.e = 2;
                } else {
                    this.out.write(byteBuffer2.array(), 0, 4);
                    this.g = ((char) byteBuffer2.getShort()) - 2;
                }
                byteBuffer2.rewind();
            }
        }
    }
}
