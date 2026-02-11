package com.google.android.apps.messaging.shared.audio.attachment.ui;

import android.content.Context;
import android.util.AttributeSet;
import defpackage.aoni;
import defpackage.cogw;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class PausableChronometer extends aoni {
    public cogw a;
    public long b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public PausableChronometer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = 0L;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(long j) {
        this.b = j;
        setBase(this.a.a() - this.b);
    }
}
