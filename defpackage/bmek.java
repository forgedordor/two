package defpackage;

import android.database.Cursor;
import com.google.android.apps.messaging.shared.datamodel.databasegen.queries.UrlSearchQuery;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bmek extends dqqf<bmek, bmem, bmeo, UrlSearchQuery.BindData, bmej> implements dqqj {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public bmek(dqsy dqsyVar, Cursor cursor, String[] strArr, dqxe[] dqxeVarArr, dqwj dqwjVar, dqtm dqtmVar, bmem bmemVar) {
        super(dqsyVar, cursor, strArr, dqxeVarArr, UrlSearchQuery.a, dqwjVar, dqtmVar, bmemVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqqf
    protected final /* synthetic */ dqpd b() {
        return new blmw();
    }

    /* JADX DEBUG: Possible override for method dqqf.a()V */
    @Override // defpackage.dqqj
    public final Cursor a() {
        return this;
    }
}
