package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class ffbj extends ffbh {
    final /* synthetic */ ffbn c;
    private final feyq d;
    private long e;
    private boolean f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ffbj(ffbn ffbnVar, feyq feyqVar) {
        super(ffbnVar);
        this.c = ffbnVar;
        this.d = feyqVar;
        this.e = -1L;
        this.f = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:112:?, code lost:
    
        return r26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0150, code lost:
    
        r6.b -= r9;
        r24.e = r7;
        r2 = defpackage.fdgn.x(r19.p()).toString();
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0168, code lost:
    
        if (r24.e < r16) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x016e, code lost:
    
        if (r2.length() <= 0) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0176, code lost:
    
        if (defpackage.fdgn.t(r2, ";") == false) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x017c, code lost:
    
        if (r24.e != r16) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x017e, code lost:
    
        r24.f = false;
        r0.g = r0.f.b();
        r2 = r0.a;
        r2.getClass();
        r3 = r24.d;
        r0 = r0.g;
        r0.getClass();
        defpackage.ffay.a(r2.j, r3, r0);
        c();
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x01a0, code lost:
    
        if (r24.f == false) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01ed, code lost:
    
        throw new java.net.ProtocolException("expected chunk size and optional extensions but was \"" + r24.e + r2 + "\"");
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0056 A[Catch: NumberFormatException -> 0x01f4, TRY_ENTER, TryCatch #0 {NumberFormatException -> 0x01f4, blocks: (B:16:0x002d, B:17:0x003a, B:20:0x0056, B:34:0x008d, B:37:0x009e, B:39:0x00a9, B:42:0x00b1, B:52:0x00cd, B:54:0x00d5, B:55:0x00e8, B:56:0x0102, B:46:0x00bc, B:51:0x00c9, B:64:0x012f, B:67:0x013d, B:71:0x0150, B:73:0x016a, B:75:0x0170, B:89:0x01cd, B:90:0x01ed, B:65:0x0139, B:60:0x0109, B:61:0x012a, B:91:0x01ee, B:92:0x01f3, B:31:0x0078, B:32:0x008a), top: B:98:0x002d }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0078 A[Catch: NumberFormatException -> 0x01f4, TryCatch #0 {NumberFormatException -> 0x01f4, blocks: (B:16:0x002d, B:17:0x003a, B:20:0x0056, B:34:0x008d, B:37:0x009e, B:39:0x00a9, B:42:0x00b1, B:52:0x00cd, B:54:0x00d5, B:55:0x00e8, B:56:0x0102, B:46:0x00bc, B:51:0x00c9, B:64:0x012f, B:67:0x013d, B:71:0x0150, B:73:0x016a, B:75:0x0170, B:89:0x01cd, B:90:0x01ed, B:65:0x0139, B:60:0x0109, B:61:0x012a, B:91:0x01ee, B:92:0x01f3, B:31:0x0078, B:32:0x008a), top: B:98:0x002d }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x012f A[Catch: NumberFormatException -> 0x01f4, TryCatch #0 {NumberFormatException -> 0x01f4, blocks: (B:16:0x002d, B:17:0x003a, B:20:0x0056, B:34:0x008d, B:37:0x009e, B:39:0x00a9, B:42:0x00b1, B:52:0x00cd, B:54:0x00d5, B:55:0x00e8, B:56:0x0102, B:46:0x00bc, B:51:0x00c9, B:64:0x012f, B:67:0x013d, B:71:0x0150, B:73:0x016a, B:75:0x0170, B:89:0x01cd, B:90:0x01ed, B:65:0x0139, B:60:0x0109, B:61:0x012a, B:91:0x01ee, B:92:0x01f3, B:31:0x0078, B:32:0x008a), top: B:98:0x002d }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0139 A[Catch: NumberFormatException -> 0x01f4, TryCatch #0 {NumberFormatException -> 0x01f4, blocks: (B:16:0x002d, B:17:0x003a, B:20:0x0056, B:34:0x008d, B:37:0x009e, B:39:0x00a9, B:42:0x00b1, B:52:0x00cd, B:54:0x00d5, B:55:0x00e8, B:56:0x0102, B:46:0x00bc, B:51:0x00c9, B:64:0x012f, B:67:0x013d, B:71:0x0150, B:73:0x016a, B:75:0x0170, B:89:0x01cd, B:90:0x01ed, B:65:0x0139, B:60:0x0109, B:61:0x012a, B:91:0x01ee, B:92:0x01f3, B:31:0x0078, B:32:0x008a), top: B:98:0x002d }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x008b A[SYNTHETIC] */
    @Override // defpackage.ffbh, defpackage.ffgb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long b(ffez ffezVar, long j) throws IOException {
        fffb fffbVar;
        int i;
        int i2;
        long j2;
        byte b;
        byte b2;
        long j3;
        fffb fffbVar2;
        int i3;
        byte bC;
        if (this.a) {
            throw new IllegalStateException("closed");
        }
        long j4 = -1;
        if (!this.f) {
            return -1L;
        }
        long j5 = this.e;
        long j6 = 0;
        if (j5 == 0) {
            if (j5 != -1) {
                this.c.c.p();
            }
            try {
                ffbn ffbnVar = this.c;
                fffbVar = ffbnVar.c;
                ((fffv) fffbVar).C(1L);
                i = 0;
                while (true) {
                    i2 = i + 1;
                    j2 = j4;
                    b = 97;
                    b2 = 48;
                    if (!((fffv) fffbVar).F(i2)) {
                        j3 = j6;
                        bC = ((fffv) fffbVar).b.c(i);
                        if ((bC < 48 || bC > 57) && ((bC < 97 || bC > 102) && (bC < 65 || bC > 70))) {
                            break;
                        }
                        j4 = j2;
                        i = i2;
                        j6 = j3;
                    } else {
                        j3 = j6;
                        break;
                    }
                }
                if (i != 0) {
                    String string = Integer.toString(bC, 16);
                    string.getClass();
                    throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x".concat(string));
                }
                ffez ffezVar2 = ((fffv) fffbVar).b;
                if (ffezVar2.b == j3) {
                    throw new EOFException();
                }
                long j7 = j3;
                int i4 = 0;
                boolean z = false;
                while (true) {
                    fffw fffwVar = ffezVar2.a;
                    fffwVar.getClass();
                    int i5 = fffwVar.b;
                    int i6 = fffwVar.c;
                    while (i5 < i6) {
                        byte b3 = fffwVar.a[i5];
                        if (b3 >= b2 && b3 <= 57) {
                            i3 = b3 - 48;
                        } else if (b3 >= b && b3 <= 102) {
                            i3 = b3 - 87;
                        } else if (b3 < 65 || b3 > 70) {
                            fffbVar2 = fffbVar;
                            z = true;
                            if (i4 == 0) {
                                char[] cArr = ffgg.a;
                                throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x".concat(new String(new char[]{cArr[(b3 >> 4) & 15], cArr[b3 & 15]})));
                            }
                            if (i5 != i6) {
                                ffezVar2.a = fffwVar.a();
                                fffx.b(fffwVar);
                            } else {
                                fffwVar.b = i5;
                            }
                            if (!z || ffezVar2.a == null) {
                                break;
                            }
                            fffbVar = fffbVar2;
                            b = 97;
                            b2 = 48;
                        } else {
                            i3 = b3 - 55;
                        }
                        if ((j7 & (-1152921504606846976L)) != j3) {
                            ffez ffezVar3 = new ffez();
                            ffezVar3.Y(j7);
                            ffezVar3.P(b3);
                            throw new NumberFormatException("Number too large: ".concat(ffezVar3.n()));
                        }
                        j7 = (j7 << 4) | i3;
                        i4++;
                        i5++;
                        fffbVar = fffbVar;
                        b = 97;
                        b2 = 48;
                    }
                    fffbVar2 = fffbVar;
                    if (i5 != i6) {
                    }
                    if (!z) {
                        break;
                        break;
                    }
                    fffbVar = fffbVar2;
                    b = 97;
                    b2 = 48;
                }
            } catch (NumberFormatException e) {
                throw new ProtocolException(e.getMessage());
            }
        } else if (j5 == -1) {
            j5 = -1;
            if (j5 != -1) {
            }
            ffbn ffbnVar2 = this.c;
            fffbVar = ffbnVar2.c;
            ((fffv) fffbVar).C(1L);
            i = 0;
            while (true) {
                i2 = i + 1;
                j2 = j4;
                b = 97;
                b2 = 48;
                if (!((fffv) fffbVar).F(i2)) {
                }
                j4 = j2;
                i = i2;
                j6 = j3;
            }
            if (i != 0) {
            }
        } else {
            j2 = -1;
        }
        long jB = super.b(ffezVar, Math.min(8192L, this.e));
        if (jB != j2) {
            this.e -= jB;
            return jB;
        }
        this.c.b.e();
        ProtocolException protocolException = new ProtocolException("unexpected end of stream");
        c();
        throw protocolException;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ffgb, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.a) {
            return;
        }
        if (this.f && !fezr.E(this, TimeUnit.MILLISECONDS)) {
            this.c.b.e();
            c();
        }
        d();
    }
}
