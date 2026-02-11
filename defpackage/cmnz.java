package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.provider.Telephony;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import com.google.android.ims.message.rbm.RbmSpecificMessage;
import com.google.android.ims.rcsservice.chatsession.message.ConversationSuggestion;
import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cmnz {
    public static final String[] a = {"_id", "mid", "chset", "ct", ConversationSuggestion.SUGGESTION_PROPERTY_TEXT, "name"};
    public String b;
    public long c;
    public long d;
    public String e;
    public String f;
    public int g;
    public long h;
    public String i;
    private final Context j;
    private final cqmz k;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cmnz(Context context, cqmz cqmzVar) {
        this.j = context;
        this.k = cqmzVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Uri a() {
        return Uri.parse("content://mms/part/" + this.c);
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, SGET, INVOKE, SGET, INVOKE, CHECK_CAST, INVOKE, CHECK_CAST, INVOKE, CHECK_CAST, INVOKE, MOVE_EXCEPTION, THROW, INVOKE, MOVE_EXCEPTION, THROW, IF] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 3, expect 1 */
    /* JADX WARN: Removed duplicated region for block: B:110:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0126 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:142:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Cursor cursor, boolean z) throws Throwable {
        int length;
        ekrw ekrwVarI;
        ekrz ekrzVar;
        String str;
        Throwable th;
        int iLastIndexOf;
        this.c = cursor.getLong(0);
        this.d = cursor.getLong(1);
        this.e = cursor.getString(3);
        this.f = cursor.getString(4);
        this.g = cursor.getInt(2);
        this.i = cursor.getString(5);
        this.h = 0L;
        byte[] bArrB = null;
        String mimeTypeFromExtension = null;
        inputStream = null;
        InputStream inputStream = null;
        inputStreamOpenInputStream = null;
        InputStream inputStreamOpenInputStream = null;
        if (!c()) {
            if (!"text/plain".equals(this.e) && !"application/smil".equals(this.e) && !"text/html".equals(this.e)) {
                ContentResolver contentResolver = this.j.getContentResolver();
                Uri uriA = a();
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    try {
                        inputStreamOpenInputStream = contentResolver.openInputStream(uriA);
                        if (inputStreamOpenInputStream != null) {
                            byte[] bArr = new byte[256];
                            for (int i = inputStreamOpenInputStream.read(bArr); i >= 0; i = inputStreamOpenInputStream.read(bArr)) {
                                byteArrayOutputStream.write(bArr, 0, i);
                            }
                        }
                        if (inputStreamOpenInputStream != null) {
                            try {
                                inputStreamOpenInputStream.close();
                            } catch (IOException e) {
                                e = e;
                                ekrwVarI = cmod.a.i();
                                ekrzVar = eksq.a;
                                ekrwVarI.X(ekrzVar, "Bugle");
                                ((ekrd) ((ekrd) ((ekrd) ekrwVarI).g(e)).h("com/google/android/apps/messaging/shared/sms/DatabaseMessages$MmsPart", "loadText", 695, "DatabaseMessages.java")).t("DatabaseMessages.MmsPart: close file failed: %s", e);
                                bArrB = byteArrayOutputStream.toByteArray();
                                if (bArrB != null) {
                                }
                                Uri uriWithAppendedPath = Telephony.Mms.CONTENT_URI;
                                if (eotp.a("bugle.use_part_uri_when_load_part_data", "bugle")) {
                                }
                                this.b = Uri.withAppendedPath(uriWithAppendedPath, cursor.getString(0)).toString();
                            }
                        }
                    } catch (IOException e2) {
                        ekrw ekrwVarI2 = cmod.a.i();
                        ekrwVarI2.X(eksq.a, "Bugle");
                        ((ekrd) ((ekrd) ((ekrd) ekrwVarI2).g(e2)).h("com/google/android/apps/messaging/shared/sms/DatabaseMessages$MmsPart", "loadText", 688, "DatabaseMessages.java")).t("DatabaseMessages.MmsPart: loading text from file failed: %s", e2);
                        if (inputStreamOpenInputStream != null) {
                            try {
                                inputStreamOpenInputStream.close();
                            } catch (IOException e3) {
                                e = e3;
                                ekrwVarI = cmod.a.i();
                                ekrzVar = eksq.a;
                                ekrwVarI.X(ekrzVar, "Bugle");
                                ((ekrd) ((ekrd) ((ekrd) ekrwVarI).g(e)).h("com/google/android/apps/messaging/shared/sms/DatabaseMessages$MmsPart", "loadText", 695, "DatabaseMessages.java")).t("DatabaseMessages.MmsPart: close file failed: %s", e);
                                bArrB = byteArrayOutputStream.toByteArray();
                                if (bArrB != null) {
                                    this.h = length;
                                    this.f = cmod.a(bArrB, this.g);
                                }
                                Uri uriWithAppendedPath2 = Telephony.Mms.CONTENT_URI;
                                if (eotp.a("bugle.use_part_uri_when_load_part_data", "bugle")) {
                                }
                                this.b = Uri.withAppendedPath(uriWithAppendedPath2, cursor.getString(0)).toString();
                            }
                        }
                    }
                    bArrB = byteArrayOutputStream.toByteArray();
                } finally {
                }
            } else if (!TextUtils.isEmpty(this.f)) {
                bArrB = cmod.b(this.f, this.g);
            }
            if (bArrB != null && (length = bArrB.length) > 0) {
                this.h = length;
                this.f = cmod.a(bArrB, this.g);
            }
        } else if (z) {
            if (le.m(this.e)) {
                ContentResolver contentResolver2 = this.j.getContentResolver();
                Uri uriA2 = a();
                String str2 = "DatabaseMessages.java";
                try {
                    InputStream inputStreamOpenInputStream2 = contentResolver2.openInputStream(uriA2);
                    try {
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        if (inputStreamOpenInputStream2 != null) {
                            BitmapFactory.decodeStream(inputStreamOpenInputStream2, null, options);
                            this.e = options.outMimeType;
                            int i2 = options.outWidth;
                            int i3 = options.outHeight;
                            if (TextUtils.isEmpty(this.e)) {
                                String path = uriA2.getPath();
                                if (path != null) {
                                    MimeTypeMap singleton = MimeTypeMap.getSingleton();
                                    String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(path);
                                    if (TextUtils.isEmpty(fileExtensionFromUrl) && (iLastIndexOf = path.lastIndexOf(46)) >= 0) {
                                        fileExtensionFromUrl = path.substring(iLastIndexOf + 1);
                                    }
                                    mimeTypeFromExtension = singleton.getMimeTypeFromExtension(fileExtensionFromUrl);
                                }
                                this.e = mimeTypeFromExtension;
                            }
                        }
                        if (inputStreamOpenInputStream2 != null) {
                            try {
                                inputStreamOpenInputStream2.close();
                            } catch (IOException e4) {
                                ekrw ekrwVarI3 = cmod.a.i();
                                ekrwVarI3.X(eksq.a, "Bugle");
                                ((ekrd) ((ekrd) ((ekrd) ekrwVarI3).g(e4)).h("com/google/android/apps/messaging/shared/sms/DatabaseMessages$MmsPart", "loadImage", (char) 737, "DatabaseMessages.java")).q("IOException caught while closing stream");
                            }
                        }
                    } catch (FileNotFoundException e5) {
                        e = e5;
                        str = "DatabaseMessages.java";
                        inputStream = inputStreamOpenInputStream2;
                        try {
                            ekrw ekrwVarI4 = cmod.a.i();
                            ekrwVarI4.X(eksq.a, "Bugle");
                            ((ekrd) ((ekrd) ((ekrd) ekrwVarI4).g(e)).h("com/google/android/apps/messaging/shared/sms/DatabaseMessages$MmsPart", "loadImage", 731, str)).q("DatabaseMessages.MmsPart.loadImage: file not found");
                            if (inputStream != null) {
                                try {
                                    inputStream.close();
                                } catch (IOException e6) {
                                    ekrw ekrwVarI5 = cmod.a.i();
                                    ekrwVarI5.X(eksq.a, "Bugle");
                                    ((ekrd) ((ekrd) ((ekrd) ekrwVarI5).g(e6)).h("com/google/android/apps/messaging/shared/sms/DatabaseMessages$MmsPart", "loadImage", (char) 737, str)).q("IOException caught while closing stream");
                                }
                            }
                            this.h = this.k.a(a());
                            Uri uriWithAppendedPath22 = Telephony.Mms.CONTENT_URI;
                            if (eotp.a("bugle.use_part_uri_when_load_part_data", "bugle")) {
                            }
                            this.b = Uri.withAppendedPath(uriWithAppendedPath22, cursor.getString(0)).toString();
                        } catch (Throwable th2) {
                            th = th2;
                            str2 = str;
                            th = th;
                            if (inputStream == null) {
                                throw th;
                            }
                            try {
                                inputStream.close();
                                throw th;
                            } catch (IOException e7) {
                                ekrw ekrwVarI6 = cmod.a.i();
                                ekrwVarI6.X(eksq.a, "Bugle");
                                ((ekrd) ((ekrd) ((ekrd) ekrwVarI6).g(e7)).h("com/google/android/apps/messaging/shared/sms/DatabaseMessages$MmsPart", "loadImage", (char) 737, str2)).q("IOException caught while closing stream");
                                throw th;
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        inputStream = inputStreamOpenInputStream2;
                        str2 = "DatabaseMessages.java";
                        if (inputStream == null) {
                        }
                    }
                } catch (FileNotFoundException e8) {
                    e = e8;
                    str = "DatabaseMessages.java";
                } catch (Throwable th4) {
                    th = th4;
                    th = th;
                    if (inputStream == null) {
                    }
                }
            } else if (le.z(this.e)) {
                Uri uriA3 = a();
                cqwg cqwgVar = new cqwg(this.j);
                try {
                    try {
                        cqwgVar.c(uriA3);
                        if (this.k.l(this.e)) {
                            this.e = cqwgVar.e();
                        }
                        Bitmap bitmapA = cqwgVar.a(-1L);
                        if (bitmapA != null) {
                            bitmapA.getWidth();
                            bitmapA.getHeight();
                        } else {
                            ekrw ekrwVarH = cmod.a.h();
                            ekrwVarH.X(eksq.a, "Bugle");
                            ((ekrd) ((ekrd) ekrwVarH).h("com/google/android/apps/messaging/shared/sms/DatabaseMessages$MmsPart", "loadVideo", 764, "DatabaseMessages.java")).t("loadVideo: Got null bitmap from %s", uriA3);
                        }
                    } catch (IOException e9) {
                        ekrw ekrwVarH2 = cmod.a.h();
                        ekrwVarH2.X(eksq.a, "Bugle");
                        ((ekrd) ((ekrd) ((ekrd) ekrwVarH2).g(e9)).h("com/google/android/apps/messaging/shared/sms/DatabaseMessages$MmsPart", "loadVideo", 767, "DatabaseMessages.java")).t("Error extracting metadata from %s", uriA3);
                    }
                } finally {
                    cqwgVar.b();
                }
            }
            this.h = this.k.a(a());
        }
        Uri uriWithAppendedPath222 = Telephony.Mms.CONTENT_URI;
        if (eotp.a("bugle.use_part_uri_when_load_part_data", "bugle")) {
            uriWithAppendedPath222 = Uri.withAppendedPath(Telephony.Mms.CONTENT_URI, "part");
        }
        this.b = Uri.withAppendedPath(uriWithAppendedPath222, cursor.getString(0)).toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean c() {
        return le.p(this.e);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean d() {
        return RbmSpecificMessage.CONTENT_TYPE.equals(this.e);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean e() {
        return "text/plain".equals(this.e) || "text/html".equals(this.e) || "application/vnd.wap.xhtml+xml".equals(this.e);
    }
}
