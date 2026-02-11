package org.chromium.net;

import java.util.concurrent.RejectedExecutionException;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class InlineExecutionProhibitedException extends RejectedExecutionException {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public InlineExecutionProhibitedException() {
        super("Inline execution is prohibited for this request");
    }
}
