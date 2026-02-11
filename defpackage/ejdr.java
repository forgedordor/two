package defpackage;

import android.content.Intent;
import android.net.Uri;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class ejdr implements fdpm {
    final /* synthetic */ ejdt a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ejdr(ejdt ejdtVar) {
        this.a = ejdtVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdpm
    public final /* bridge */ /* synthetic */ Object fO(Object obj, fcxy fcxyVar) {
        Uri uri = (Uri) obj;
        if (uri != null) {
            Intent intent = new Intent();
            intent.putExtra("resultKey", uri);
            this.a.a(-1, intent);
        }
        return fctx.a;
    }
}
