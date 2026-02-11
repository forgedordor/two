package com.google.android.rcs.client.chatsession.message;

import com.google.android.ims.rcsservice.chatsession.message.ChatMessage;
import defpackage.eyga;

/* compiled from: PG */
/* loaded from: classes5.dex */
public class TextMessage extends ChatMessage {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public TextMessage(String str) {
        super(ChatMessage.Type.TEXT, str.getBytes());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public TextMessage(String str, String str2, Long l) {
        super(ChatMessage.Type.TEXT, str.getBytes(), str2, l);
    }

    public TextMessage(String str, String str2, Long l, eyga eygaVar) {
        super(ChatMessage.Type.TEXT, str.getBytes(), str2, l, eygaVar);
    }
}
