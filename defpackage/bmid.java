package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;

/* compiled from: PG */
/* loaded from: classes7.dex */
public class bmid extends dqpg {
    public long a;
    public ConversationIdType b;
    public int c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bmid() {
        super(bmjd.a().M());
        this.b = barn.a;
        this.c = 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final bmib a() {
        bmic bmicVar = new bmic();
        bmicVar.aD(aB());
        bmicVar.a = this.a;
        bmicVar.b = this.b;
        bmicVar.c = this.c;
        bmicVar.cM = aC();
        return bmicVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(int i) {
        aE(2);
        this.c = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(ConversationIdType conversationIdType) {
        aE(1);
        this.b = conversationIdType;
    }
}
