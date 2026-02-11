package defpackage;

import android.database.Cursor;
import com.google.android.apps.messaging.shared.datamodel.databasegen.queries.LocationAndLinkAnnotationIdsQuery;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bhkq extends dqqf<bhkq, bhks, bhku, LocationAndLinkAnnotationIdsQuery.BindData, bhkp> implements dqqj {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public bhkq(dqsy dqsyVar, Cursor cursor, String[] strArr, dqxe[] dqxeVarArr, dqwj dqwjVar, dqtm dqtmVar, bhks bhksVar) {
        super(dqsyVar, cursor, strArr, dqxeVarArr, LocationAndLinkAnnotationIdsQuery.a, dqwjVar, dqtmVar, bhksVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqqf
    protected final /* synthetic */ dqpd b() {
        return new bhkc();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Possible override for method dqqf.c()V */
    public final String c() {
        return getString(cO(0, LocationAndLinkAnnotationIdsQuery.a));
    }

    /* JADX DEBUG: Possible override for method dqqf.a()V */
    @Override // defpackage.dqqj
    public final Cursor a() {
        return this;
    }
}
