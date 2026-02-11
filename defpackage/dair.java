package defpackage;

import android.view.View;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class dair {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void a(View view, Runnable runnable) {
        view.getViewTreeObserver().addOnGlobalLayoutListener(new daiq(view, runnable));
    }
}
