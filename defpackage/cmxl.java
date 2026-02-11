package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cmxl implements baya {
    final cmxn a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cmxl(cmxn cmxnVar) {
        this.a = cmxnVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.baya
    public final void c(MessageCoreData messageCoreData) {
        this.a.k(messageCoreData.F().f(), new dzfh("ToFileDownloaded"), cmxm.TACHYGRAM_MESSAGE_ARRIVED);
    }
}
