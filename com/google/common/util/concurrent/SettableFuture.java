package com.google.common.util.concurrent;

import defpackage.eooi;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class SettableFuture<V> extends eooi.f<V> {
    public static final /* synthetic */ int a = 0;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private SettableFuture() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static <V> SettableFuture<V> create() {
        return new SettableFuture<>();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eooi
    public boolean set(V v) {
        return super.set(v);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eooi
    public boolean setException(Throwable th) {
        return super.setException(th);
    }
}
