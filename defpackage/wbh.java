package defpackage;

import android.app.Activity;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class wbh implements hnx {
    final /* synthetic */ Activity a;
    final /* synthetic */ int b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public wbh(Activity activity, int i) {
        this.a = activity;
        this.b = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hnx
    public final void a() {
        this.a.setRequestedOrientation(this.b);
    }
}
