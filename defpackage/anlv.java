package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.MessagePartData;

/* compiled from: PG */
/* loaded from: classes6.dex */
final /* synthetic */ class anlv extends fdbo implements fdap {
    public static final anlv a = new anlv();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public anlv() {
        super(1, MessagePartData.class, "isEndOfEmergency", "isEndOfEmergency()Z", 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdap
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        MessagePartData messagePartData = (MessagePartData) obj;
        messagePartData.getClass();
        return Boolean.valueOf(messagePartData.be());
    }
}
