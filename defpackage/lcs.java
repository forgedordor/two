package defpackage;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class lcs implements lcr {
    ClipData a;
    final int b;
    int c;
    Uri d;
    Bundle e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public lcs(ClipData clipData, int i) {
        this.a = clipData;
        this.b = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.lcr
    public final lcw a() {
        return new lcw(new lcv(this));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.lcr
    public final void b(ClipData clipData) {
        this.a = clipData;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.lcr
    public final void c(Bundle bundle) {
        this.e = bundle;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.lcr
    public final void d(int i) {
        this.c = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.lcr
    public final void e(Uri uri) {
        this.d = uri;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public lcs(lcw lcwVar) {
        this.a = lcwVar.d();
        this.b = lcwVar.b();
        this.c = lcwVar.a();
        this.d = lcwVar.a.d();
        this.e = lcwVar.a.e();
    }
}
