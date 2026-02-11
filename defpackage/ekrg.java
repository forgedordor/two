package defpackage;

import java.util.logging.Level;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ekrg extends ekqs {
    private static final ekrf a = new ekrf();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ekrg(ekta ektaVar) {
        super(ektaVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public static ekrg c(String str) {
        ekwr.a(!str.isEmpty(), "injected class name is empty");
        return new ekrg(ekty.d(str.replace('/', '.')));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: a(Ljava/util/logging/Level;)Lekrw; */
    @Override // defpackage.ekqs
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final ekrd a(Level level) {
        boolean zM = m(level);
        ekty.n(k(), level, zM);
        return !zM ? a : new ekre(this, level);
    }
}
