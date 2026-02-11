package defpackage;

import android.net.Uri;

/* compiled from: PG */
/* loaded from: classes.dex */
public abstract class bxl {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static void b(Uri uri) {
        lcg.j(uri, "OutputUri cannot be null.");
        new bws(uri);
    }

    public abstract Uri a();
}
