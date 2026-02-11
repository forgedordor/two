package defpackage;

import android.graphics.BitmapFactory;
import android.util.Size;
import j$.time.Instant;
import java.io.Closeable;
import java.io.InputStream;
import java.text.ParsePosition;
import java.util.Date;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class domc extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ fdap c;
    final /* synthetic */ domd d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public domc(fdap fdapVar, domd domdVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = fdapVar;
        this.d = domdVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((domc) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v31, resolved type: java.lang.Object */
    /* JADX WARN: Can't wrap try/catch for region: R(18:0|2|(1:(6:5|25|104|26|(1:28)(1:29)|(8:31|32|33|38|(2:40|(1:42)(4:43|96|44|(4:49|(3:51|52|(3:60|(1:62)|63))|(5:106|65|(1:67)|108|69)|70)(2:48|42)))(1:72)|(1:74)(1:75)|76|77)(2:78|79))(1:6))(3:7|(0)|92)|9|98|10|11|102|12|(3:14|(1:16)|(1:18)(2:19|20))|32|33|38|(0)(0)|(0)(0)|76|77|(4:(0)|(1:101)|(0)|(1:95))) */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x007b, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x007c, code lost:
    
        ((defpackage.ekrd) ((defpackage.ekrd) defpackage.domd.a.j()).g(r0).h("com/google/android/libraries/compose/media/metadata/ImageMetadataResolver$resolve$2", "invokeSuspend", 30, "ImageMetadataResolver.kt")).q("Failed to resolve size from EXIF, retrying with BitmapFactory");
        r0 = r16.c;
        r16.a = r7;
        r16.b = 2;
        r0 = r0.invoke(r16);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00a6, code lost:
    
        if (r0 != r2) goto L25;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x019f  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object objInvoke;
        Closeable closeable;
        lru lruVar;
        Size size;
        lru lruVar2;
        int i;
        String strE;
        Long lValueOf;
        long j;
        fcyl fcylVar = fcyl.a;
        int i2 = this.b;
        try {
            if (i2 == 0) {
                fctl.b(obj);
                fdap fdapVar = this.c;
                this.b = 1;
                objInvoke = fdapVar.invoke(this);
                if (objInvoke != fcylVar) {
                }
                return fcylVar;
            }
            if (i2 != 1) {
                Object obj2 = this.a;
                fctl.b(obj);
                lruVar = obj2;
                Object objInvoke2 = obj;
                closeable = (Closeable) objInvoke2;
                try {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    BitmapFactory.decodeStream((InputStream) closeable, null, options);
                    Size size2 = new Size(options.outWidth, options.outHeight);
                    Size size3 = true != dngm.b(size2) ? null : size2;
                    if (size3 == null) {
                        size2.toString();
                        throw new IllegalStateException("Invalid BitmapFactory size ".concat(size2.toString()));
                    }
                    fczl.a(closeable, null);
                    size = size3;
                    lruVar.getClass();
                    lruVar2 = lruVar;
                    switch (lruVar2.c("Orientation", 0)) {
                        case 3:
                        case 4:
                            i = 180;
                            break;
                        case 5:
                        case 6:
                            i = 90;
                            break;
                        case 7:
                        case 8:
                            i = 270;
                            break;
                        default:
                            i = 0;
                            break;
                    }
                    strE = lruVar2.e("DateTime");
                    String strE2 = lruVar2.e("SubSecTime");
                    String strE3 = lruVar2.e("OffsetTime");
                    if (strE != null) {
                        lValueOf = null;
                    } else if (lru.p.matcher(strE).matches()) {
                        ParsePosition parsePosition = new ParsePosition(0);
                        try {
                            Date date = lru.g.parse(strE, parsePosition);
                            if (date == null && (date = lru.h.parse(strE, parsePosition)) == null) {
                                lValueOf = null;
                            } else {
                                long time = date.getTime();
                                if (strE3 != null) {
                                    String strSubstring = strE3.substring(0, 1);
                                    int i3 = Integer.parseInt(strE3.substring(1, 3));
                                    int i4 = Integer.parseInt(strE3.substring(4, 6));
                                    if (("+".equals(strSubstring) || "-".equals(strSubstring)) && ":".equals(strE3.substring(3, 4)) && i3 <= 14) {
                                        time += ((i3 * 60) + i4) * 60000 * (true != "-".equals(strSubstring) ? -1 : 1);
                                    }
                                }
                                if (strE2 != null) {
                                    try {
                                        int iMin = Math.min(strE2.length(), 3);
                                        j = Long.parseLong(strE2.substring(0, iMin));
                                        while (iMin < 3) {
                                            j *= 10;
                                            iMin++;
                                        }
                                    } catch (NumberFormatException unused) {
                                        j = 0;
                                    }
                                    time += j;
                                }
                                lValueOf = Long.valueOf(time);
                            }
                        } catch (IllegalArgumentException unused2) {
                        }
                    } else {
                        lValueOf = null;
                    }
                    return new domf(lValueOf == null ? Instant.ofEpochMilli(lValueOf.longValue()) : null, dngm.a(size, i));
                } finally {
                }
            } else {
                fctl.b(obj);
                objInvoke = obj;
            }
            lruVar = new lru((InputStream) closeable);
            fczl.a(closeable, null);
            size = new Size(lruVar.c("PixelXDimension", 0), lruVar.c("PixelYDimension", 0));
            if (!dngm.b(size)) {
                int iC = lruVar.c("ImageWidth", 0);
                int iC2 = lruVar.c("ImageLength", 0);
                Size size4 = new Size(iC, iC2);
                if (true != dngm.b(size4)) {
                    size4 = null;
                }
                if (size4 == null) {
                    throw new IllegalStateException(a.z(iC2, iC, "Invalid EXIF size (", ", ", ")"));
                }
                size = size4;
            }
            lruVar.getClass();
            lruVar2 = lruVar;
            switch (lruVar2.c("Orientation", 0)) {
            }
            strE = lruVar2.e("DateTime");
            String strE22 = lruVar2.e("SubSecTime");
            String strE32 = lruVar2.e("OffsetTime");
            if (strE != null) {
            }
            return new domf(lValueOf == null ? Instant.ofEpochMilli(lValueOf.longValue()) : null, dngm.a(size, i));
        } finally {
            try {
                throw th;
            } finally {
            }
        }
        closeable = (Closeable) objInvoke;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new domc(this.c, this.d, fcxyVar);
    }
}
