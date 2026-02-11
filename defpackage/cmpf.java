package defpackage;

import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cmpf {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static cmtu a(ParticipantsTable.BindData bindData) {
        return new cmtu(bindData.T(), bindData.O(), bajp.b(bbax.a(bindData).c));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static cmtu b(ParticipantsTable.BindData bindData) {
        if (bindData != null) {
            return a(bindData);
        }
        return null;
    }
}
