package defpackage;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.ims.rcsservice.businessinfo.BusinessInfoDatabase;
import j$.util.Optional;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Locale;
import javax.net.ssl.HttpsURLConnection;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dewd extends dewf {
    public final int a;
    private final BusinessInfoDatabase e;
    private final dgfu f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dewd(String str, Context context, int i, BusinessInfoDatabase businessInfoDatabase, dgfu dgfuVar) {
        super(str, context, !TextUtils.isEmpty(businessInfoDatabase.getLocalMediaPath(str, i)) ? dewi.INFO_LOCALLY_AVAILABLE : dewi.AVAILABILITY_UNKNOWN);
        this.e = businessInfoDatabase;
        this.a = i;
        this.f = dgfuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final void g(File file) {
        dhja.k("Deleting business media temp file %s", dhja.a(file));
        if (file.delete()) {
            return;
        }
        dhja.g("Unable to delete temporary business media file %s", dhja.a(file));
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[INVOKE, MOVE_EXCEPTION, INVOKE, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:15:0x008c A[Catch: all -> 0x00cc, PHI: r0
      0x008c: PHI (r0v12 dewi) = (r0v10 dewi), (r0v15 dewi) binds: [B:20:0x00b3, B:14:0x008a] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #4 {all -> 0x00cc, blocks: (B:5:0x0016, B:15:0x008c, B:34:0x00cb, B:33:0x00c8, B:6:0x001a, B:13:0x0087, B:19:0x00b0, B:27:0x00bf, B:26:0x00bc, B:7:0x0027, B:9:0x002d, B:10:0x0031, B:12:0x006c, B:18:0x0095, B:23:0x00b7, B:30:0x00c3), top: B:46:0x0016, inners: #0, #2 }] */
    @Override // defpackage.dewf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected final dewi a(HttpsURLConnection httpsURLConnection) throws IOException {
        dewi dewiVar;
        dgfu dgfuVar = this.f;
        Optional optionalD = dfhq.d(dgfuVar);
        if (optionalD.isEmpty()) {
            throw new IOException(String.format("Unable to obtain temporary business media file for %s", dhja.a(this.b)));
        }
        Object obj = optionalD.get();
        byte[] bArr = new byte[20480];
        try {
            InputStream inputStream = httpsURLConnection.getInputStream();
            try {
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream((File) obj, true));
                while (true) {
                    try {
                        int i = inputStream.read(bArr);
                        if (i < 0) {
                            break;
                        }
                        bufferedOutputStream.write(bArr, 0, i);
                    } finally {
                    }
                }
                Context context = this.c;
                Locale localeF = lad.a(context.getResources().getConfiguration()).f(0);
                String str = this.b;
                int i2 = this.a;
                Integer numValueOf = Integer.valueOf(i2);
                Uri uriB = dfhq.b(context, String.format(localeF, "%s_%d", str, numValueOf), (File) obj, dgfuVar);
                if (this.e.updateLocalUri(str, uriB.toString(), i2)) {
                    dhja.k("Business info updated for botId %s saved in %s for media type %d", dhja.a(str), dhja.a(uriB.toString()), numValueOf);
                    dewiVar = dewi.INFO_LOCALLY_AVAILABLE;
                    bufferedOutputStream.close();
                    if (inputStream != null) {
                        inputStream.close();
                    }
                } else {
                    dhja.g("Business info update failed for botId %s saved in %s for media type %d", dhja.a(str), dhja.a(uriB.toString()), numValueOf);
                    dewiVar = dewi.CLIENT_ERROR;
                    bufferedOutputStream.close();
                    if (inputStream != null) {
                    }
                }
                return dewiVar;
            } finally {
            }
        } finally {
            g((File) obj);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dewf
    public final String b() {
        return String.format(lad.a(this.c.getResources().getConfiguration()).f(0), "%s_%d", this.b, Integer.valueOf(this.a));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dewf
    public final String c() {
        return this.e.getRemoteMediaPath(this.b, this.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dewf
    protected final boolean e() {
        return false;
    }

    @Override // defpackage.dewf
    protected final void d(HttpsURLConnection httpsURLConnection) {
    }
}
