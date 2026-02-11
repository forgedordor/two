package com.google.android.apps.messaging.shared.conversation.draft;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.apps.messaging.shared.api.messaging.MessageId;
import defpackage.avnu;
import defpackage.cqcy;
import defpackage.fdbk;
import defpackage.fdbq;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class EditingData implements Parcelable {
    public static final Parcelable.Creator<EditingData> CREATOR = new avnu();
    public final MessageId a;
    public final String b;
    public final MessageId c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public EditingData(MessageId messageId, String str, MessageId messageId2) {
        messageId.getClass();
        messageId2.getClass();
        this.a = messageId;
        this.b = str;
        this.c = messageId2;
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
        if (!(obj instanceof EditingData)) {
            return false;
        }
        EditingData editingData = (EditingData) obj;
        return fdbq.f(this.a, editingData.a) && fdbq.f(this.b, editingData.b) && fdbq.f(this.c, editingData.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.c.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        String str = this.b;
        CharSequence charSequenceC = str != null ? cqcy.c(str) : null;
        return "EditingData(editedMessageId=" + this.a + ", editMessageText=" + ((Object) charSequenceC) + ", lastEditMessageId=" + this.c + ")";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeParcelable(this.a, i);
        parcel.writeString(this.b);
        parcel.writeParcelable(this.c, i);
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0005: CONSTRUCTOR 
      (r1v0 com.google.android.apps.messaging.shared.api.messaging.MessageId)
      (wrap:java.lang.String:?: TERNARY null = ((wrap:int:0x0000: ARITH (r4v0 int) & (2 int) A[WRAPPED]) != (0 int)) ? (null java.lang.String) : (r2v0 java.lang.String))
      (r3v0 com.google.android.apps.messaging.shared.api.messaging.MessageId)
     A[MD:(com.google.android.apps.messaging.shared.api.messaging.MessageId, java.lang.String, com.google.android.apps.messaging.shared.api.messaging.MessageId):void (m)] (LINE:2) call: com.google.android.apps.messaging.shared.conversation.draft.EditingData.<init>(com.google.android.apps.messaging.shared.api.messaging.MessageId, java.lang.String, com.google.android.apps.messaging.shared.api.messaging.MessageId):void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ EditingData(MessageId messageId, String str, MessageId messageId2, int i, fdbk fdbkVar) {
        this(messageId, (i & 2) != 0 ? null : str, messageId2);
    }
}
