package com.google.knowledge.cerebra.sense.textclassifier.lib3;

import android.content.res.AssetFileDescriptor;
import defpackage.eugo;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ActionsSuggestionsModel implements AutoCloseable {
    public long a;
    private final AtomicBoolean b = new AtomicBoolean(false);

    /* compiled from: PG */
    public static final class ActionSuggestion {
        public final String a;
        public final String b;
        public final float c;
        public final NamedVariant[] d;
        public final byte[] e;
        public final RemoteActionTemplate[] f;
        public final Slot[] g;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public ActionSuggestion(String str, String str2, float f, NamedVariant[] namedVariantArr, byte[] bArr, RemoteActionTemplate[] remoteActionTemplateArr, Slot[] slotArr) {
            this.a = str;
            this.b = str2;
            this.c = f;
            this.d = namedVariantArr;
            this.e = bArr;
            this.f = remoteActionTemplateArr;
            this.g = slotArr;
        }
    }

    /* compiled from: PG */
    public static final class ActionSuggestionOptions {
    }

    /* compiled from: PG */
    public static final class ActionSuggestions {
        public final ActionSuggestion[] a;
        public final boolean b;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public ActionSuggestions(ActionSuggestion[] actionSuggestionArr, boolean z) {
            this.a = actionSuggestionArr;
            this.b = z;
        }
    }

    /* compiled from: PG */
    public static final class Conversation {
        public final ConversationMessage[] a;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public Conversation(ConversationMessage[] conversationMessageArr) {
            this.a = conversationMessageArr;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public ConversationMessage[] getConversationMessages() {
            return this.a;
        }
    }

    /* compiled from: PG */
    public static final class ConversationMessage {
        private final int a;
        private final String b;
        private final String c;
        private final String d;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public ConversationMessage(int i, String str, String str2, String str3) {
            this.a = i;
            this.b = str;
            this.c = str2;
            this.d = str3;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public String getDetectedTextLanguageTags() {
            return this.d;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public long getReferenceTimeMsUtc() {
            return 0L;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public String getReferenceTimezone() {
            return this.c;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public String getText() {
            return this.b;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public int getUserId() {
            return this.a;
        }
    }

    /* compiled from: PG */
    public static final class Slot {
        public final String a;
        public final int b;
        public final int c;
        public final int d;
        public final float e;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public Slot(String str, int i, int i2, int i3, float f) {
            this.a = str;
            this.b = i;
            this.c = i2;
            this.d = i3;
            this.e = f;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        eugo.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ActionsSuggestionsModel(AssetFileDescriptor assetFileDescriptor) {
        long jNativeNewActionsModelWithOffset = nativeNewActionsModelWithOffset(assetFileDescriptor.getParcelFileDescriptor().getFd(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength(), null);
        this.a = jNativeNewActionsModelWithOffset;
        if (jNativeNewActionsModelWithOffset == 0) {
            throw new IllegalArgumentException("Couldn't initialize actions model from file descriptor.");
        }
    }

    private native void nativeCloseActionsModel(long j);

    public static native String nativeGetLocalesWithOffset(int i, long j, long j2);

    public static native int nativeGetVersionWithOffset(int i, long j, long j2);

    private static native long nativeNewActionsModelWithOffset(int i, long j, long j2, byte[] bArr);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.AutoCloseable
    public final void close() {
        if (this.b.compareAndSet(false, true)) {
            nativeCloseActionsModel(this.a);
            this.a = 0L;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected final void finalize() throws Throwable {
        try {
            close();
        } finally {
            super.finalize();
        }
    }

    public native long nativeGetNativeModelPtr(long j);

    public native boolean nativeInitializeConversationIntentDetection(long j, byte[] bArr);

    public native ActionSuggestions nativeSuggestActions(long j, Conversation conversation, ActionSuggestionOptions actionSuggestionOptions, long j2, Object obj, String str, boolean z);
}
