package com.google.android.rcs.client.messaging.data;

import com.google.android.rcs.client.messaging.data.Message;
import defpackage.efju;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class AutoOneOf_Message_MessageContent {

    /* compiled from: PG */
    private static final class Impl_basicTextMessage extends Parent_ {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // com.google.android.rcs.client.messaging.data.Message.MessageContent
        public final efju a() {
            throw null;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public final boolean equals(Object obj) {
            throw null;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public final int hashCode() {
            throw null;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public final String toString() {
            throw null;
        }
    }

    /* compiled from: PG */
    private static final class Impl_chat extends Parent_ {
        private final ChatMessage a;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public Impl_chat(ChatMessage chatMessage) {
            this.a = chatMessage;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // com.google.android.rcs.client.messaging.data.Message.MessageContent
        public final efju a() {
            return efju.CHAT;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // com.google.android.rcs.client.messaging.data.AutoOneOf_Message_MessageContent.Parent_, com.google.android.rcs.client.messaging.data.Message.MessageContent
        public final ChatMessage b() {
            return this.a;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public final boolean equals(Object obj) {
            if (obj instanceof Message.MessageContent) {
                Message.MessageContent messageContent = (Message.MessageContent) obj;
                if (efju.CHAT == messageContent.a() && this.a.equals(messageContent.b())) {
                    return true;
                }
            }
            return false;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public final int hashCode() {
            return this.a.hashCode();
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public final String toString() {
            return "MessageContent{chat=" + this.a.toString() + "}";
        }
    }

    /* compiled from: PG */
    private static final class Impl_fileTransferInformation extends Parent_ {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // com.google.android.rcs.client.messaging.data.Message.MessageContent
        public final efju a() {
            throw null;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // com.google.android.rcs.client.messaging.data.AutoOneOf_Message_MessageContent.Parent_, com.google.android.rcs.client.messaging.data.Message.MessageContent
        public final FileTransferInformation c() {
            throw null;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public final boolean equals(Object obj) {
            throw null;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public final int hashCode() {
            throw null;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public final String toString() {
            throw null;
        }
    }

    /* compiled from: PG */
    public static final class Impl_isComposing extends Parent_ {
        private final IsComposingMessage a;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public Impl_isComposing(IsComposingMessage isComposingMessage) {
            this.a = isComposingMessage;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // com.google.android.rcs.client.messaging.data.Message.MessageContent
        public final efju a() {
            return efju.IS_COMPOSING;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // com.google.android.rcs.client.messaging.data.AutoOneOf_Message_MessageContent.Parent_, com.google.android.rcs.client.messaging.data.Message.MessageContent
        public final IsComposingMessage d() {
            return this.a;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public final boolean equals(Object obj) {
            if (obj instanceof Message.MessageContent) {
                Message.MessageContent messageContent = (Message.MessageContent) obj;
                if (efju.IS_COMPOSING == messageContent.a() && this.a.equals(messageContent.d())) {
                    return true;
                }
            }
            return false;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public final int hashCode() {
            return this.a.hashCode();
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public final String toString() {
            return "MessageContent{isComposing=" + this.a.toString() + "}";
        }
    }

    /* compiled from: PG */
    private static final class Impl_locationInformation extends Parent_ {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // com.google.android.rcs.client.messaging.data.Message.MessageContent
        public final efju a() {
            throw null;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // com.google.android.rcs.client.messaging.data.AutoOneOf_Message_MessageContent.Parent_, com.google.android.rcs.client.messaging.data.Message.MessageContent
        public final LocationInformation e() {
            throw null;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public final boolean equals(Object obj) {
            throw null;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public final int hashCode() {
            throw null;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public final String toString() {
            throw null;
        }
    }

    /* compiled from: PG */
    private static final class Impl_messageReceipt extends Parent_ {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // com.google.android.rcs.client.messaging.data.Message.MessageContent
        public final efju a() {
            throw null;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public final boolean equals(Object obj) {
            throw null;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // com.google.android.rcs.client.messaging.data.AutoOneOf_Message_MessageContent.Parent_, com.google.android.rcs.client.messaging.data.Message.MessageContent
        public final MessageReceipt f() {
            throw null;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public final int hashCode() {
            throw null;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public final String toString() {
            throw null;
        }
    }

    /* compiled from: PG */
    private static abstract class Parent_ extends Message.MessageContent {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // com.google.android.rcs.client.messaging.data.Message.MessageContent
        public ChatMessage b() {
            throw new UnsupportedOperationException(a().toString());
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // com.google.android.rcs.client.messaging.data.Message.MessageContent
        public FileTransferInformation c() {
            throw new UnsupportedOperationException(a().toString());
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // com.google.android.rcs.client.messaging.data.Message.MessageContent
        public IsComposingMessage d() {
            throw new UnsupportedOperationException(a().toString());
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // com.google.android.rcs.client.messaging.data.Message.MessageContent
        public LocationInformation e() {
            throw new UnsupportedOperationException(a().toString());
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // com.google.android.rcs.client.messaging.data.Message.MessageContent
        public MessageReceipt f() {
            throw new UnsupportedOperationException(a().toString());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static Message.MessageContent a(ChatMessage chatMessage) {
        chatMessage.getClass();
        return new Impl_chat(chatMessage);
    }
}
