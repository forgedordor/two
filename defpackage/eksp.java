package defpackage;

import java.util.logging.Level;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eksp extends eksn {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eksp(ekta ektaVar) {
        super(ektaVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static eksp c(String str) {
        return new eksp(ekty.d(str));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static eksp p() {
        return new eksp(ekty.d(ekty.g().b(eksp.class)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: a(Ljava/util/logging/Level;)Lekrw; */
    @Override // defpackage.ekqs
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final eksl a(Level level) {
        boolean zM = m(level);
        ekty.n(k(), level, zM);
        return !zM ? c : new ekso(this, level);
    }
}
