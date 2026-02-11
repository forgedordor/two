package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;

/* compiled from: PG */
/* loaded from: classes7.dex */
public class boco extends dqpg {
    public long a;
    public ConversationIdType b;
    public boolean c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boco() {
        super(bodn.b());
        this.b = barn.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final bocm a() {
        bocn bocnVar = new bocn();
        bocnVar.aD(aB());
        bocnVar.a = this.a;
        bocnVar.b = this.b;
        bocnVar.c = this.c;
        bocnVar.cM = aC();
        return bocnVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(ConversationIdType conversationIdType) {
        aE(1);
        this.b = conversationIdType;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(boolean z) {
        aE(2);
        this.c = z;
    }
}
