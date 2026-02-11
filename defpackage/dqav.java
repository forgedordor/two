package defpackage;

import android.content.Context;
import com.google.android.apps.messaging.R;
import com.google.android.libraries.compose.ui.views.recycler.reactive.ReactiveGridLayoutManager;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dqav {
    private final fcsu a;
    private final fcsu b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dqav(fcsu fcsuVar, fcsu fcsuVar2) {
        this.a = fcsuVar;
        this.b = fcsuVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ReactiveGridLayoutManager a(dqay dqayVar) {
        Context context = (Context) this.a.b();
        context.getClass();
        return new ReactiveGridLayoutManager((dqao) this.b.b(), context.getResources().getDimensionPixelSize(R.dimen.standard_view_padding), dqayVar);
    }
}
