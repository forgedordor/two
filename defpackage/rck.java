package defpackage;

import android.graphics.Bitmap;
import android.util.Log;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class rck implements rcg {
    private static final String k = "rck";
    public ByteBuffer a;
    public byte[] b;
    public byte[] c;
    public int[] d;
    public int e;
    public Bitmap g;
    public Boolean h;
    public final rqq j;
    private int[] l;
    private short[] n;
    private byte[] o;
    private byte[] p;
    private boolean q;
    private int r;
    private int s;
    private int t;
    private int u;
    private final int[] m = new int[256];
    public Bitmap.Config i = Bitmap.Config.ARGB_8888;
    public rci f = new rci();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public rck(rqq rqqVar, rci rciVar, ByteBuffer byteBuffer, int i) {
        this.j = rqqVar;
        c(rciVar, byteBuffer, i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final int d() {
        return this.a.get() & 255;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final Bitmap e() {
        Boolean bool = this.h;
        Bitmap.Config config = (bool == null || bool.booleanValue()) ? Bitmap.Config.ARGB_8888 : this.i;
        Bitmap bitmapB = this.j.a.b(this.u, this.t, config);
        bitmapB.setHasAlpha(true);
        return bitmapB;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:289:? */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00f6  */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v17, types: [short] */
    /* JADX WARN: Type inference failed for: r6v19 */
    @Override // defpackage.rcg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized Bitmap a() {
        int i;
        byte b;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int[] iArr;
        int i8;
        boolean z;
        int i9;
        int i10;
        int i11;
        short[] sArr;
        short s;
        int i12;
        Bitmap bitmap;
        if (this.f.c <= 0 || this.e < 0) {
            String str = k;
            if (Log.isLoggable(str, 3)) {
                Log.d(str, "Unable to decode frame, frameCount=" + this.f.c + ", framePointer=" + this.e);
            }
            this.r = 1;
        }
        int i13 = this.r;
        if (i13 != 1 && i13 != 2) {
            byte b2 = 0;
            this.r = 0;
            if (this.b == null) {
                this.b = this.j.c(255);
            }
            rch rchVar = (rch) this.f.e.get(this.e);
            int i14 = -1;
            int i15 = this.e - 1;
            rch rchVar2 = i15 >= 0 ? (rch) this.f.e.get(i15) : null;
            int[] iArr2 = rchVar.k;
            if (iArr2 == null) {
                iArr2 = this.f.a;
            }
            this.l = iArr2;
            if (iArr2 == null) {
                String str2 = k;
                if (Log.isLoggable(str2, 3)) {
                    Log.d(str2, "No valid color table found for frame #" + this.e);
                }
                this.r = 1;
                return null;
            }
            if (rchVar.f) {
                int[] iArr3 = this.m;
                System.arraycopy(iArr2, 0, iArr3, 0, 256);
                this.l = iArr3;
                iArr3[rchVar.h] = 0;
                if (rchVar.g == 2 && this.e == 0) {
                    this.h = true;
                }
            }
            int[] iArr4 = this.d;
            if (rchVar2 == null) {
                Bitmap bitmap2 = this.g;
                if (bitmap2 != null) {
                    this.j.a(bitmap2);
                }
                this.g = null;
                Arrays.fill(iArr4, 0);
            }
            if (rchVar2 != null && rchVar2.g == 3 && this.g == null) {
                Arrays.fill(iArr4, 0);
            }
            if (rchVar2 != null && (i12 = rchVar2.g) > 0) {
                if (i12 == 2) {
                    if (!rchVar.f) {
                        rci rciVar = this.f;
                        int i16 = rciVar.l;
                        if (rchVar.k != null && rciVar.j == rchVar.h) {
                            i16 = 0;
                        }
                        int i17 = rchVar2.d;
                        int i18 = this.s;
                        int i19 = i17 / i18;
                        int i20 = rchVar2.b / i18;
                        int i21 = rchVar2.c / i18;
                        int i22 = rchVar2.a / i18;
                        int i23 = this.u;
                        int i24 = (i20 * i23) + i22;
                        int i25 = i19 * i23;
                        int i26 = i24;
                        while (i26 < i24 + i25) {
                            int i27 = i26 + i21;
                            for (int i28 = i26; i28 < i27; i28++) {
                                iArr4[i28] = i16;
                            }
                            i26 += this.u;
                        }
                    }
                } else if (i12 == 3 && (bitmap = this.g) != null) {
                    int i29 = this.u;
                    bitmap.getPixels(iArr4, 0, i29, 0, 0, i29, this.t);
                }
            }
            if (rchVar != null) {
                this.a.position(rchVar.j);
            }
            if (rchVar == null) {
                rci rciVar2 = this.f;
                i = rciVar2.f * rciVar2.g;
            } else {
                i = rchVar.d * rchVar.c;
            }
            byte[] bArr = this.c;
            if (bArr == null || bArr.length < i) {
                this.c = this.j.c(i);
            }
            byte[] bArr2 = this.c;
            if (this.n == null) {
                this.n = new short[4096];
            }
            short[] sArr2 = this.n;
            if (this.o == null) {
                this.o = new byte[4096];
            }
            byte[] bArr3 = this.o;
            if (this.p == null) {
                this.p = new byte[4097];
            }
            byte[] bArr4 = this.p;
            int iD = d();
            int i30 = 1 << iD;
            int i31 = i30 + 1;
            int i32 = i30 + 2;
            int i33 = iD + 1;
            int i34 = (1 << i33) - 1;
            int i35 = 0;
            while (i35 < i30) {
                sArr2[i35] = 0;
                bArr3[i35] = (byte) i35;
                i35++;
                i14 = i14;
            }
            int i36 = i14;
            byte[] bArr5 = this.b;
            int i37 = 0;
            int i38 = 0;
            int i39 = 0;
            int i40 = 0;
            int i41 = 0;
            int i42 = 0;
            int i43 = 0;
            int i44 = 0;
            int i45 = i33;
            int i46 = i32;
            int i47 = i34;
            int i48 = i36;
            while (true) {
                if (i37 >= i) {
                    b = b2;
                    break;
                }
                if (i38 == 0) {
                    int iD2 = d();
                    if (iD2 <= 0) {
                        i38 = b2;
                        i11 = i37;
                        sArr = sArr2;
                    } else {
                        ByteBuffer byteBuffer = this.a;
                        i11 = i37;
                        sArr = sArr2;
                        i38 = iD2;
                        byteBuffer.get(this.b, 0, Math.min(iD2, byteBuffer.remaining()));
                    }
                    if (i38 <= 0) {
                        this.r = 3;
                        b = 0;
                        break;
                    }
                    i41 = 0;
                } else {
                    i11 = i37;
                    sArr = sArr2;
                }
                i40 += (bArr5[i41] & 255) << i39;
                i41++;
                i38--;
                int i49 = i39 + 8;
                int i50 = i46;
                int i51 = i45;
                int i52 = i43;
                int i53 = i11;
                while (true) {
                    int i54 = i49;
                    if (i49 < i51) {
                        i43 = i52;
                        i45 = i51;
                        i37 = i53;
                        i39 = i54;
                        sArr2 = sArr;
                        b2 = 0;
                        i36 = -1;
                        break;
                    }
                    int i55 = i40 & i47;
                    i40 >>= i51;
                    int i56 = i54 - i51;
                    if (i55 == i30) {
                        i51 = i33;
                        i50 = i32;
                        i47 = i34;
                        i48 = i36;
                        i49 = i56;
                    } else {
                        if (i55 == i31) {
                            i43 = i52;
                            i45 = i51;
                            i37 = i53;
                            i39 = i56;
                            sArr2 = sArr;
                            b2 = 0;
                            break;
                        }
                        i53++;
                        int i57 = i42 + 1;
                        int i58 = i31;
                        if (i48 == i36) {
                            bArr2[i42] = bArr3[i55];
                            i52 = i55;
                            i48 = i52;
                            i49 = i56;
                            i42 = i57;
                        } else {
                            if (i55 >= i50) {
                                bArr4[i44] = (byte) i52;
                                i44++;
                                s = i48;
                            } else {
                                s = i55;
                            }
                            while (s >= i30) {
                                bArr4[i44] = bArr3[s];
                                s = sArr[s];
                                i44++;
                            }
                            int i59 = bArr3[s] & 255;
                            byte b3 = (byte) i59;
                            bArr2[i42] = b3;
                            i42 = i57;
                            while (i44 > 0) {
                                i44--;
                                bArr2[i42] = bArr4[i44];
                                i53++;
                                i42++;
                            }
                            if (i50 < 4096) {
                                sArr[i50] = (short) i48;
                                bArr3[i50] = b3;
                                i50++;
                                if ((i50 & i47) == 0 && i50 < 4096) {
                                    i47 += i50;
                                    i51++;
                                }
                            }
                            i52 = i59;
                            i48 = i55;
                            i49 = i56;
                        }
                        i31 = i58;
                        i36 = -1;
                    }
                }
                i46 = i50;
            }
            Arrays.fill(bArr2, i42, i, b);
            if (rchVar.e || this.s != 1) {
                int[] iArr5 = this.d;
                int i60 = rchVar.d;
                int i61 = this.s;
                int i62 = i60 / i61;
                int i63 = rchVar.b / i61;
                int i64 = rchVar.c / i61;
                int i65 = rchVar.a / i61;
                int i66 = this.e;
                int i67 = this.u;
                int i68 = this.t;
                byte[] bArr6 = this.c;
                int[] iArr6 = this.l;
                Boolean bool = this.h;
                int i69 = 8;
                int i70 = 0;
                int i71 = 0;
                int i72 = 1;
                while (i71 < i62) {
                    int i73 = i63;
                    if (rchVar.e) {
                        if (i70 >= i62) {
                            int i74 = i72 + 1;
                            i2 = i70;
                            if (i74 == 2) {
                                i2 = 4;
                            } else if (i74 == 3) {
                                i69 = 4;
                                i72 = i74;
                                i2 = 2;
                            } else if (i74 == 4) {
                                i72 = i74;
                                i69 = 2;
                                i2 = 1;
                            }
                            i72 = i74;
                        } else {
                            i2 = i70;
                        }
                        i70 = i2 + i69;
                    } else {
                        i2 = i71;
                    }
                    int i75 = i2 + i73;
                    if (i75 < i68) {
                        int i76 = i75 * i67;
                        int i77 = i76 + i65;
                        i3 = i70;
                        int i78 = i77 + i64;
                        int i79 = i76 + i67;
                        i4 = i62;
                        int i80 = i71 * i61 * rchVar.c;
                        if (i79 < i78) {
                            i78 = i79;
                        }
                        if (i61 == 1) {
                            int i81 = i77;
                            while (i81 < i78) {
                                int i82 = i81;
                                int i83 = iArr6[bArr6[i80] & 255];
                                if (i83 != 0) {
                                    iArr5[i82] = i83;
                                } else if (i66 == 0 && bool == null) {
                                    bool = true;
                                }
                                i81 = i82 + 1;
                                i80++;
                            }
                        } else {
                            int i84 = i80 + ((i78 - i77) * i61);
                            int i85 = i77;
                            while (i85 < i78) {
                                int i86 = i78;
                                int i87 = rchVar.c;
                                int i88 = i61;
                                int i89 = i80;
                                int i90 = 0;
                                int i91 = 0;
                                int i92 = 0;
                                int i93 = 0;
                                int i94 = 0;
                                while (true) {
                                    if (i89 >= i80 + this.s) {
                                        i5 = i85;
                                        break;
                                    }
                                    byte[] bArr7 = this.c;
                                    i5 = i85;
                                    if (i89 >= bArr7.length || i89 >= i84) {
                                        break;
                                    }
                                    int i95 = this.l[bArr7[i89] & 255];
                                    if (i95 != 0) {
                                        i7 = i89;
                                        i90 += (i95 >> 24) & 255;
                                        i91 += (i95 >> 16) & 255;
                                        i92 += (i95 >> 8) & 255;
                                        i93 += i95 & 255;
                                        i94++;
                                    } else {
                                        i7 = i89;
                                    }
                                    i89 = i7 + 1;
                                    i85 = i5;
                                }
                                int i96 = i80 + i87;
                                int i97 = i96;
                                while (i97 < this.s + i96) {
                                    byte[] bArr8 = this.c;
                                    int i98 = i96;
                                    if (i97 >= bArr8.length || i97 >= i84) {
                                        break;
                                    }
                                    int i99 = this.l[bArr8[i97] & 255];
                                    if (i99 != 0) {
                                        i6 = i84;
                                        i90 += (i99 >> 24) & 255;
                                        i91 += (i99 >> 16) & 255;
                                        i92 += (i99 >> 8) & 255;
                                        i93 += i99 & 255;
                                        i94++;
                                    } else {
                                        i6 = i84;
                                    }
                                    i97++;
                                    i96 = i98;
                                    i84 = i6;
                                }
                                int i100 = i84;
                                int i101 = i94 == 0 ? 0 : ((i90 / i94) << 24) | ((i91 / i94) << 16) | ((i92 / i94) << 8) | (i93 / i94);
                                if (i101 != 0) {
                                    iArr5[i5] = i101;
                                } else if (i66 == 0 && bool == null) {
                                    bool = true;
                                }
                                i80 += i88;
                                i85 = i5 + 1;
                                i78 = i86;
                                i61 = i88;
                                i84 = i100;
                            }
                        }
                    } else {
                        i3 = i70;
                        i4 = i62;
                    }
                    i71++;
                    i63 = i73;
                    i70 = i3;
                    i62 = i4;
                    i61 = i61;
                }
                if (this.h == null) {
                    this.h = Boolean.valueOf(bool == null ? false : bool.booleanValue());
                }
            } else {
                int[] iArr7 = this.d;
                int i102 = rchVar.d;
                int i103 = rchVar.b;
                int i104 = rchVar.c;
                int i105 = rchVar.a;
                int i106 = this.e;
                int i107 = this.u;
                byte[] bArr9 = this.c;
                int[] iArr8 = this.l;
                int i108 = b;
                byte b4 = -1;
                while (i108 < i102) {
                    int i109 = (i108 + i103) * i107;
                    int i110 = i109 + i105;
                    int i111 = i110 + i104;
                    int i112 = i109 + i107;
                    int[] iArr9 = iArr7;
                    int i113 = rchVar.c * i108;
                    int i114 = i110;
                    while (true) {
                        if (i112 < i111) {
                            i9 = i102;
                            i10 = i112;
                        } else {
                            i9 = i102;
                            i10 = i111;
                        }
                        if (i114 < i10) {
                            byte b5 = bArr9[i113];
                            int i115 = i114;
                            int i116 = b5 & 255;
                            if (i116 != b4) {
                                int i117 = iArr8[i116];
                                if (i117 != 0) {
                                    iArr9[i115] = i117;
                                } else {
                                    b4 = b5;
                                }
                            }
                            i114 = i115 + 1;
                            i113++;
                            i102 = i9;
                        }
                    }
                    i108++;
                    iArr7 = iArr9;
                    i102 = i9;
                }
                Boolean bool2 = this.h;
                if (bool2 != null && bool2.booleanValue()) {
                    z = true;
                    this.h = Boolean.valueOf(z);
                } else if (this.h == null && i106 == 0 && b4 != -1) {
                    z = true;
                    this.h = Boolean.valueOf(z);
                } else {
                    z = false;
                    this.h = Boolean.valueOf(z);
                }
            }
            if (this.q && ((i8 = rchVar.g) == 0 || i8 == 1)) {
                if (this.g == null) {
                    this.g = e();
                }
                Bitmap bitmap3 = this.g;
                int i118 = this.u;
                iArr = iArr4;
                bitmap3.setPixels(iArr, 0, i118, 0, 0, i118, this.t);
            } else {
                iArr = iArr4;
            }
            Bitmap bitmapE = e();
            int i119 = this.u;
            bitmapE.setPixels(iArr, 0, i119, 0, 0, i119, this.t);
            return bitmapE;
        }
        String str3 = k;
        if (Log.isLoggable(str3, 3)) {
            Log.d(str3, "Unable to decode frame, status=" + this.r);
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.rcg
    public final void b() {
        this.e = (this.e + 1) % this.f.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final synchronized void c(rci rciVar, ByteBuffer byteBuffer, int i) {
        if (i <= 0) {
            throw new IllegalArgumentException(a.g(i, "Sample size must be >=0, not: "));
        }
        int iHighestOneBit = Integer.highestOneBit(i);
        this.r = 0;
        this.f = rciVar;
        this.e = -1;
        ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        this.a = byteBufferAsReadOnlyBuffer;
        byteBufferAsReadOnlyBuffer.position(0);
        this.a.order(ByteOrder.LITTLE_ENDIAN);
        this.q = false;
        Iterator it = rciVar.e.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            } else if (((rch) it.next()).g == 3) {
                this.q = true;
                break;
            }
        }
        this.s = iHighestOneBit;
        int i2 = rciVar.f;
        this.u = i2 / iHighestOneBit;
        int i3 = rciVar.g;
        this.t = i3 / iHighestOneBit;
        rqq rqqVar = this.j;
        this.c = rqqVar.c(i2 * i3);
        int i4 = this.u * this.t;
        rig rigVar = rqqVar.b;
        this.d = rigVar == null ? new int[i4] : (int[]) rigVar.a(i4, int[].class);
    }
}
