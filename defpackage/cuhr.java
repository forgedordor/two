package defpackage;

import com.google.android.apps.messaging.R;
import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cuhr implements cuhh {
    final /* synthetic */ fcsu a;
    final /* synthetic */ fcsu b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cuhr(fcsu fcsuVar, fcsu fcsuVar2) {
        this.a = fcsuVar;
        this.b = fcsuVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cuhh
    public final Optional a() {
        return (!((asgu) this.a.b()).a() || eehf.b()) ? ((asgn) this.b.b()).a() ? Optional.of(Integer.valueOf(R.style.ThemeOverlay_BugleCoolRanch_DynamicColors_DayNight)) : Optional.empty() : Optional.empty();
    }
}
