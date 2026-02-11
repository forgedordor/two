package defpackage;

import android.util.Log;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class lrq {
    public final int a;
    public final int b;
    public final long c;
    public final byte[] d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public lrq(int i, int i2, long j, byte[] bArr) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = bArr;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static lrq d(String str) {
        if (str.length() == 1 && str.charAt(0) >= '0' && str.charAt(0) <= '1') {
            return new lrq(1, 1, new byte[]{(byte) (str.charAt(0) - '0')});
        }
        byte[] bytes = str.getBytes(lru.m);
        return new lrq(1, bytes.length, bytes);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static lrq e(String str) {
        byte[] bytes = (str + (char) 0).getBytes(lru.m);
        return new lrq(2, bytes.length, bytes);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static lrq f(long j, ByteOrder byteOrder) {
        return g(new long[]{j}, byteOrder);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static lrq g(long[] jArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[lru.j[4] * jArr.length]);
        byteBufferWrap.order(byteOrder);
        int i = 0;
        while (true) {
            int length = jArr.length;
            if (i >= length) {
                return new lrq(4, length, byteBufferWrap.array());
            }
            byteBufferWrap.putInt((int) jArr[i]);
            i++;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static lrq h(lrs lrsVar, ByteOrder byteOrder) {
        return i(new lrs[]{lrsVar}, byteOrder);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static lrq i(lrs[] lrsVarArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[lru.j[5] * lrsVarArr.length]);
        byteBufferWrap.order(byteOrder);
        int i = 0;
        while (true) {
            int length = lrsVarArr.length;
            if (i >= length) {
                return new lrq(5, length, byteBufferWrap.array());
            }
            lrs lrsVar = lrsVarArr[i];
            byteBufferWrap.putInt((int) lrsVar.a);
            byteBufferWrap.putInt((int) lrsVar.b);
            i++;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static lrq j(int i, ByteOrder byteOrder) {
        return k(new int[]{i}, byteOrder);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static lrq k(int[] iArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[lru.j[3] * iArr.length]);
        byteBufferWrap.order(byteOrder);
        int i = 0;
        while (true) {
            int length = iArr.length;
            if (i >= length) {
                return new lrq(3, length, byteBufferWrap.array());
            }
            byteBufferWrap.putShort((short) iArr[i]);
            i++;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final double a(ByteOrder byteOrder) throws Throwable {
        Object objL = l(byteOrder);
        if (objL == null) {
            throw new NumberFormatException("NULL can't be converted to a double value");
        }
        if (objL instanceof String) {
            return Double.parseDouble((String) objL);
        }
        if (objL instanceof long[]) {
            if (((long[]) objL).length == 1) {
                return r5[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (objL instanceof int[]) {
            if (((int[]) objL).length == 1) {
                return r5[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (objL instanceof double[]) {
            double[] dArr = (double[]) objL;
            if (dArr.length == 1) {
                return dArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (!(objL instanceof lrs[])) {
            throw new NumberFormatException("Couldn't find a double value");
        }
        lrs[] lrsVarArr = (lrs[]) objL;
        if (lrsVarArr.length != 1) {
            throw new NumberFormatException("There are more than one component");
        }
        lrs lrsVar = lrsVarArr[0];
        return lrsVar.a / lrsVar.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int b(ByteOrder byteOrder) throws Throwable {
        Object objL = l(byteOrder);
        if (objL == null) {
            throw new NumberFormatException("NULL can't be converted to a integer value");
        }
        if (objL instanceof String) {
            return Integer.parseInt((String) objL);
        }
        if (objL instanceof long[]) {
            long[] jArr = (long[]) objL;
            if (jArr.length == 1) {
                return (int) jArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (!(objL instanceof int[])) {
            throw new NumberFormatException("Couldn't find a integer value");
        }
        int[] iArr = (int[]) objL;
        if (iArr.length == 1) {
            return iArr[0];
        }
        throw new NumberFormatException("There are more than one component");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int c() {
        return lru.j[this.a] * this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:37:0x00a4 */
    /* JADX DEBUG: Multi-variable search result rejected for r5v16, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x013e: MOVE (r2 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]) (LINE:319), block:B:94:0x013e */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0141 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v10, types: [long[]] */
    /* JADX WARN: Type inference failed for: r5v11, types: [lrs[]] */
    /* JADX WARN: Type inference failed for: r5v12, types: [int[]] */
    /* JADX WARN: Type inference failed for: r5v13, types: [int[]] */
    /* JADX WARN: Type inference failed for: r5v14, types: [lrs[]] */
    /* JADX WARN: Type inference failed for: r5v15, types: [double[]] */
    /* JADX WARN: Type inference failed for: r5v17, types: [double[]] */
    /* JADX WARN: Type inference failed for: r5v9, types: [int[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final Object l(ByteOrder byteOrder) throws Throwable {
        lro lroVar;
        lro lroVar2;
        byte b;
        String str;
        Object obj;
        lro lroVar3 = null;
        try {
            try {
                lroVar = new lro(this.d);
                try {
                    lroVar.c = byteOrder;
                    int i = 0;
                    switch (this.a) {
                        case 1:
                        case 6:
                            byte[] bArr = this.d;
                            if (bArr.length != 1 || (b = bArr[0]) < 0 || b > 1) {
                                String str2 = new String(bArr, lru.m);
                                try {
                                    lroVar.close();
                                    return str2;
                                } catch (IOException e) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e);
                                    return str2;
                                }
                            }
                            str = new String(new char[]{(char) (this.d[0] + 48)});
                            try {
                                lroVar.close();
                                return str;
                            } catch (IOException e2) {
                                Log.e("ExifInterface", "IOException occurred while closing InputStream", e2);
                                return str;
                            }
                        case 2:
                        case 7:
                            int i2 = this.b;
                            byte[] bArr2 = lru.k;
                            int length = bArr2.length;
                            if (i2 >= 8) {
                                int i3 = 0;
                                while (true) {
                                    int length2 = bArr2.length;
                                    if (i3 >= 8) {
                                        i = 8;
                                    } else if (this.d[i3] == bArr2[i3]) {
                                        i3++;
                                    }
                                }
                            }
                            StringBuilder sb = new StringBuilder();
                            while (i < i2) {
                                byte b2 = this.d[i];
                                if (b2 == 0) {
                                    str = sb.toString();
                                    lroVar.close();
                                    return str;
                                }
                                if (b2 >= 32) {
                                    sb.append((char) b2);
                                } else {
                                    sb.append('?');
                                }
                                i++;
                            }
                            str = sb.toString();
                            lroVar.close();
                            return str;
                        case 3:
                            int i4 = this.b;
                            obj = new int[i4];
                            while (i < i4) {
                                obj[i] = lroVar.readUnsignedShort();
                                i++;
                            }
                            try {
                                lroVar.close();
                                return obj;
                            } catch (IOException e3) {
                                Log.e("ExifInterface", "IOException occurred while closing InputStream", e3);
                                return obj;
                            }
                        case 4:
                            int i5 = this.b;
                            obj = new long[i5];
                            while (i < i5) {
                                obj[i] = lroVar.a();
                                i++;
                            }
                            lroVar.close();
                            return obj;
                        case 5:
                            int i6 = this.b;
                            obj = new lrs[i6];
                            while (i < i6) {
                                obj[i] = new lrs(lroVar.a(), lroVar.a());
                                i++;
                            }
                            lroVar.close();
                            return obj;
                        case 8:
                            int i7 = this.b;
                            obj = new int[i7];
                            while (i < i7) {
                                obj[i] = lroVar.readShort();
                                i++;
                            }
                            lroVar.close();
                            return obj;
                        case 9:
                            int i8 = this.b;
                            obj = new int[i8];
                            while (i < i8) {
                                obj[i] = lroVar.readInt();
                                i++;
                            }
                            lroVar.close();
                            return obj;
                        case 10:
                            int i9 = this.b;
                            obj = new lrs[i9];
                            while (i < i9) {
                                obj[i] = new lrs(lroVar.readInt(), lroVar.readInt());
                                i++;
                            }
                            lroVar.close();
                            return obj;
                        case 11:
                            int i10 = this.b;
                            obj = new double[i10];
                            while (i < i10) {
                                obj[i] = lroVar.readFloat();
                                i++;
                            }
                            lroVar.close();
                            return obj;
                        case 12:
                            int i11 = this.b;
                            obj = new double[i11];
                            while (i < i11) {
                                obj[i] = lroVar.readDouble();
                                i++;
                            }
                            lroVar.close();
                            return obj;
                        default:
                            try {
                                lroVar.close();
                            } catch (IOException e4) {
                                Log.e("ExifInterface", "IOException occurred while closing InputStream", e4);
                            }
                            return null;
                    }
                } catch (IOException e5) {
                    e = e5;
                    Log.w("ExifInterface", "IOException occurred during reading a value", e);
                    if (lroVar != null) {
                        try {
                            lroVar.close();
                        } catch (IOException e6) {
                            Log.e("ExifInterface", "IOException occurred while closing InputStream", e6);
                        }
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                lroVar3 = lroVar2;
                if (lroVar3 != null) {
                    try {
                        lroVar3.close();
                    } catch (IOException e7) {
                        Log.e("ExifInterface", "IOException occurred while closing InputStream", e7);
                    }
                }
                throw th;
            }
        } catch (IOException e8) {
            e = e8;
            lroVar = null;
        } catch (Throwable th2) {
            th = th2;
            if (lroVar3 != null) {
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String m(ByteOrder byteOrder) throws Throwable {
        Object objL = l(byteOrder);
        if (objL == null) {
            return null;
        }
        if (objL instanceof String) {
            return (String) objL;
        }
        StringBuilder sb = new StringBuilder();
        int i = 0;
        if (objL instanceof long[]) {
            long[] jArr = (long[]) objL;
            while (true) {
                int length = jArr.length;
                if (i >= length) {
                    break;
                }
                sb.append(jArr[i]);
                i++;
                if (i != length) {
                    sb.append(",");
                }
            }
        } else if (objL instanceof int[]) {
            int[] iArr = (int[]) objL;
            while (true) {
                int length2 = iArr.length;
                if (i >= length2) {
                    break;
                }
                sb.append(iArr[i]);
                i++;
                if (i != length2) {
                    sb.append(",");
                }
            }
        } else if (objL instanceof double[]) {
            double[] dArr = (double[]) objL;
            while (true) {
                int length3 = dArr.length;
                if (i >= length3) {
                    break;
                }
                sb.append(dArr[i]);
                i++;
                if (i != length3) {
                    sb.append(",");
                }
            }
        } else {
            if (!(objL instanceof lrs[])) {
                return null;
            }
            lrs[] lrsVarArr = (lrs[]) objL;
            while (true) {
                int length4 = lrsVarArr.length;
                if (i >= length4) {
                    break;
                }
                sb.append(lrsVarArr[i].a);
                sb.append('/');
                sb.append(lrsVarArr[i].b);
                i++;
                if (i != length4) {
                    sb.append(",");
                }
            }
        }
        return sb.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "(" + lru.i[this.a] + ", data length:" + this.d.length + ")";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public lrq(int i, int i2, byte[] bArr) {
        this(i, i2, -1L, bArr);
    }
}
