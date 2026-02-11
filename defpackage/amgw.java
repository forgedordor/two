package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.MessageId;
import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;
import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.BugleConversationId;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import j$.time.Instant;
import j$.util.Optional;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class amgw implements alza {
    private static final ekrg b = ekrg.c("com/google/android/apps/messaging/shared/api/messaging/message/OptimisticBugleMessageRepository");
    public final fcsu a;
    private final fdjx c;
    private final fcsu d;
    private final alza e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public amgw(fdjx fdjxVar, fcsu fcsuVar, fcsu fcsuVar2, alza alzaVar) {
        this.c = fdjxVar;
        this.d = fcsuVar;
        this.a = fcsuVar2;
        this.e = alzaVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0079, code lost:
    
        if (r10 == r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object af(amgw amgwVar, MessageId messageId, Optional optional, MessageIdType messageIdType, int i, fcxy fcxyVar) throws Throwable {
        amgt amgtVar;
        if (fcxyVar instanceof amgt) {
            amgtVar = (amgt) fcxyVar;
            int i2 = amgtVar.b;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                amgtVar.b = i2 - Integer.MIN_VALUE;
            } else {
                amgtVar = new amgt(fcxyVar);
            }
        }
        Object objC = amgtVar.a;
        fcyl fcylVar = fcyl.a;
        int i3 = amgtVar.b;
        if (i3 == 0) {
            fctl.b(objC);
            eiju eijuVarAg = ((amdx) amgwVar.e).ag(messageId);
            amgtVar.c = amgwVar;
            amgtVar.d = optional;
            amgtVar.e = messageIdType;
            amgtVar.f = i;
            amgtVar.b = 1;
            objC = fdxs.c(eijuVarAg, amgtVar);
            if (objC != fcylVar) {
            }
            return fcylVar;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
            return fctx.a;
        }
        i = amgtVar.f;
        messageIdType = amgtVar.e;
        optional = amgtVar.d;
        amgwVar = amgtVar.c;
        fctl.b(objC);
        eiju eijuVarC = ((ankg) optional.get()).c(amgwVar.g(), messageIdType, (String) objC, i);
        amgtVar.c = null;
        amgtVar.d = null;
        amgtVar.e = null;
        amgtVar.f = 0;
        amgtVar.b = 2;
        objC = fdxs.c(eijuVarC, amgtVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0079, code lost:
    
        if (r10 == r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object ag(amgw amgwVar, MessageId messageId, Optional optional, MessageIdType messageIdType, int i, fcxy fcxyVar) throws Throwable {
        amgv amgvVar;
        if (fcxyVar instanceof amgv) {
            amgvVar = (amgv) fcxyVar;
            int i2 = amgvVar.b;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                amgvVar.b = i2 - Integer.MIN_VALUE;
            } else {
                amgvVar = new amgv(fcxyVar);
            }
        }
        Object objC = amgvVar.a;
        fcyl fcylVar = fcyl.a;
        int i3 = amgvVar.b;
        if (i3 == 0) {
            fctl.b(objC);
            eiju eijuVarAg = ((amdx) amgwVar.e).ag(messageId);
            amgvVar.c = amgwVar;
            amgvVar.d = optional;
            amgvVar.e = messageIdType;
            amgvVar.f = i;
            amgvVar.b = 1;
            objC = fdxs.c(eijuVarAg, amgvVar);
            if (objC != fcylVar) {
            }
            return fcylVar;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
            return fctx.a;
        }
        i = amgvVar.f;
        messageIdType = amgvVar.e;
        optional = amgvVar.d;
        amgwVar = amgvVar.c;
        fctl.b(objC);
        eiju eijuVarD = ((ankg) optional.get()).d(amgwVar.g(), messageIdType, (String) objC, i);
        amgvVar.c = null;
        amgvVar.d = null;
        amgvVar.e = null;
        amgvVar.f = 0;
        amgvVar.b = 2;
        objC = fdxs.c(eijuVarD, amgvVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final ekgb ah(ekgb ekgbVar) {
        ekrg ekrgVar = b;
        ((ekrd) ekrgVar.h().h("com/google/android/apps/messaging/shared/api/messaging/message/OptimisticBugleMessageRepository", "applyAllMutationsOptimistically", 224, "OptimisticBugleMessageRepository.kt")).q("OMv2: Optimistically applying any pending mutations to message list.");
        ArrayList arrayList = new ArrayList(fcva.p(ekgbVar, 10));
        Iterator<E> it = ekgbVar.iterator();
        while (it.hasNext()) {
            ajlt ajltVar = (ajlt) it.next();
            ajltVar.getClass();
            ajlt amgmVar = ajltVar;
            for (anaw anawVar : ((anco) this.a.b()).a(ajltVar.b())) {
                anawVar.getClass();
                ekrd ekrdVar = (ekrd) ekrgVar.h().h("com/google/android/apps/messaging/shared/api/messaging/message/OptimisticBugleMessageRepository", "applyMessageMutationsOptimistically", 194, "OptimisticBugleMessageRepository.kt");
                MessageId messageIdB = ajltVar.b();
                anax anaxVar = anawVar.b;
                ekrdVar.D("OMv2: Applying %s optimistically to message %s.", anaxVar, messageIdB);
                boolean z = true;
                if (anaxVar != anax.a && anaxVar != anax.b) {
                    z = false;
                }
                amgmVar = new amgm(ajltVar, z, anawVar);
            }
            arrayList.add(amgmVar);
        }
        ekgb ekgbVarN = ekgb.n(arrayList);
        ekgbVarN.getClass();
        return ekgbVarN;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void ak(MessageId messageId, anax anaxVar, fdap fdapVar) {
        anco ancoVar = (anco) this.a.b();
        BugleConversationId bugleConversationIdU = U();
        bugleConversationIdU.getClass();
        auvw.k(this.c, null, null, new amgr(fdapVar, this, messageId, ancoVar.e(bugleConversationIdU, messageId, anaxVar), null), 3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ Object b(amgw amgwVar, int i, fcxy fcxyVar) throws Throwable {
        amgo amgoVar;
        if (fcxyVar instanceof amgo) {
            amgoVar = (amgo) fcxyVar;
            int i2 = amgoVar.b;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                amgoVar.b = i2 - Integer.MIN_VALUE;
            } else {
                amgoVar = new amgo(fcxyVar);
            }
        }
        Object objC = amgoVar.a;
        fcyl fcylVar = fcyl.a;
        int i3 = amgoVar.b;
        if (i3 == 0) {
            fctl.b(objC);
            eiju eijuVarN = amgwVar.e.N(i);
            amgoVar.c = amgwVar;
            amgoVar.b = 1;
            objC = fdxs.c(eijuVarN, amgoVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            amgwVar = amgoVar.c;
            fctl.b(objC);
        }
        ekgb ekgbVar = (ekgb) objC;
        ekgbVar.getClass();
        return amgwVar.ah(ekgbVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ Object c(amgw amgwVar, int i, fcxy fcxyVar) throws Throwable {
        amgq amgqVar;
        if (fcxyVar instanceof amgq) {
            amgqVar = (amgq) fcxyVar;
            int i2 = amgqVar.b;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                amgqVar.b = i2 - Integer.MIN_VALUE;
            } else {
                amgqVar = new amgq(fcxyVar);
            }
        }
        Object objC = amgqVar.a;
        fcyl fcylVar = fcyl.a;
        int i3 = amgqVar.b;
        if (i3 == 0) {
            fctl.b(objC);
            eiju eijuVarO = amgwVar.e.O(i);
            amgqVar.c = amgwVar;
            amgqVar.b = 1;
            objC = fdxs.c(eijuVarO, amgqVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            amgwVar = amgqVar.c;
            fctl.b(objC);
        }
        ekgb ekgbVar = (ekgb) objC;
        ekgbVar.getClass();
        return amgwVar.ah(ekgbVar);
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
        return auvw.b(new amgn(this), this.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajmh
    public final eiju O(int i) {
        return auvw.b(new amgp(this, i), this.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajmh
    public final eiju P() {
        return this.e.P();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajmh
    public final void Q(MessageId messageId, int i) throws IOException {
        Throwable th;
        eieu eieuVarH = eiiy.h("MessageRepository#starMessage");
        try {
            MessageIdType messageIdTypeAf = amdx.af(messageId);
            messageIdTypeAf.getClass();
            Optional optional = (Optional) this.d.b();
            if (!optional.isEmpty()) {
                try {
                    ak(messageId, anax.a, new amgs(this, messageId, optional, messageIdTypeAf, i));
                    fczl.a(eieuVarH, null);
                    return;
                } catch (Throwable th2) {
                    th = th2;
                    th = th;
                    throw th;
                }
            }
            try {
                ((ekrd) b.j().h("com/google/android/apps/messaging/shared/api/messaging/message/OptimisticBugleMessageRepository", "starMessage", 72, "OptimisticBugleMessageRepository.kt")).q("starMessage called when message starring not available");
                fczl.a(eieuVarH, null);
            } catch (Throwable th3) {
                th = th3;
                try {
                    throw th;
                } catch (Throwable th4) {
                    fczl.a(eieuVarH, th);
                    throw th4;
                }
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajmh
    public final void R(MessageId messageId, int i) throws IOException {
        Throwable th;
        eieu eieuVarH = eiiy.h("MessageRepository#starMessage");
        try {
            MessageIdType messageIdTypeAf = amdx.af(messageId);
            messageIdTypeAf.getClass();
            Optional optional = (Optional) this.d.b();
            if (!optional.isEmpty()) {
                try {
                    ak(messageId, anax.b, new amgu(this, messageId, optional, messageIdTypeAf, i));
                    fczl.a(eieuVarH, null);
                    return;
                } catch (Throwable th2) {
                    th = th2;
                    th = th;
                    throw th;
                }
            }
            try {
                ((ekrd) b.j().h("com/google/android/apps/messaging/shared/api/messaging/message/OptimisticBugleMessageRepository", "unstarMessage", 94, "OptimisticBugleMessageRepository.kt")).q("unstarMessage called when message starring not available");
                fczl.a(eieuVarH, null);
            } catch (Throwable th3) {
                th = th3;
                try {
                    throw th;
                } catch (Throwable th4) {
                    fczl.a(eieuVarH, th);
                    throw th4;
                }
            }
        } catch (Throwable th5) {
            th = th5;
        }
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
    @Override // defpackage.alza
    public final BugleConversationId U() {
        return ((amdx) this.e).k;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.alza
    public final eiju V(String str) {
        return this.e.V(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.alza
    public final eiju W(MessageId messageId) {
        return this.e.W(messageId);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.alza
    public final eiju X(ckwl ckwlVar) {
        return this.e.X(ckwlVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.alza
    public final eiju Y(Instant instant) {
        return this.e.Y(instant);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.alza
    public final eiju Z(int i) {
        return this.e.Z(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajmh
    public final ajlu a() {
        return this.e.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.alza
    public final eiju aa(aoff aoffVar) {
        return this.e.aa(aoffVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.alza
    public final void ab() {
        this.e.ab();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.alza
    public final eiju ac(aoer aoerVar, amvr amvrVar, basd basdVar, Instant instant, MessageId messageId) {
        return this.e.ac(aoerVar, amvrVar, basdVar, instant, messageId);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ancc
    public final ajly ad(MessageId messageId, Instant instant) {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ancc
    public final andp ae() {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ancc
    public final eiju ai(int i, int i2) {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ancc
    public final Instant aj(MessageId messageId) {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ankf
    public final void al(ajlx ajlxVar) {
        this.e.al(ajlxVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ancc
    public final void am() {
        this.e.am();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ancc, java.lang.AutoCloseable
    public final void close() {
        this.e.close();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajmh
    public final ajlw d() {
        return this.e.d();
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
        return ((amdx) this.e).k;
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
        return this.e.y();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajmh
    public final eiju z() {
        return this.e.z();
    }
}
