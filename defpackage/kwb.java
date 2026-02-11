package defpackage;

import android.app.Notification;
import android.app.Person;

/* compiled from: PG */
/* loaded from: classes.dex */
final class kwb {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static Notification.MessagingStyle a(Person person) {
        return new Notification.MessagingStyle(person);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static Notification.MessagingStyle b(Notification.MessagingStyle messagingStyle, boolean z) {
        return messagingStyle.setGroupConversation(z);
    }
}
