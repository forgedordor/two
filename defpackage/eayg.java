package defpackage;

import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class eayg {
    private final Optional a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eayg(Optional optional) {
        this.a = optional;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static eayg a(long j) {
        ebav ebavVar = (ebav) ebaw.a.createBuilder();
        ebavVar.copyOnWrite();
        ebaw ebawVar = (ebaw) ebavVar.instance;
        ebawVar.b = 1;
        ebawVar.c = Long.valueOf(j);
        return new eayg(Optional.of((ebaw) ebavVar.build()));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static eayg b() {
        return new eayg(Optional.empty());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ebaw c() {
        return (ebaw) this.a.get();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean d() {
        return this.a.isEmpty();
    }
}
