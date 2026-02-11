package defpackage;

import java.util.UUID;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class mzs extends Exception {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public mzs(UUID uuid) {
        super("Media does not support uuid: ".concat(uuid.toString()));
    }
}
