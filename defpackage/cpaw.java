package defpackage;

import android.content.Context;
import android.view.animation.AlphaAnimation;

/* compiled from: PG */
@Deprecated
/* loaded from: classes8.dex */
public final class cpaw extends AlphaAnimation {
    private final Context a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cpaw(Context context, float f, float f2) {
        super(f, f2);
        this.a = context;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.animation.Animation
    public final void setDuration(long j) {
        super.setDuration(cpax.a(this.a, j));
    }
}
