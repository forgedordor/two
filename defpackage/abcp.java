package defpackage;

import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class abcp {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static Optional a(Optional optional) {
        return optional.isPresent() ? Optional.of(optional.get()) : Optional.empty();
    }
}
