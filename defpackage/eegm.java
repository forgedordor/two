package defpackage;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class eegm extends pnz {
    final /* synthetic */ eegq b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eegm(eegq eegqVar) {
        this.b = eegqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.pnz
    public final void b(Drawable drawable) {
        ColorStateList colorStateList = this.b.b;
        if (colorStateList != null) {
            drawable.setTintList(colorStateList);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.pnz
    public final void c(Drawable drawable) {
        eegq eegqVar = this.b;
        ColorStateList colorStateList = eegqVar.b;
        if (colorStateList != null) {
            drawable.setTint(colorStateList.getColorForState(eegqVar.d, colorStateList.getDefaultColor()));
        }
    }
}
