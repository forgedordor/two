package com.google.android.apps.messaging.shared.datamodel.search.common;

import android.os.CancellationSignal;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import defpackage.barn;
import defpackage.bxua;
import defpackage.bxwq;
import defpackage.bxwr;
import defpackage.byar;
import j$.util.Objects;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes7.dex */
public abstract class SearchQuery {

    /* compiled from: PG */
    public static final class ContentSearchFilter extends SearchFilter {
        public final int a;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public ContentSearchFilter(int i) {
            this.a = i;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // com.google.android.apps.messaging.shared.datamodel.search.common.SearchQuery.SearchFilter
        protected final byte a() {
            return (byte) 4;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public final boolean equals(Object obj) {
            if (this != obj) {
                return (obj instanceof ContentSearchFilter) && this.a == ((ContentSearchFilter) obj).a;
            }
            return true;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public final int hashCode() {
            return Objects.hashCode(Integer.valueOf(this.a));
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // com.google.android.apps.messaging.shared.datamodel.search.common.SearchQuery.SearchFilter, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.a);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public ContentSearchFilter(Parcel parcel) {
            this.a = parcel.readInt();
        }
    }

    /* compiled from: PG */
    public static final class ConversationListSearchFilter extends SearchFilter {
        public final byar a;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public ConversationListSearchFilter(byar byarVar) {
            this.a = byarVar;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // com.google.android.apps.messaging.shared.datamodel.search.common.SearchQuery.SearchFilter
        protected final byte a() {
            return (byte) 5;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public final boolean equals(Object obj) {
            return this == obj;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public final int hashCode() {
            return Objects.hashCode(this.a);
        }
    }

    /* compiled from: PG */
    public static final class ConversationSearchFilter extends SearchFilter {
        public final ConversationIdType a;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public ConversationSearchFilter(ConversationIdType conversationIdType) {
            this.a = conversationIdType;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // com.google.android.apps.messaging.shared.datamodel.search.common.SearchQuery.SearchFilter
        protected final byte a() {
            return (byte) 3;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public final boolean equals(Object obj) {
            if (this != obj) {
                return (obj instanceof ConversationSearchFilter) && this.a.equals(((ConversationSearchFilter) obj).a);
            }
            return true;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public final int hashCode() {
            return Objects.hashCode(this.a);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // com.google.android.apps.messaging.shared.datamodel.search.common.SearchQuery.SearchFilter, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeString(this.a.a());
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public ConversationSearchFilter(Parcel parcel) {
            this.a = barn.b(parcel.readString());
        }
    }

    /* compiled from: PG */
    public static final class FreeTextSearchFilter extends SearchFilter {
        public final String a;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public FreeTextSearchFilter(String str) {
            this.a = str;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // com.google.android.apps.messaging.shared.datamodel.search.common.SearchQuery.SearchFilter
        protected final byte a() {
            return (byte) 1;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public final boolean equals(Object obj) {
            if (this != obj) {
                return (obj instanceof FreeTextSearchFilter) && TextUtils.equals(this.a, ((FreeTextSearchFilter) obj).a);
            }
            return true;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public final int hashCode() {
            return Objects.hashCode(this.a);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // com.google.android.apps.messaging.shared.datamodel.search.common.SearchQuery.SearchFilter, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeString(this.a);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public FreeTextSearchFilter(Parcel parcel) {
            String string = parcel.readString();
            string.getClass();
            this.a = string;
        }
    }

    /* compiled from: PG */
    public static final class ParticipantSearchFilter extends SearchFilter {
        public final String a;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public ParticipantSearchFilter(String str) {
            this.a = str;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // com.google.android.apps.messaging.shared.datamodel.search.common.SearchQuery.SearchFilter
        protected final byte a() {
            return (byte) 2;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public final boolean equals(Object obj) {
            if (this != obj) {
                return (obj instanceof ParticipantSearchFilter) && TextUtils.equals(this.a, ((ParticipantSearchFilter) obj).a);
            }
            return true;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public final int hashCode() {
            return Objects.hashCode(this.a);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // com.google.android.apps.messaging.shared.datamodel.search.common.SearchQuery.SearchFilter, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeString(this.a);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public ParticipantSearchFilter(Parcel parcel) {
            String string = parcel.readString();
            string.getClass();
            this.a = string;
        }
    }

    /* compiled from: PG */
    public static abstract class SearchFilter implements Parcelable {
        public static final Parcelable.Creator<SearchFilter> CREATOR = new bxwr();

        protected abstract byte a();

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeByte(a());
        }
    }

    /* compiled from: PG */
    public static final class StarSearchFilter extends SearchFilter {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // com.google.android.apps.messaging.shared.datamodel.search.common.SearchQuery.SearchFilter
        protected final byte a() {
            return (byte) 5;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public final boolean equals(Object obj) {
            return obj instanceof StarSearchFilter;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public final int hashCode() {
            return 0;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static SearchQuery d(List list) {
        bxua bxuaVar = new bxua();
        bxuaVar.b(list);
        return bxuaVar.a();
    }

    public abstract CancellationSignal a();

    public abstract bxwq b();

    public abstract List c();
}
