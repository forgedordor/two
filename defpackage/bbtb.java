package defpackage;

import android.database.Cursor;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.databasegen.queries.ConversationIdsQuery;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bbtb extends dqqf<bbtb, bbtc, bbtd, ConversationIdsQuery.BindData, bbta> implements dqqj {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public bbtb(dqsy dqsyVar, Cursor cursor, String[] strArr, dqxe[] dqxeVarArr, dqwj dqwjVar, dqtm dqtmVar, bbtc bbtcVar) {
        super(dqsyVar, cursor, strArr, dqxeVarArr, ConversationIdsQuery.a, dqwjVar, dqtmVar, bbtcVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqqf
    protected final /* synthetic */ dqpd b() {
        return new bbmu();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Possible override for method dqqf.c()V */
    public final ConversationIdType c() {
        return new ConversationIdType(getLong(cO(0, ConversationIdsQuery.a)));
    }

    /* JADX DEBUG: Possible override for method dqqf.a()V */
    @Override // defpackage.dqqj
    public final Cursor a() {
        return this;
    }
}
