package com.google.android.apps.messaging.multishare.chip;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;
import defpackage.afmu;
import defpackage.afmw;
import defpackage.alqm;
import defpackage.alre;
import defpackage.fdbq;

/* compiled from: PG */
/* loaded from: classes2.dex */
public interface ChipId extends Parcelable {

    /* compiled from: PG */
    public static final class Conversation implements ChipId {
        public static final Parcelable.Creator<Conversation> CREATOR = new afmu();
        public final ConversationId a;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public Conversation(ConversationId conversationId) {
            conversationId.getClass();
            this.a = conversationId;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Conversation) && fdbq.f(this.a, ((Conversation) obj).a);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public final int hashCode() {
            return this.a.hashCode();
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public final String toString() {
            return "Conversation(conversationId=" + this.a + ")";
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            Bundle bundle = new Bundle();
            bundle.putParcelable("conversation_id", this.a);
            parcel.writeBundle(bundle);
        }
    }

    /* compiled from: PG */
    public static final class Identity implements ChipId {
        public static final Parcelable.Creator<Identity> CREATOR = new afmw();
        public final alqm a;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public Identity(alqm alqmVar) {
            alqmVar.getClass();
            this.a = alqmVar;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Identity) && fdbq.f(this.a, ((Identity) obj).a);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public final int hashCode() {
            return this.a.hashCode();
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public final String toString() {
            return "Identity(messagingIdentity=" + this.a + ")";
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            Bundle bundle = new Bundle();
            bundle.putParcelable("identity", alre.d(this.a));
            parcel.writeBundle(bundle);
        }
    }

    /* compiled from: PG */
    public interface a {
        alre K();
    }
}
