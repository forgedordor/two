package defpackage;

import android.view.animation.Interpolator;

/* compiled from: PG */
/* loaded from: classes.dex */
final class ljl implements Interpolator {
    final /* synthetic */ ljn a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ljl(ljn ljnVar) {
        this.a = ljnVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        return this.a.b.getInterpolation(f);
    }
}
