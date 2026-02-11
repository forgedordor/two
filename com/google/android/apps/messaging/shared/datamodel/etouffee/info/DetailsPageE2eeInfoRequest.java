package com.google.android.apps.messaging.shared.datamodel.etouffee.info;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.apps.messaging.shared.api.messaging.Conversation;
import defpackage.bwuq;
import defpackage.elyd;
import defpackage.fdbk;
import defpackage.fdbq;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class DetailsPageE2eeInfoRequest implements Parcelable {
    public static final Parcelable.Creator<DetailsPageE2eeInfoRequest> CREATOR = new bwuq();
    public final String a;
    public final Conversation b;
    public final elyd c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public DetailsPageE2eeInfoRequest(String str, Conversation conversation, elyd elydVar) {
        str.getClass();
        elydVar.getClass();
        this.a = str;
        this.b = conversation;
        this.c = elydVar;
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
        if (!(obj instanceof DetailsPageE2eeInfoRequest)) {
            return false;
        }
        DetailsPageE2eeInfoRequest detailsPageE2eeInfoRequest = (DetailsPageE2eeInfoRequest) obj;
        return fdbq.f(this.a, detailsPageE2eeInfoRequest.a) && fdbq.f(this.b, detailsPageE2eeInfoRequest.b) && this.c == detailsPageE2eeInfoRequest.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Conversation conversation = this.b;
        return ((iHashCode + (conversation == null ? 0 : conversation.hashCode())) * 31) + this.c.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "DetailsPageE2eeInfoRequest(conversationId=" + this.a + ", conversation=" + this.b + ", reason=" + this.c + ")";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.a);
        parcel.writeParcelable(this.b, i);
        parcel.writeString(this.c.name());
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0005: CONSTRUCTOR 
      (r1v0 java.lang.String)
      (wrap:com.google.android.apps.messaging.shared.api.messaging.Conversation:?: TERNARY null = ((wrap:int:0x0000: ARITH (r4v0 int) & (2 int) A[WRAPPED]) != (0 int)) ? (null com.google.android.apps.messaging.shared.api.messaging.Conversation) : (r2v0 com.google.android.apps.messaging.shared.api.messaging.Conversation))
      (r3v0 elyd)
     A[MD:(java.lang.String, com.google.android.apps.messaging.shared.api.messaging.Conversation, elyd):void (m)] (LINE:2) call: com.google.android.apps.messaging.shared.datamodel.etouffee.info.DetailsPageE2eeInfoRequest.<init>(java.lang.String, com.google.android.apps.messaging.shared.api.messaging.Conversation, elyd):void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ DetailsPageE2eeInfoRequest(String str, Conversation conversation, elyd elydVar, int i, fdbk fdbkVar) {
        this(str, (i & 2) != 0 ? null : conversation, elydVar);
    }
}
