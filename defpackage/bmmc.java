package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bmmc extends dqye {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bmmc() {
        super("business_conversations_metadata");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: b()Ldqyd; */
    /* JADX DEBUG: Possible override for method dqye.a()Ldqsy; */
    @Override // defpackage.dqye
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final bmmb b() {
        ah();
        return new bmmb(this.c, this.a, this.b, this.d.g(), this.e.g());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(aslb aslbVar) {
        if (aslbVar == null) {
            this.a.putNull("chatbot_directory_conversation_state");
        } else {
            this.a.put("chatbot_directory_conversation_state", Integer.valueOf(aslbVar.a()));
        }
    }
}
