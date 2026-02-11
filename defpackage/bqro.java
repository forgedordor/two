package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;

/* compiled from: PG */
/* loaded from: classes7.dex */
public class bqro extends dqpg {
    public long a;
    public MessageIdType b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bqro() {
        super(bqsm.b());
        this.b = bary.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final bqrm a() {
        bqrn bqrnVar = new bqrn();
        bqrnVar.aD(aB());
        bqrnVar.a = this.a;
        bqrnVar.b = this.b;
        bqrnVar.cM = aC();
        return bqrnVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(MessageIdType messageIdType) {
        aE(1);
        this.b = messageIdType;
    }
}
