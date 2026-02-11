package defpackage;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.google.android.material.chip.Chip;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eegu extends ViewOutlineProvider {
    final /* synthetic */ Chip a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eegu(Chip chip) {
        this.a = chip;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        eegx eegxVar = this.a.e;
        if (eegxVar != null) {
            eegxVar.getOutline(outline);
        } else {
            outline.setAlpha(0.0f);
        }
    }
}
