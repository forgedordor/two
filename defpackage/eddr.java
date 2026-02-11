package defpackage;

import android.content.Context;
import android.net.Uri;
import java.io.OutputStream;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eddr {
    public final Context a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eddr(Context context) {
        this.a = context;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final OutputStream a(Uri uri) {
        return ebsv.c(this.a, uri, ebsu.c);
    }
}
