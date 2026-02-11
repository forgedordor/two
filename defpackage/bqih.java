package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bqih extends dqye {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bqih() {
        super("message_photos_sharing");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: b()Ldqyd; */
    /* JADX DEBUG: Possible override for method dqye.a()Ldqsy; */
    @Override // defpackage.dqye
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final bqig b() {
        ah();
        return new bqig(this.c, this.a, this.b, this.d.g(), this.e.g());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(MessageIdType messageIdType) {
        String[] strArr = bqik.a;
        bqij bqijVar = new bqij();
        bqijVar.ap(new dqpj("message_photos_sharing.message_id", 1, Long.valueOf(bary.a(messageIdType))));
        aj(new bqii(bqijVar), "message_photos_sharing-buildAndUpdateForMessageId");
    }
}
