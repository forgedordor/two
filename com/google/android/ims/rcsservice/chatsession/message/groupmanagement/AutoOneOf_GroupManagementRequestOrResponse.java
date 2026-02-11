package com.google.android.ims.rcsservice.chatsession.message.groupmanagement;

import com.google.android.ims.rcsservice.chatsession.message.groupmanagement.GroupManagementRequestOrResponse;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class AutoOneOf_GroupManagementRequestOrResponse {

    /* compiled from: PG */
    private static final class Impl_request extends Parent_ {
        private final GroupManagementRequest request;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public Impl_request(GroupManagementRequest groupManagementRequest) {
            super();
            this.request = groupManagementRequest;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public boolean equals(Object obj) {
            if (obj instanceof GroupManagementRequestOrResponse) {
                GroupManagementRequestOrResponse groupManagementRequestOrResponse = (GroupManagementRequestOrResponse) obj;
                if (getKind() == groupManagementRequestOrResponse.getKind() && this.request.equals(groupManagementRequestOrResponse.request())) {
                    return true;
                }
            }
            return false;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // com.google.android.ims.rcsservice.chatsession.message.groupmanagement.GroupManagementRequestOrResponse
        public GroupManagementRequestOrResponse.Kind getKind() {
            return GroupManagementRequestOrResponse.Kind.REQUEST;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public int hashCode() {
            return this.request.hashCode();
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // com.google.android.ims.rcsservice.chatsession.message.groupmanagement.AutoOneOf_GroupManagementRequestOrResponse.Parent_, com.google.android.ims.rcsservice.chatsession.message.groupmanagement.GroupManagementRequestOrResponse
        public GroupManagementRequest request() {
            return this.request;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public String toString() {
            return "GroupManagementRequestOrResponse{request=" + String.valueOf(this.request) + "}";
        }
    }

    /* compiled from: PG */
    private static final class Impl_response extends Parent_ {
        private final GroupManagementResponse response;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public Impl_response(GroupManagementResponse groupManagementResponse) {
            super();
            this.response = groupManagementResponse;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public boolean equals(Object obj) {
            if (obj instanceof GroupManagementRequestOrResponse) {
                GroupManagementRequestOrResponse groupManagementRequestOrResponse = (GroupManagementRequestOrResponse) obj;
                if (getKind() == groupManagementRequestOrResponse.getKind() && this.response.equals(groupManagementRequestOrResponse.response())) {
                    return true;
                }
            }
            return false;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // com.google.android.ims.rcsservice.chatsession.message.groupmanagement.GroupManagementRequestOrResponse
        public GroupManagementRequestOrResponse.Kind getKind() {
            return GroupManagementRequestOrResponse.Kind.RESPONSE;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public int hashCode() {
            return this.response.hashCode();
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // com.google.android.ims.rcsservice.chatsession.message.groupmanagement.AutoOneOf_GroupManagementRequestOrResponse.Parent_, com.google.android.ims.rcsservice.chatsession.message.groupmanagement.GroupManagementRequestOrResponse
        public GroupManagementResponse response() {
            return this.response;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public String toString() {
            return "GroupManagementRequestOrResponse{response=" + String.valueOf(this.response) + "}";
        }
    }

    /* compiled from: PG */
    private static abstract class Parent_ extends GroupManagementRequestOrResponse {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        private Parent_() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // com.google.android.ims.rcsservice.chatsession.message.groupmanagement.GroupManagementRequestOrResponse
        public GroupManagementRequest request() {
            throw new UnsupportedOperationException(getKind().toString());
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // com.google.android.ims.rcsservice.chatsession.message.groupmanagement.GroupManagementRequestOrResponse
        public GroupManagementResponse response() {
            throw new UnsupportedOperationException(getKind().toString());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private AutoOneOf_GroupManagementRequestOrResponse() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static GroupManagementRequestOrResponse request(GroupManagementRequest groupManagementRequest) {
        groupManagementRequest.getClass();
        return new Impl_request(groupManagementRequest);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static GroupManagementRequestOrResponse response(GroupManagementResponse groupManagementResponse) {
        groupManagementResponse.getClass();
        return new Impl_response(groupManagementResponse);
    }
}
