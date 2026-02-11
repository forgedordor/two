package io.grpc;

import defpackage.fbrg;

/* compiled from: PG */
/* loaded from: classes6.dex */
public class StatusException extends Exception {
    private static final long serialVersionUID = -660954903976144640L;
    public final Status a;
    public final fbrg b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public StatusException(Status status) {
        this(status, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public StatusException(Status status, fbrg fbrgVar) {
        super(Status.e(status), status.t);
        this.a = status;
        this.b = fbrgVar;
    }
}
