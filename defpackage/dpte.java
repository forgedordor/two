package defpackage;

import android.view.View;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dpte implements hnx {
    final /* synthetic */ View a;
    final /* synthetic */ boolean b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dpte(View view, boolean z) {
        this.a = view;
        this.b = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hnx
    public final void a() {
        this.a.setKeepScreenOn(this.b);
    }
}
