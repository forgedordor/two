package defpackage;

import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class asrg {
    public final ekgb a;
    public final boolean b;
    private final Optional c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public asrg(aubq aubqVar) {
        this.a = ekgb.r(aubqVar);
        this.c = Optional.empty();
        this.b = false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v3, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0011  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final aubq a() {
        boolean z;
        if (!d()) {
            z = this.a.size() == 1;
        }
        ejwl.m(z, "Recipients descriptor is not for 1 to 1 chat");
        return (aubq) this.a.get(0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final audu b() {
        Optional optional = this.c;
        ejwl.m(optional.isPresent(), "Recipients descriptor is not for group chat");
        return (audu) optional.get();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ekgb c() {
        ejwl.m(this.c.isPresent(), "Recipients descriptor is not for group chat");
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean d() {
        return this.c.isPresent();
    }

    public asrg(audu auduVar, ekgb ekgbVar, boolean z) {
        this.a = ekgbVar;
        this.c = Optional.of(auduVar);
        this.b = z;
    }
}
