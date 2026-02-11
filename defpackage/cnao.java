package defpackage;

import java.net.URI;

/* compiled from: PG */
/* loaded from: classes8.dex */
final class cnao {
    private final cnhz a;
    private final eosc b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cnao(cnhz cnhzVar, eosc eoscVar) {
        this.a = cnhzVar;
        this.b = eoscVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final eiju a(final audu auduVar) {
        return this.a.b(auduVar.c).h(new ejvr() { // from class: cnan
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                ezol ezolVar = (ezol) obj;
                eqdc eqdcVar = new eqdc();
                aubq aubqVar = auduVar.d;
                if (aubqVar == null) {
                    aubqVar = aubq.a;
                }
                eqdcVar.b(URI.create(aubqVar.d));
                eqdcVar.c(ezolVar);
                return eqdcVar.a();
            }
        }, this.b);
    }
}
