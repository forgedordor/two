package defpackage;

import j$.lang.Iterable$EL;
import j$.util.function.Consumer$CC;
import java.util.UUID;
import java.util.function.Consumer;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class eidu extends eibd implements eicp {
    static final eicn a = new eico();
    public static final /* synthetic */ int c = 0;
    public final boolean b;
    private final Exception d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eidu(UUID uuid, String str, Exception exc, boolean z, eifi eifiVar) {
        super("<missing root>", uuid, str, eifiVar);
        this.d = exc;
        this.b = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static eidu m(eifi eifiVar) {
        UUID uuidB = eidg.a.b();
        String strHo = eibd.ho(uuidB);
        if (!eifo.a()) {
            t();
            return new eidu(uuidB, strHo, a, false, eifiVar);
        }
        eicn eicnVar = new eicn();
        t();
        return new eidu(uuidB, strHo, eicnVar, eidc.u(eicnVar), eifiVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void t() {
        ekhx ekhxVarL = eidc.l();
        if (ekhxVarL.isEmpty()) {
            return;
        }
        Iterable$EL.forEach(ekhxVarL, new Consumer() { // from class: eidt
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Consumer
            /* renamed from: accept */
            public final void z(Object obj) {
                int i = eidu.c;
                ((eigv) obj).a();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eicp
    public final Exception c() {
        return this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eicp
    public final boolean h() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eicp
    public final eifn i(String str, eiez eiezVar, boolean z, eifi eifiVar) {
        if (z) {
            eidc.y();
        }
        return new eidw(str, this, eiezVar, z, eifiVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eifn
    public final eiev j(eiew eiewVar) {
        return eiev.d(2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eifn
    public final eiez k() {
        return eiey.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eifn
    public final long l() {
        return -1L;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eifn
    public final eiez n() {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eifn
    public final boolean r() {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eifn
    public final eifn s(String str, eiez eiezVar, eifi eifiVar) {
        eidc.y();
        return i(str, eiezVar, true, eifiVar);
    }

    @Override // defpackage.eifn
    public final void u() {
    }

    @Override // defpackage.eifn
    public final void o(int i) {
    }

    @Override // defpackage.eifn
    public final void q(boolean z) {
    }

    @Override // defpackage.eifn
    public final void p(eiew eiewVar, Object obj) {
    }
}
