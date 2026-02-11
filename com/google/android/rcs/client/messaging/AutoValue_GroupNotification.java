package com.google.android.rcs.client.messaging;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class AutoValue_GroupNotification extends GroupNotification {
    private final Conversation a;
    private final GroupInformation b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public AutoValue_GroupNotification(Conversation conversation, GroupInformation groupInformation) {
        this.a = conversation;
        this.b = groupInformation;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.rcs.client.messaging.GroupNotification
    public final Conversation a() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.rcs.client.messaging.GroupNotification
    public final GroupInformation b() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof GroupNotification) {
            GroupNotification groupNotification = (GroupNotification) obj;
            if (this.a.equals(groupNotification.a()) && this.b.equals(groupNotification.b())) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        GroupInformation groupInformation = this.b;
        return "GroupNotification{conversation=" + this.a.toString() + ", groupInformation=" + groupInformation.toString() + "}";
    }
}
