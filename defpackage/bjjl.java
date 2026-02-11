package defpackage;

import android.database.Cursor;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bjjl extends dqqf implements dqqj {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public bjjl(dqsy dqsyVar, Cursor cursor, String[] strArr, dqxe[] dqxeVarArr, dqwj dqwjVar, dqtm dqtmVar, bjjn bjjnVar) {
        super(dqsyVar, cursor, strArr, dqxeVarArr, bjju.a, dqwjVar, dqtmVar, bjjnVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqqf
    protected final /* synthetic */ dqpd b() {
        return new bjdn();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Possible override for method dqqf.c()V */
    public final MessageIdType c() {
        return new MessageIdType(getLong(cO(0, bjju.a)));
    }

    /* JADX DEBUG: Possible override for method dqqf.a()V */
    @Override // defpackage.dqqj
    public final Cursor a() {
        return this;
    }
}
