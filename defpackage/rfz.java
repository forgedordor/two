package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class rfz implements rfg {
    private final Uri a;
    private final rgb b;
    private InputStream c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public rfz(Uri uri, rgb rgbVar) {
        this.a = uri;
        this.b = rgbVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static rfz c(Context context, Uri uri, rga rgaVar) {
        return new rfz(uri, new rgb(raw.b(context).c.a().b(), rgaVar, raw.b(context).d, context.getContentResolver()));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.rfg
    public final Class a() {
        return InputStream.class;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.rfg
    public final void e() throws IOException {
        InputStream inputStream = this.c;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.rfg
    public final reb eX() {
        return reb.LOCAL;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:16:0x0028 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 4, insn: 0x00c8: MOVE (r3 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]) (LINE:201), block:B:65:0x00c8 */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0023 A[Catch: FileNotFoundException -> 0x00cf, PHI: r4
      0x0023: PHI (r4v10 android.database.Cursor) = (r4v3 android.database.Cursor), (r4v12 android.database.Cursor) binds: [B:23:0x003d, B:13:0x0021] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #3 {FileNotFoundException -> 0x00cf, blocks: (B:3:0x0003, B:10:0x001b, B:25:0x0040, B:40:0x0080, B:61:0x00bb, B:62:0x00c1, B:58:0x00b7, B:28:0x0048, B:30:0x0053, B:32:0x005d, B:33:0x0061, B:36:0x0069, B:37:0x007c, B:14:0x0023, B:67:0x00cb, B:68:0x00ce, B:41:0x0084, B:50:0x009d, B:52:0x00a3), top: B:84:0x0003, inners: #5, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0048 A[Catch: FileNotFoundException -> 0x00cf, TryCatch #3 {FileNotFoundException -> 0x00cf, blocks: (B:3:0x0003, B:10:0x001b, B:25:0x0040, B:40:0x0080, B:61:0x00bb, B:62:0x00c1, B:58:0x00b7, B:28:0x0048, B:30:0x0053, B:32:0x005d, B:33:0x0061, B:36:0x0069, B:37:0x007c, B:14:0x0023, B:67:0x00cb, B:68:0x00ce, B:41:0x0084, B:50:0x009d, B:52:0x00a3), top: B:84:0x0003, inners: #5, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0080 A[Catch: FileNotFoundException -> 0x00cf, TRY_LEAVE, TryCatch #3 {FileNotFoundException -> 0x00cf, blocks: (B:3:0x0003, B:10:0x001b, B:25:0x0040, B:40:0x0080, B:61:0x00bb, B:62:0x00c1, B:58:0x00b7, B:28:0x0048, B:30:0x0053, B:32:0x005d, B:33:0x0061, B:36:0x0069, B:37:0x007c, B:14:0x0023, B:67:0x00cb, B:68:0x00ce, B:41:0x0084, B:50:0x009d, B:52:0x00a3), top: B:84:0x0003, inners: #5, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00bb A[Catch: FileNotFoundException -> 0x00cf, TryCatch #3 {FileNotFoundException -> 0x00cf, blocks: (B:3:0x0003, B:10:0x001b, B:25:0x0040, B:40:0x0080, B:61:0x00bb, B:62:0x00c1, B:58:0x00b7, B:28:0x0048, B:30:0x0053, B:32:0x005d, B:33:0x0061, B:36:0x0069, B:37:0x007c, B:14:0x0023, B:67:0x00cb, B:68:0x00ce, B:41:0x0084, B:50:0x009d, B:52:0x00a3), top: B:84:0x0003, inners: #5, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00cb A[Catch: FileNotFoundException -> 0x00cf, TryCatch #3 {FileNotFoundException -> 0x00cf, blocks: (B:3:0x0003, B:10:0x001b, B:25:0x0040, B:40:0x0080, B:61:0x00bb, B:62:0x00c1, B:58:0x00b7, B:28:0x0048, B:30:0x0053, B:32:0x005d, B:33:0x0061, B:36:0x0069, B:37:0x007c, B:14:0x0023, B:67:0x00cb, B:68:0x00ce, B:41:0x0084, B:50:0x009d, B:52:0x00a3), top: B:84:0x0003, inners: #5, #9 }] */
    /* JADX WARN: Type inference failed for: r11v0, types: [rff] */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r3v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.lang.NullPointerException, java.lang.Throwable] */
    @Override // defpackage.rfg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(rbh rbhVar, rff rffVar) throws Throwable {
        SecurityException e;
        Cursor cursorA;
        ?? r4;
        String string;
        InputStream inputStreamOpenInputStream;
        int iA;
        try {
            rgb rgbVar = this.b;
            Uri uri = this.a;
            ?? r3 = 0;
            InputStream inputStreamOpenInputStream2 = null;
            try {
                try {
                    cursorA = rgbVar.a.a(uri);
                } catch (Throwable th) {
                    th = th;
                    r3 = r4;
                    if (r3 != 0) {
                        r3.close();
                    }
                    throw th;
                }
            } catch (SecurityException e2) {
                e = e2;
                cursorA = null;
            } catch (Throwable th2) {
                th = th2;
                if (r3 != 0) {
                }
                throw th;
            }
            if (cursorA != null) {
                try {
                } catch (SecurityException e3) {
                    e = e3;
                    if (Log.isLoggable("ThumbStreamOpener", 3)) {
                        Log.d("ThumbStreamOpener", a.E(uri, "Failed to query for thumbnail for Uri: "), e);
                    }
                    if (cursorA != null) {
                    }
                    string = null;
                    if (TextUtils.isEmpty(string)) {
                    }
                    if (inputStreamOpenInputStream != null) {
                    }
                    if (iA != -1) {
                    }
                    this.c = inputStreamOpenInputStream;
                    rffVar.c(inputStreamOpenInputStream);
                }
                if (cursorA.moveToFirst()) {
                    string = cursorA.getString(0);
                    cursorA.close();
                    if (TextUtils.isEmpty(string)) {
                        inputStreamOpenInputStream = null;
                    } else {
                        File file = new File(string);
                        if (file.exists() && file.length() > 0) {
                            Uri uriFromFile = Uri.fromFile(file);
                            try {
                                inputStreamOpenInputStream = rgbVar.c.openInputStream(uriFromFile);
                            } catch (NullPointerException e4) {
                                throw ((FileNotFoundException) new FileNotFoundException(a.H(uriFromFile, uri, "NPE opening uri: ", " -> ")).initCause(e4));
                            }
                        }
                    }
                    if (inputStreamOpenInputStream != null) {
                        rgb rgbVar2 = this.b;
                        Uri uri2 = this.a;
                        try {
                            try {
                                inputStreamOpenInputStream2 = rgbVar2.c.openInputStream(uri2);
                                iA = rer.a(rgbVar2.d, inputStreamOpenInputStream2, rgbVar2.b);
                                if (inputStreamOpenInputStream2 != null) {
                                    try {
                                        inputStreamOpenInputStream2.close();
                                    } catch (IOException unused) {
                                    }
                                }
                            } catch (Throwable th3) {
                                if (0 != 0) {
                                    try {
                                        r3.close();
                                    } catch (IOException unused2) {
                                    }
                                }
                                throw th3;
                            }
                        } catch (IOException | NullPointerException e5) {
                            if (Log.isLoggable("ThumbStreamOpener", 3)) {
                                Log.d("ThumbStreamOpener", a.E(uri2, "Failed to open uri: "), e5);
                            }
                            if (inputStreamOpenInputStream2 != null) {
                                try {
                                    inputStreamOpenInputStream2.close();
                                } catch (IOException unused3) {
                                }
                            }
                        }
                    } else {
                        iA = -1;
                    }
                    if (iA != -1) {
                        inputStreamOpenInputStream = new rfm(inputStreamOpenInputStream, iA);
                    }
                    this.c = inputStreamOpenInputStream;
                    rffVar.c(inputStreamOpenInputStream);
                }
            }
            if (cursorA != null) {
                cursorA.close();
            }
            string = null;
            if (TextUtils.isEmpty(string)) {
            }
            if (inputStreamOpenInputStream != null) {
            }
            if (iA != -1) {
            }
            this.c = inputStreamOpenInputStream;
            rffVar.c(inputStreamOpenInputStream);
        } catch (FileNotFoundException e6) {
            if (Log.isLoggable("MediaStoreThumbFetcher", 3)) {
                Log.d("MediaStoreThumbFetcher", "Failed to find thumbnail file", e6);
            }
            rffVar.f(e6);
        }
    }

    @Override // defpackage.rfg
    public final void d() {
    }
}
