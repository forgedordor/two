package defpackage;

import android.widget.ImageView;
import com.google.android.apps.messaging.R;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class daet implements dagf {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dagf
    public final int a() {
        return R.id.zero_state_search_location_star_icon;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dagf
    public final void b(cpdw cpdwVar, boolean z) {
        if (cpdwVar.i() || z) {
            ((ImageView) cpdwVar.b()).setVisibility(true != z ? 8 : 0);
        }
    }
}
