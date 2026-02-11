package defpackage;

import android.content.Context;
import android.drm.DrmConvertedStatus;
import android.drm.DrmManagerClient;
import android.util.Log;
import java.util.Arrays;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cean {
    public final DrmManagerClient a;
    public final int b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private cean(DrmManagerClient drmManagerClient, int i) {
        this.a = drmManagerClient;
        this.b = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:25:0x002c */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:26:0x0033 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:27:0x000c */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:29:0x003a */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003c A[ADDED_TO_REGION] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [android.drm.DrmManagerClient] */
    /* JADX WARN: Type inference failed for: r3v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9, types: [android.drm.DrmManagerClient] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static cean a(Context context, String str) {
        ?? IsEmpty;
        int iOpenConvertSession = -1;
        if (context == null || (IsEmpty = str.isEmpty()) != 0) {
            IsEmpty = 0;
        } else {
            try {
                try {
                    IsEmpty = new DrmManagerClient(context);
                } catch (IllegalArgumentException unused) {
                    IsEmpty = 0;
                    Log.w("DrmConvertSession", "DrmManagerClient instance could not be created, context is Illegal.");
                    if (IsEmpty != 0) {
                    }
                    return null;
                } catch (IllegalStateException unused2) {
                    IsEmpty = 0;
                    Log.w("DrmConvertSession", "DrmManagerClient didn't initialize properly.");
                    if (IsEmpty != 0) {
                    }
                    return null;
                }
            } catch (IllegalArgumentException unused3) {
                Log.w("DrmConvertSession", "DrmManagerClient instance could not be created, context is Illegal.");
                if (IsEmpty != 0) {
                }
                return null;
            } catch (IllegalStateException unused4) {
                Log.w("DrmConvertSession", "DrmManagerClient didn't initialize properly.");
                if (IsEmpty != 0) {
                }
                return null;
            }
            try {
                iOpenConvertSession = IsEmpty.openConvertSession(str);
            } catch (IllegalArgumentException e) {
                Log.w("DrmConvertSession", a.a(str, "Conversion of Mimetype: ", " is not supported."), e);
                if (IsEmpty != 0) {
                }
                return null;
            } catch (IllegalStateException e2) {
                Log.w("DrmConvertSession", "Could not access Open DrmFramework.", e2);
                if (IsEmpty != 0) {
                }
                return null;
            }
        }
        if (IsEmpty != 0 || iOpenConvertSession < 0) {
            return null;
        }
        return new cean(IsEmpty, iOpenConvertSession);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final byte[] b(byte[] bArr, int i) {
        DrmConvertedStatus drmConvertedStatusConvertData;
        if (bArr == null) {
            throw new IllegalArgumentException("Parameter inBuffer is null");
        }
        try {
            if (i != bArr.length) {
                drmConvertedStatusConvertData = this.a.convertData(this.b, Arrays.copyOf(bArr, i));
            } else {
                drmConvertedStatusConvertData = this.a.convertData(this.b, bArr);
            }
            if (drmConvertedStatusConvertData == null || drmConvertedStatusConvertData.statusCode != 1 || drmConvertedStatusConvertData.convertedData == null) {
                return null;
            }
            return drmConvertedStatusConvertData.convertedData;
        } catch (IllegalArgumentException e) {
            Log.w("DrmConvertSession", "Buffer with data to convert is illegal. Convertsession: " + this.b, e);
            return null;
        } catch (IllegalStateException e2) {
            Log.w("DrmConvertSession", "Could not convert data. Convertsession: " + this.b, e2);
            return null;
        }
    }
}
