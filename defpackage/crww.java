package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;
import com.google.android.rcs.client.messaging.data.ContentType;
import java.util.UUID;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class crww extends fcyz implements fdat {
    int a;
    final /* synthetic */ ajlk b;
    final /* synthetic */ crwx c;
    final /* synthetic */ ResolvedRecipient d;
    final /* synthetic */ crwu e;
    Object f;
    private /* synthetic */ Object g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public crww(fcxy fcxyVar, ajlk ajlkVar, crwx crwxVar, ResolvedRecipient resolvedRecipient, crwu crwuVar) {
        super(2, fcxyVar);
        this.b = ajlkVar;
        this.c = crwxVar;
        this.d = resolvedRecipient;
        this.e = crwuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((crww) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0110, code lost:
    
        if (r3.b((defpackage.chfi) r0, r2, r1, null, 1, r6, r7, r8, r9, defpackage.eygb.b(r4), r13) != r12) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00d6  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object objA;
        Object objC;
        awxn awxnVar;
        Object obj2;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            ajlk ajlkVar = this.b;
            if (ajlkVar.h() == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            aoer aoerVarH = ajlkVar.h();
            aoerVarH.getClass();
            String strL = ((alqm) aoerVarH.o().get()).l();
            crwx crwxVar = this.c;
            aubq aubqVarC = ((asqx) crwxVar.c.b()).c(strL);
            awxo awxoVar = (awxo) crwxVar.d.b();
            aubqVarC.getClass();
            this.a = 1;
            objA = awxoVar.a(aubqVarC, this);
            if (objA != fcylVar) {
            }
            return fcylVar;
        }
        if (i == 1) {
            fctl.b(obj);
            objA = obj;
        } else {
            if (i != 2) {
                fctl.b(obj);
                return fctx.a;
            }
            obj2 = this.f;
            awxn awxnVar2 = (awxn) this.g;
            fctl.b(obj);
            awxnVar = awxnVar2;
            objC = obj;
            crwx crwxVar2 = this.c;
            crwu crwuVar = this.e;
            awjl awjlVar = (awjl) objC;
            int i2 = fdcj.a;
            ContentType contentType = crwxVar2.e.b(new fdbi(crwuVar.getClass())).b;
            cheq cheqVar = (cheq) crwxVar2.b.b();
            axcm axcmVarB = awxnVar.b();
            awjlVar.getClass();
            chfd chfdVar = new chfd(crwuVar, new fdbi(crwu.class), contentType);
            chfo chfoVar = new chfo(!this.b.t() ? cbqz.b : cbqz.a, crwx.a);
            fhaz fhazVarA = cqdr.a();
            fhazVarA.getClass();
            this.g = null;
            this.f = null;
            this.a = 3;
            basd basdVarA = cheqVar.a().a();
            eyfy eyfyVar = (eyfy) eyga.a.createBuilder();
            eyfyVar.getClass();
        }
        awxn awxnVar3 = (awxn) objA;
        if (awxnVar3 == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        String string = UUID.randomUUID().toString();
        string.getClass();
        chfi chfiVar = new chfi(string);
        eiju eijuVarR = this.d.r();
        eijuVarR.getClass();
        this.g = awxnVar3;
        this.f = chfiVar;
        this.a = 2;
        objC = fdxs.c(eijuVarR, this);
        if (objC != fcylVar) {
            awxnVar = awxnVar3;
            obj2 = chfiVar;
            crwx crwxVar22 = this.c;
            crwu crwuVar2 = this.e;
            awjl awjlVar2 = (awjl) objC;
            int i22 = fdcj.a;
            ContentType contentType2 = crwxVar22.e.b(new fdbi(crwuVar2.getClass())).b;
            cheq cheqVar2 = (cheq) crwxVar22.b.b();
            axcm axcmVarB2 = awxnVar.b();
            awjlVar2.getClass();
            chfd chfdVar2 = new chfd(crwuVar2, new fdbi(crwu.class), contentType2);
            chfo chfoVar2 = new chfo(!this.b.t() ? cbqz.b : cbqz.a, crwx.a);
            fhaz fhazVarA2 = cqdr.a();
            fhazVarA2.getClass();
            this.g = null;
            this.f = null;
            this.a = 3;
            basd basdVarA2 = cheqVar2.a().a();
            eyfy eyfyVar2 = (eyfy) eyga.a.createBuilder();
            eyfyVar2.getClass();
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        crww crwwVar = new crww(fcxyVar, this.b, this.c, this.d, this.e);
        crwwVar.g = obj;
        return crwwVar;
    }
}
