package defpackage;

import android.view.View;
import com.google.android.material.snackbar.BaseTransientBottomBar;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eeub implements ldn {
    final /* synthetic */ BaseTransientBottomBar a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eeub(BaseTransientBottomBar baseTransientBottomBar) {
        this.a = baseTransientBottomBar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ldn
    public final lgt ez(View view, lgt lgtVar) {
        BaseTransientBottomBar baseTransientBottomBar = this.a;
        baseTransientBottomBar.m = lgtVar.a();
        baseTransientBottomBar.n = lgtVar.b();
        baseTransientBottomBar.o = lgtVar.c();
        baseTransientBottomBar.k();
        return lgtVar;
    }
}
