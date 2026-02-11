package com.google.android.ims.rcsservice.chatsession.message.groupmanagement;

/* compiled from: PG */
/* loaded from: classes4.dex */
public abstract class GroupManagementRequestOrResponse {

    /* compiled from: PG */
    public enum Kind {
        REQUEST,
        RESPONSE
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static GroupManagementRequestOrResponse ofRequest(GroupManagementRequest groupManagementRequest) {
        return AutoOneOf_GroupManagementRequestOrResponse.request(groupManagementRequest);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static GroupManagementRequestOrResponse ofResponse(GroupManagementResponse groupManagementResponse) {
        return AutoOneOf_GroupManagementRequestOrResponse.response(groupManagementResponse);
    }

    public abstract Kind getKind();

    public abstract GroupManagementRequest request();

    public abstract GroupManagementResponse response();
}
