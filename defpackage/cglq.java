package defpackage;

import com.google.android.apps.messaging.shared.notification2o.NotificationsReceiver;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cglq implements eora {
    final /* synthetic */ cgjm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cglq(cgjm cgjmVar) {
        this.a = cgjmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eora
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        eksl ekslVar = (eksl) NotificationsReceiver.a.h();
        ekslVar.X(cgey.o, this.a);
        ((eksl) ekslVar.h("com/google/android/apps/messaging/shared/notification2o/NotificationsReceiver$2", "onSuccess", 261, "NotificationsReceiver.java")).q("Successfully run callback");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eora
    public final void hi(Throwable th) {
        ((eksl) ((eksl) ((eksl) NotificationsReceiver.a.j()).g(th)).h("com/google/android/apps/messaging/shared/notification2o/NotificationsReceiver$2", "onFailure", (char) 266, "NotificationsReceiver.java")).q("Failed to run callback");
    }
}
