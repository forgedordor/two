package defpackage;

import androidx.car.app.model.Alert;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ProfilesTable;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bsuk implements dqsj {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqsj
    public final String a() {
        return "profiles_table";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqsj
    public final void b(dqsy dqsyVar) {
        ProfilesTable.e(dqsyVar, Alert.DURATION_SHOW_INDEFINITELY);
    }
}
