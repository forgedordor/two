package defpackage;

import java.io.IOException;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class ffep extends IOException {
    static final feyr a = new feyr() { // from class: ffeo
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.feyr
        public final fezh a(ffba ffbaVar) {
            return ffep.a(ffbaVar);
        }
    };

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ffep(Throwable th) {
        super(th);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static /* synthetic */ fezh a(ffba ffbaVar) throws ffep {
        try {
            return ffbaVar.b(ffbaVar.c);
        } catch (Error | RuntimeException e) {
            throw new ffep(e);
        }
    }
}
