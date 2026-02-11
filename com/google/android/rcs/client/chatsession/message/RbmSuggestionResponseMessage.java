package com.google.android.rcs.client.chatsession.message;

import com.google.android.ims.rcsservice.chatsession.message.ChatMessage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public class RbmSuggestionResponseMessage extends ChatMessage {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public RbmSuggestionResponseMessage(String str) {
        super(ChatMessage.Type.RBM_SUGGESTION_RESPONSE, str.getBytes());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public RbmSuggestionResponseMessage(String str, String str2, Long l) {
        super(ChatMessage.Type.RBM_SUGGESTION_RESPONSE, str.getBytes(), str2, l);
    }
}
