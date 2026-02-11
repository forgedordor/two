package defpackage;

import android.database.Cursor;
import com.google.android.apps.messaging.shared.datamodel.databasegen.queries.ParticipantIdsQuery;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bkot extends dqqf<bkot, bkov, bkox, ParticipantIdsQuery.BindData, bkos> implements dqqj {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public bkot(dqsy dqsyVar, Cursor cursor, String[] strArr, dqxe[] dqxeVarArr, dqwj dqwjVar, dqtm dqtmVar, bkov bkovVar) {
        super(dqsyVar, cursor, strArr, dqxeVarArr, ParticipantIdsQuery.a, dqwjVar, dqtmVar, bkovVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqqf
    protected final /* synthetic */ dqpd b() {
        return new bkky();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Possible override for method dqqf.c()V */
    public final String c() {
        return getString(cO(0, ParticipantIdsQuery.a));
    }

    /* JADX DEBUG: Possible override for method dqqf.a()V */
    @Override // defpackage.dqqj
    public final Cursor a() {
        return this;
    }
}
