package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser;
import java.nio.ByteBuffer;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class rqp implements rez {
    private static final rqo a = new rqo();
    private final Context b;
    private final List c;
    private final rqo d;
    private final rqq e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public rqp(Context context, List list, rii riiVar, rig rigVar) {
        rqo rqoVar = a;
        this.b = context.getApplicationContext();
        this.c = list;
        this.e = new rqq(riiVar, rigVar);
        this.d = rqoVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:165:0x03a0 A[Catch: all -> 0x03b7, TryCatch #1 {all -> 0x03b7, blocks: (B:3:0x0014, B:139:0x0307, B:141:0x030d, B:142:0x0322, B:147:0x034d, B:149:0x0353, B:150:0x036a, B:152:0x0373, B:163:0x039a, B:165:0x03a0, B:166:0x03b6), top: B:172:0x0014 }] */
    @Override // defpackage.rez
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* bridge */ /* synthetic */ rhy a(Object obj, int i, int i2, rex rexVar) {
        int i3;
        int i4;
        String str;
        rci rciVar;
        int i5;
        String str2;
        rqu rquVar;
        int i6;
        String str3 = "Decoded GIF from stream in ";
        rqo rqoVar = this.d;
        ByteBuffer byteBuffer = (ByteBuffer) obj;
        rcj rcjVarA = rqoVar.a(byteBuffer);
        try {
            int i7 = rvd.a;
            long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
            try {
                if (rcjVarA.b == null) {
                    throw new IllegalStateException("You must call setData() before parseHeader()");
                }
                if (rcjVarA.e()) {
                    rciVar = rcjVarA.c;
                    str = "Decoded GIF from stream in ";
                    i4 = 0;
                } else {
                    StringBuilder sb = new StringBuilder();
                    i4 = 0;
                    int i8 = 2;
                    for (int i9 = 0; i9 < 6; i9++) {
                        try {
                            sb.append((char) rcjVarA.a());
                        } catch (Throwable th) {
                            th = th;
                            i3 = 2;
                            if (Log.isLoggable("BufferGifDecoder", i3)) {
                                Log.v("BufferGifDecoder", str3 + rvd.a(jElapsedRealtimeNanos));
                            }
                            throw th;
                        }
                    }
                    if (sb.toString().startsWith("GIF")) {
                        rcjVarA.c.f = rcjVarA.b();
                        rcjVarA.c.g = rcjVarA.b();
                        int iA = rcjVarA.a();
                        rci rciVar2 = rcjVarA.c;
                        rciVar2.h = (iA & 128) != 0;
                        str = "Decoded GIF from stream in ";
                        try {
                            rciVar2.i = (int) Math.pow(2.0d, (iA & 7) + 1);
                            rcjVarA.c.j = rcjVarA.a();
                            rcjVarA.c.k = rcjVarA.a();
                            if (rcjVarA.c.h) {
                                try {
                                    if (!rcjVarA.e()) {
                                        rci rciVar3 = rcjVarA.c;
                                        rciVar3.a = rcjVarA.f(rciVar3.i);
                                        rci rciVar4 = rcjVarA.c;
                                        rciVar4.l = rciVar4.a[rciVar4.j];
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    i3 = i8;
                                    str3 = str;
                                    if (Log.isLoggable("BufferGifDecoder", i3)) {
                                    }
                                    throw th;
                                }
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            str3 = str;
                            i3 = 2;
                            if (Log.isLoggable("BufferGifDecoder", i3)) {
                            }
                            throw th;
                        }
                    } else {
                        rcjVarA.c.b = 1;
                        str = "Decoded GIF from stream in ";
                    }
                    if (!rcjVarA.e()) {
                        while (!rcjVarA.e()) {
                            int i10 = rcjVarA.c.c;
                            int iA2 = rcjVarA.a();
                            if (iA2 == 33) {
                                int iA3 = rcjVarA.a();
                                if (iA3 == 1) {
                                    rcjVarA.d();
                                } else if (iA3 == 249) {
                                    rcjVarA.c.d = new rch();
                                    rcjVarA.a();
                                    int iA4 = rcjVarA.a();
                                    rch rchVar = rcjVarA.c.d;
                                    int i11 = (iA4 & 28) >> 2;
                                    rchVar.g = i11;
                                    if (i11 == 0) {
                                        i5 = 1;
                                        rchVar.g = 1;
                                    } else {
                                        i5 = 1;
                                    }
                                    rchVar.f = i5 == (iA4 & 1);
                                    int iB = rcjVarA.b();
                                    if (iB < i8) {
                                        iB = 10;
                                    }
                                    rch rchVar2 = rcjVarA.c.d;
                                    rchVar2.i = iB * 10;
                                    rchVar2.h = rcjVarA.a();
                                    rcjVarA.a();
                                } else if (iA3 == 254) {
                                    rcjVarA.d();
                                } else if (iA3 != 255) {
                                    rcjVarA.d();
                                } else {
                                    rcjVarA.c();
                                    StringBuilder sb2 = new StringBuilder();
                                    for (int i12 = 0; i12 < 11; i12++) {
                                        sb2.append((char) rcjVarA.a[i12]);
                                    }
                                    if (sb2.toString().equals("NETSCAPE2.0")) {
                                        do {
                                            rcjVarA.c();
                                            byte[] bArr = rcjVarA.a;
                                            if (bArr[0] == 1) {
                                                rcjVarA.c.m = ((bArr[i8] & 255) << 8) | (bArr[1] & 255);
                                            }
                                            if (rcjVarA.d > 0) {
                                            }
                                        } while (!rcjVarA.e());
                                    } else {
                                        rcjVarA.d();
                                    }
                                }
                                i8 = 2;
                            } else if (iA2 == 44) {
                                rci rciVar5 = rcjVarA.c;
                                if (rciVar5.d == null) {
                                    rciVar5.d = new rch();
                                }
                                rciVar5.d.a = rcjVarA.b();
                                rcjVarA.c.d.b = rcjVarA.b();
                                rcjVarA.c.d.c = rcjVarA.b();
                                rcjVarA.c.d.d = rcjVarA.b();
                                int iA5 = rcjVarA.a();
                                int i13 = iA5 & 128;
                                int iPow = (int) Math.pow(2.0d, (iA5 & 7) + 1);
                                rch rchVar3 = rcjVarA.c.d;
                                rchVar3.e = (iA5 & 64) != 0;
                                if (i13 != 0) {
                                    rchVar3.k = rcjVarA.f(iPow);
                                } else {
                                    rchVar3.k = null;
                                }
                                rcjVarA.c.d.j = rcjVarA.b.position();
                                rcjVarA.a();
                                rcjVarA.d();
                                if (!rcjVarA.e()) {
                                    rci rciVar6 = rcjVarA.c;
                                    rciVar6.c++;
                                    rciVar6.e.add(rciVar6.d);
                                }
                            } else {
                                if (iA2 == 59) {
                                    break;
                                }
                                rcjVarA.c.b = 1;
                            }
                        }
                        rci rciVar7 = rcjVarA.c;
                        if (rciVar7.c < 0) {
                            rciVar7.b = 1;
                        }
                    }
                    rciVar = rcjVarA.c;
                }
                if (rciVar.c <= 0 || rciVar.b != 0) {
                    String str4 = str;
                    if (Log.isLoggable("BufferGifDecoder", 2)) {
                        str2 = str4 + rvd.a(jElapsedRealtimeNanos);
                        Log.v("BufferGifDecoder", str2);
                    }
                    rquVar = null;
                } else {
                    Bitmap.Config config = rexVar.b(rrb.a) == rec.PREFER_RGB_565 ? Bitmap.Config.RGB_565 : Bitmap.Config.ARGB_8888;
                    int iMin = Math.min(rciVar.g / i2, rciVar.f / i);
                    int iMax = Math.max(1, iMin == 0 ? i4 : Integer.highestOneBit(iMin));
                    if (!Log.isLoggable("BufferGifDecoder", 2) || iMax <= 1) {
                        i6 = i;
                    } else {
                        int i14 = rciVar.f;
                        int i15 = rciVar.g;
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append("Downsampling GIF, sampleSize: ");
                        sb3.append(iMax);
                        sb3.append(", target dimens: [");
                        i6 = i;
                        sb3.append(i6);
                        sb3.append("x");
                        sb3.append(i2);
                        sb3.append("], actual dimens: [");
                        sb3.append(i14);
                        sb3.append("x");
                        sb3.append(i15);
                        sb3.append("]");
                        Log.v("BufferGifDecoder", sb3.toString());
                    }
                    rck rckVar = new rck(this.e, rciVar, byteBuffer, iMax);
                    if (config != Bitmap.Config.ARGB_8888 && config != Bitmap.Config.RGB_565) {
                        throw new IllegalArgumentException("Unsupported format: " + String.valueOf(config) + ", must be one of " + String.valueOf(Bitmap.Config.ARGB_8888) + " or " + String.valueOf(Bitmap.Config.RGB_565));
                    }
                    rckVar.i = config;
                    rckVar.b();
                    Bitmap bitmapA = rckVar.a();
                    if (bitmapA == null) {
                        if (Log.isLoggable("BufferGifDecoder", 2)) {
                            str2 = str + rvd.a(jElapsedRealtimeNanos);
                            Log.v("BufferGifDecoder", str2);
                        }
                        rquVar = null;
                    } else {
                        String str5 = str;
                        rquVar = new rqu(new rqs(new rqr(new rqz(raw.b(this.b), rckVar, i6, i2, rnm.b, bitmapA))));
                        if (Log.isLoggable("BufferGifDecoder", 2)) {
                            Log.v("BufferGifDecoder", str5 + rvd.a(jElapsedRealtimeNanos));
                        }
                    }
                }
                rqoVar.b(rcjVarA);
                return rquVar;
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            this.d.b(rcjVarA);
            throw th5;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.rez
    public final /* bridge */ /* synthetic */ boolean b(Object obj, rex rexVar) {
        return !((Boolean) rexVar.b(rrb.b)).booleanValue() && rer.c(this.c, (ByteBuffer) obj) == ImageHeaderParser.ImageType.GIF;
    }
}
