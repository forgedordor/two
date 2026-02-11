package defpackage;

import androidx.car.app.model.Alert;
import androidx.preference.Preference;
import androidx.preference.PreferenceGroup;

/* compiled from: PG */
/* loaded from: classes.dex */
final class ozr implements ozb {
    final /* synthetic */ PreferenceGroup a;
    final /* synthetic */ ozt b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ozr(ozt oztVar, PreferenceGroup preferenceGroup) {
        this.b = oztVar;
        this.a = preferenceGroup;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ozb
    public final boolean a(Preference preference) {
        this.a.ac(Alert.DURATION_SHOW_INDEFINITELY);
        this.b.b();
        return true;
    }
}
