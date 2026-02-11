package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bpzw extends dqyp {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqyp
    public final /* synthetic */ dqyj a() {
        return new bpzv(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(int i) {
        ap(new dqty("messages_annotations.annotation_type", 1, Integer.valueOf(i)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c() {
        ap(new dqty("messages_annotations.annotation_type", 2, 8));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(MessageIdType messageIdType) {
        int iIntValue = bpzx.c().intValue();
        if (iIntValue < 20040) {
            dqru.x("message_id", iIntValue);
        }
        ap(new dqpj("messages_annotations.message_id", 1, Long.valueOf(bary.a(messageIdType))));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e(dqxe dqxeVar) {
        int iIntValue = bpzx.c().intValue();
        if (iIntValue < 20040) {
            dqru.x("message_id", iIntValue);
        }
        ap(new dqpk("messages_annotations.message_id", 1, dqxeVar));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f(dqxe dqxeVar) {
        int iIntValue = bpzx.c().intValue();
        if (iIntValue < 20040) {
            dqru.x("message_id", iIntValue);
        }
        ap(new dqpk("messages_annotations.message_id", 3, dqxeVar));
    }
}
