package defpackage;

import com.google.android.rcs.client.messaging.data.AutoValue_GroupNotification;
import com.google.android.rcs.client.messaging.data.Conversation;
import com.google.android.rcs.client.messaging.data.GroupEvent;
import com.google.android.rcs.client.messaging.data.GroupInformation;
import com.google.android.rcs.client.messaging.data.GroupNotification;
import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class efhs extends efjh {
    private Conversation a;
    private Optional b = Optional.empty();
    private Optional c = Optional.empty();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.efjh
    public final GroupNotification a() {
        Conversation conversation = this.a;
        if (conversation != null) {
            return new AutoValue_GroupNotification(conversation, this.b, this.c);
        }
        throw new IllegalStateException("Missing required properties: conversation");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.efjh
    public final void b(Conversation conversation) {
        if (conversation == null) {
            throw new NullPointerException("Null conversation");
        }
        this.a = conversation;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.efjh
    public final void c(GroupEvent groupEvent) {
        this.c = Optional.of(groupEvent);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.efjh
    public final void d(GroupInformation groupInformation) {
        this.b = Optional.of(groupInformation);
    }
}
