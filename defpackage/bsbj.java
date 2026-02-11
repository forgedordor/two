package defpackage;

import androidx.car.app.model.Alert;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bsbj implements dqsj {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqsj
    public final String a() {
        return "participants";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqsj
    public final void b(dqsy dqsyVar) {
        dqsyVar.v(ParticipantsTable.m(Alert.DURATION_SHOW_INDEFINITELY, "participants"));
        for (String str : ParticipantsTable.o(Alert.DURATION_SHOW_INDEFINITELY)) {
            dqsyVar.v(str);
        }
    }
}
