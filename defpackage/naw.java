package defpackage;

import android.os.Build;
import java.util.UUID;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class naw implements mir {
    public static final boolean a;
    public final UUID b;
    public final byte[] c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        boolean z = false;
        if ("Amazon".equals(Build.MANUFACTURER) && ("AFTM".equals(Build.MODEL) || "AFTB".equals(Build.MODEL))) {
            z = true;
        }
        a = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public naw(UUID uuid, byte[] bArr) {
        this.b = uuid;
        this.c = bArr;
    }
}
