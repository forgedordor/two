package com.google.media.webrtc.common;

import io.grpc.Status;

/* compiled from: PG */
/* loaded from: classes5.dex */
public class StatusOr<T> {
    public boolean hasValue;
    public Status status;
    public T value;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private StatusOr() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static <T> StatusOr<T> fromStatus(Status status) {
        StatusOr<T> statusOr = new StatusOr<>();
        statusOr.status = status;
        statusOr.hasValue = false;
        return statusOr;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static <T> StatusOr<T> fromValue(T t) {
        StatusOr<T> statusOr = new StatusOr<>();
        statusOr.status = Status.b;
        statusOr.hasValue = true;
        statusOr.value = t;
        return statusOr;
    }
}
