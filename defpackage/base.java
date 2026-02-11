package defpackage;

import java.util.UUID;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class base {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String a(UUID uuid) {
        if (uuid.toString().isEmpty()) {
            return null;
        }
        return uuid.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static UUID b() {
        return UUID.nameUUIDFromBytes(new byte[0]);
    }
}
