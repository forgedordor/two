package defpackage;

import android.net.Uri;
import com.google.android.apps.messaging.shared.api.messaging.MessageId;
import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;
import com.google.android.apps.messaging.shared.api.messaging.message.BugleMessageId;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.PartsTable;
import java.util.concurrent.Callable;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class anfw implements anfy, ajmh {
    public final fdjx a;
    public final cqmz b;
    private final fdjx c;
    private final fcsu d;
    private final ajmh e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public anfw(fdjx fdjxVar, fdjx fdjxVar2, fcsu fcsuVar, cqmz cqmzVar, ajmh ajmhVar) {
        this.a = fdjxVar;
        this.c = fdjxVar2;
        this.d = fcsuVar;
        this.b = cqmzVar;
        this.e = ajmhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final long V(amuy amuyVar) {
        if (amuyVar instanceof amua) {
            throw null;
        }
        if (amuyVar instanceof amuf) {
            return ((amuf) amuyVar).d;
        }
        throw new fctg();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final Uri W(amuy amuyVar) {
        if (amuyVar instanceof amuf) {
            return ((amte) ((amuf) amuyVar).c).d;
        }
        if (!(amuyVar instanceof amua)) {
            throw new fctg();
        }
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajmh
    public final eiju A(MessageId messageId) {
        return this.e.A(messageId);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajmh
    public final eiju B(MessageId messageId) {
        return this.e.B(messageId);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajmh
    public final eiju C(MessageId messageId, String str, fhaz fhazVar) {
        return this.e.C(messageId, str, fhazVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajmh
    public final eiju D(MessageId messageId) {
        return this.e.D(messageId);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajmh
    public final eiju E(MessageId messageId) {
        return this.e.E(messageId);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajmh
    public final eiju F(MessageId messageId) {
        return this.e.F(messageId);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajmh
    public final eiju G(ajmy ajmyVar) {
        return this.e.G(ajmyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajmh
    public final eiju H(MessageId messageId) {
        return this.e.H(messageId);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajmh
    public final eiju I(MessageId messageId, amvx amvxVar) {
        return this.e.I(messageId, amvxVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajmh
    public final void J(MessageId messageId) {
        this.e.J(messageId);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajmh
    public final void K(MessageId messageId, int i) {
        this.e.K(messageId, i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajmh
    public final void L(ajlt ajltVar, int i) {
        this.e.L(ajltVar, i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajmh
    public final eiju M(MessageId messageId, anhj anhjVar, ckmn ckmnVar, fhaz fhazVar, angn angnVar) {
        return this.e.M(messageId, anhjVar, ckmnVar, fhazVar, angnVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajmh
    public final eiju N(int i) {
        return this.e.N(5);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajmh
    public final eiju O(int i) {
        return this.e.O(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajmh
    public final eiju P() {
        return this.e.P();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajmh
    public final void Q(MessageId messageId, int i) {
        this.e.Q(messageId, i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajmh
    public final void R(MessageId messageId, int i) {
        this.e.R(messageId, i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajmh
    public final void S() {
        this.e.S();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajmh
    public final eiju T(MessageId messageId) {
        return this.e.T(messageId);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.anfy
    public final void U(ConversationId conversationId, MessageId messageId, amuy amuyVar) {
        if (!(messageId instanceof BugleMessageId)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        Uri uriW = W(amuyVar);
        if (uriW == null) {
            return;
        }
        boolean z = amuyVar instanceof amuf;
        long jLongValue = amuyVar.a().longValue();
        if (!z) {
            if (!(amuyVar instanceof amua)) {
                throw new fctg();
            }
            throw null;
        }
        amvy amvyVar = ((amuf) amuyVar).c;
        bxoz bxozVar = (bxoz) this.d.b();
        if (((bxph) bxozVar.a).c.a.containsKey(Uri.parse(uriW.toString()))) {
            return;
        }
        auvw.k(this.c, null, null, new anfv(bxozVar, conversationId, this, messageId, amuyVar, ((amte) amvyVar).a, uriW, jLongValue, null), 3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajmh
    public final ajlu a() {
        return this.e.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.anfy
    public final void b(amuy amuyVar) {
        Uri uriW = W(amuyVar);
        if (uriW == null) {
            return;
        }
        bxoz bxozVar = (bxoz) this.d.b();
        final long jV = V(amuyVar);
        final bxph bxphVar = (bxph) bxozVar.a;
        auvh.h(eijx.g(new Callable() { // from class: bxpb
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                final long j = jV;
                return (Boolean) bxphVar.d.c("RichCardMessagePartMediaDownloadHandler#onStart", new ejxr() { // from class: bxpa
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejxr
                    public final Object get() {
                        String[] strArr = PartsTable.a;
                        bsjh bsjhVar = new bsjh();
                        bsjhVar.x(bvdy.USER_CANCELED);
                        return Boolean.valueOf(bsjhVar.c(String.valueOf(j)));
                    }
                });
            }
        }, bxphVar.b));
        bxphVar.a(uriW);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.anfy
    public final void c(amuy amuyVar) {
        if (amuyVar instanceof amuf) {
            auvw.k(this.c, null, null, new anfu(this, ((amte) ((amuf) amuyVar).c).b, amuyVar, null), 3);
        } else {
            if (!(amuyVar instanceof amua)) {
                throw new fctg();
            }
            throw null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.AutoCloseable
    public final void close() throws Exception {
        this.e.close();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajmh
    public final ajlw d() {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajmh
    public final ajma e() {
        return this.e.e();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajmh
    public final ajmp f() {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajmh
    public final ConversationId g() {
        return this.e.g();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajmh
    public final anpj h() {
        return this.e.h();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajmh
    public final anpj i(MessageId messageId) {
        return this.e.i(messageId);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajmh
    public final anpj j() {
        return this.e.j();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajmh
    public final anpj k() {
        return this.e.k();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajmh
    public final cquc l(ajmg ajmgVar) {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajmh
    public final /* synthetic */ eiju m(MessageId messageId, ekgb ekgbVar) {
        return ajmd.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajmh
    public final eiju n(MessageId messageId, anhj anhjVar, ckmn ckmnVar, fhaz fhazVar) {
        return this.e.n(messageId, anhjVar, ckmnVar, fhazVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajmh
    public final eiju o(MessageId messageId) {
        return this.e.o(messageId);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajmh
    public final eiju p(ekgb ekgbVar) {
        return this.e.p(ekgbVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajmh
    public final eiju q() {
        return this.e.q();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajmh
    public final eiju r(ekgb ekgbVar) {
        return this.e.r(ekgbVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajmh
    public final eiju s(ekgb ekgbVar, cdyt cdytVar) {
        return this.e.s(ekgbVar, cdytVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajmh
    public final eiju t(ekgb ekgbVar) {
        return this.e.t(ekgbVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajmh
    public final eiju u() {
        return this.e.u();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajmh
    public final eiju v(MessageId messageId) {
        return this.e.v(messageId);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajmh
    public final eiju w() {
        return this.e.w();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajmh
    public final eiju x() {
        return this.e.x();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajmh
    public final eiju y() {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajmh
    public final eiju z() {
        return this.e.z();
    }
}
