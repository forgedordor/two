package com.google.android.gms.search.ime.internal;

import com.google.android.gms.search.ime.GetCorpusHandlesRegisteredForIMECall$Response;
import com.google.android.gms.search.ime.GetIMEUpdatesCall$Response;
import com.google.android.gms.search.ime.internal.IIMEUpdatesCallbacks;
import defpackage.dcgq;

/* compiled from: PG */
/* loaded from: classes3.dex */
public class IMEUpdatesResultCallbacks<R> extends IIMEUpdatesCallbacks.Stub {
    private final dcgq a;
    private final Class b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public IMEUpdatesResultCallbacks(dcgq<R> dcgqVar, Class<R> cls) {
        this.a = dcgqVar;
        this.b = cls;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.gms.search.ime.internal.IIMEUpdatesCallbacks
    public void onGetCorpusHandlesRegisteredForIMEResponse(GetCorpusHandlesRegisteredForIMECall$Response getCorpusHandlesRegisteredForIMECall$Response) {
        this.a.c(this.b.cast(getCorpusHandlesRegisteredForIMECall$Response));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.gms.search.ime.internal.IIMEUpdatesCallbacks
    public void onGetIMEUpdatesResponse(GetIMEUpdatesCall$Response getIMEUpdatesCall$Response) {
        this.a.c(this.b.cast(getIMEUpdatesCall$Response));
    }
}
