package com.google.android.apps.messaging.shared.api.messaging.conversation;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.ajsr;
import defpackage.aklm;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class InvalidConversationId implements ConversationId {
    public static final InvalidConversationId a = new InvalidConversationId();
    public static final Parcelable.Creator<ConversationId> CREATOR = new ajsr();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private InvalidConversationId() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId
    public final aklm a() {
        return aklm.UNKNOWN;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId
    public final String b() {
        return "INVALID MAPI conversation id";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        throw new UnsupportedOperationException("InvalidConversationId should never be serialized.");
    }
}
