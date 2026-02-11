package defpackage;

import android.content.ContentResolver;
import android.net.Uri;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class rmq implements rlr, rmr {
    private final ContentResolver a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public rmq(ContentResolver contentResolver) {
        this.a = contentResolver;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.rmr
    public final rfg a(Uri uri) {
        return new rfo(this.a, uri);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.rlr
    public final rlq b(rlz rlzVar) {
        return new rmt(this);
    }
}
