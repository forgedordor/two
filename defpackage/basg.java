package defpackage;

import j$.util.Optional;
import java.util.UUID;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class basg {
    public static final Optional a = Optional.empty();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static Optional a(String str) {
        return str == null ? a : Optional.of(UUID.fromString(str));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String b(Optional optional) {
        if (optional == null || optional.isEmpty()) {
            return null;
        }
        return ((UUID) optional.get()).toString();
    }
}
