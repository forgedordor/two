package defpackage;

import android.view.View;
import com.google.android.material.appbar.AppBarLayout;
import j$.util.Objects;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eecm implements ldn {
    final /* synthetic */ AppBarLayout a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eecm(AppBarLayout appBarLayout) {
        this.a = appBarLayout;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ldn
    public final lgt ez(View view, lgt lgtVar) {
        AppBarLayout appBarLayout = this.a;
        lgt lgtVar2 = true != appBarLayout.getFitsSystemWindows() ? null : lgtVar;
        if (!Objects.equals(appBarLayout.c, lgtVar2)) {
            appBarLayout.c = lgtVar2;
            appBarLayout.o();
            appBarLayout.requestLayout();
        }
        return lgtVar;
    }
}
