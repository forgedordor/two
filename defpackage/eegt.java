package defpackage;

import android.graphics.Typeface;
import com.google.android.material.chip.Chip;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eegt extends eeqd {
    final /* synthetic */ Chip a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eegt(Chip chip) {
        this.a = chip;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eeqd
    public final void b(Typeface typeface, boolean z) {
        Chip chip = this.a;
        eegx eegxVar = chip.e;
        chip.setText(eegxVar.o ? eegxVar.d : chip.getText());
        chip.requestLayout();
        chip.invalidate();
    }

    @Override // defpackage.eeqd
    public final void a(int i) {
    }
}
