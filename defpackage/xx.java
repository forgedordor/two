package defpackage;

import android.support.v7.widget.ShareActionProvider;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class xx implements qa {
    final /* synthetic */ ShareActionProvider a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public xx(ShareActionProvider shareActionProvider) {
        this.a = shareActionProvider;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.qa
    public final void a() {
        xw xwVar = this.a.mOnShareTargetSelectedListener;
        if (xwVar != null) {
            xwVar.a();
        }
    }
}
