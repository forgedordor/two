package org.chromium.base;

import internal.J.N;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class JniRepeatingCallback<T> implements Callback<T> {
    final long a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private JniRepeatingCallback(long j) {
        this.a = j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.chromium.base.Callback
    public final void a(Object obj) {
        long j = this.a;
        if (j != 0) {
            N.MOngYY7q(j, true, obj);
        }
    }
}
