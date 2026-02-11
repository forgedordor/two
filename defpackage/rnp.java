package defpackage;

import android.graphics.Bitmap;
import android.os.SystemClock;
import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class rnp implements rfa {
    public static final rew a = new rew("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionQuality", 90, rew.a);
    public static final rew b = new rew("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionFormat", null, rew.a);
    private final rig c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public rnp() {
        this.c = null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:44:0x0070 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:48:0x003a */
    /* JADX DEBUG: Multi-variable search result rejected for r10v0, resolved type: java.io.File */
    /* JADX DEBUG: Multi-variable search result rejected for r10v1, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r10v4, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r10v5, resolved type: boolean */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0077  */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v9 */
    @Override // defpackage.red
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* bridge */ /* synthetic */ boolean a(Object obj, File file, rex rexVar) throws Throwable {
        FileOutputStream fileOutputStream;
        Bitmap bitmap = (Bitmap) ((rhy) obj).c();
        Bitmap.CompressFormat compressFormat = (Bitmap.CompressFormat) rexVar.b(b);
        if (compressFormat == null) {
            compressFormat = bitmap.hasAlpha() ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG;
        }
        bitmap.getWidth();
        bitmap.getHeight();
        int i = rvd.a;
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        int iIntValue = ((Integer) rexVar.b(a)).intValue();
        OutputStream rfeVar = null;
        try {
            try {
                try {
                    fileOutputStream = new FileOutputStream(file);
                } catch (IOException e) {
                    e = e;
                }
            } catch (Throwable th) {
                th = th;
            }
        } catch (IOException unused) {
        }
        try {
            rig rigVar = this.c;
            rfeVar = rigVar != null ? new rfe(fileOutputStream, rigVar) : fileOutputStream;
            bitmap.compress(compressFormat, iIntValue, rfeVar);
            rfeVar.close();
            file = 1;
            rfeVar.close();
        } catch (IOException e2) {
            e = e2;
            rfeVar = fileOutputStream;
            if (Log.isLoggable("BitmapEncoder", 3)) {
                Log.d("BitmapEncoder", "Failed to encode Bitmap", e);
            }
            file = 0;
            file = 0;
            if (rfeVar != null) {
                rfeVar.close();
            }
            if (Log.isLoggable("BitmapEncoder", 2)) {
            }
            return file;
        } catch (Throwable th2) {
            th = th2;
            rfeVar = fileOutputStream;
            if (rfeVar != null) {
                try {
                    rfeVar.close();
                } catch (IOException unused2) {
                }
            }
            throw th;
        }
        if (Log.isLoggable("BitmapEncoder", 2)) {
            Log.v("BitmapEncoder", "Compressed with type: " + String.valueOf(compressFormat) + " of size " + rvk.a(bitmap) + " in " + rvd.a(jElapsedRealtimeNanos) + ", options format: " + String.valueOf(rexVar.b(b)) + ", hasAlpha: " + bitmap.hasAlpha());
        }
        return file;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.rfa
    public final int b() {
        return 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public rnp(rig rigVar) {
        this.c = rigVar;
    }
}
