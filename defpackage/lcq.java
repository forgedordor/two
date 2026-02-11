package defpackage;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class lcq implements lcr {
    private final ContentInfo.Builder a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public lcq(ClipData clipData, int i) {
        this.a = new ContentInfo.Builder(clipData, i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.lcr
    public final lcw a() {
        return new lcw(new lct(this.a.build()));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.lcr
    public final void b(ClipData clipData) {
        this.a.setClip(clipData);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.lcr
    public final void c(Bundle bundle) {
        this.a.setExtras(bundle);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.lcr
    public final void d(int i) {
        this.a.setFlags(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.lcr
    public final void e(Uri uri) {
        this.a.setLinkUri(uri);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public lcq(lcw lcwVar) {
        this.a = new ContentInfo.Builder(lcwVar.e());
    }
}
