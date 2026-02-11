package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class boiu extends dqyp {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqyp
    public final /* synthetic */ dqyj a() {
        return new boit(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(ConversationIdType conversationIdType) {
        ap(new dqpj("conversation_to_participants.conversation_id", 1, Long.valueOf(barn.a(conversationIdType))));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(dqxe dqxeVar) {
        ap(new dqpk("conversation_to_participants.conversation_id", 1, dqxeVar));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(dqxe dqxeVar) {
        ap(new dqpk("conversation_to_participants.conversation_id", 3, dqxeVar));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e(long j) {
        ap(new dqty("conversation_to_participants.participant_id", 1, Long.valueOf(j)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f(Iterable iterable) {
        ap(new dqpm("conversation_to_participants.participant_id", 3, as(iterable), true));
    }
}
