package defpackage;

import android.content.Context;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.shared.api.messaging.Conversation;
import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;
import com.google.android.apps.messaging.shared.api.messaging.recipient.Recipient;
import java.io.IOException;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class afqm implements afpv {
    public static final eksp a = eksp.c("BugleMultiShare");
    public final fdjx b;
    public final fdjx c;
    public final envd d;
    public final Context e;
    public final eigp f;
    public final ynm g;
    public final afps h;
    public final afmz i;
    public final ajln j;
    public final anty k;
    public final fcsu l;
    public final wms m;
    public final afpo n;
    public final fcsu o;
    public final dzuc p;
    public final fcsu q;
    public final feav r;
    public final cujd s;
    private final fcsu t;
    private final fcsu u;
    private final fcsu v;
    private final fcsu w;
    private final fdvc x;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public afqm(fdjx fdjxVar, fdjx fdjxVar2, envd envdVar, Context context, eigp eigpVar, ynm ynmVar, afps afpsVar, afmz afmzVar, ajln ajlnVar, anty antyVar, cqdr cqdrVar, fcsu fcsuVar, wms wmsVar, afpo afpoVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, cujd cujdVar, fcsu fcsuVar5, dzuc dzucVar, final aqhb aqhbVar, fcsu fcsuVar6, fcsu fcsuVar7) {
        fdjxVar.getClass();
        fdjxVar2.getClass();
        envdVar.getClass();
        context.getClass();
        eigpVar.getClass();
        ynmVar.getClass();
        afpsVar.getClass();
        afmzVar.getClass();
        ajlnVar.getClass();
        antyVar.getClass();
        cqdrVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        cujdVar.getClass();
        fcsuVar5.getClass();
        dzucVar.getClass();
        fcsuVar6.getClass();
        fcsuVar7.getClass();
        this.b = fdjxVar;
        this.c = fdjxVar2;
        this.d = envdVar;
        this.e = context;
        this.f = eigpVar;
        this.g = ynmVar;
        this.h = afpsVar;
        this.i = afmzVar;
        this.j = ajlnVar;
        this.k = antyVar;
        this.l = fcsuVar;
        this.m = wmsVar;
        this.n = afpoVar;
        this.o = fcsuVar2;
        this.t = fcsuVar3;
        this.u = fcsuVar4;
        this.s = cujdVar;
        this.v = fcsuVar5;
        this.p = dzucVar;
        this.w = fcsuVar6;
        this.q = fcsuVar7;
        this.r = new feaz();
        this.x = auyf.c(afpsVar.a(), fdjxVar, new fdap() { // from class: afpz
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                final afpr afprVar = (afpr) obj;
                afprVar.getClass();
                boolean z = afprVar instanceof afpq;
                aqhb aqhbVar2 = aqhbVar;
                if (z) {
                    final afqm afqmVar = this;
                    return new djew(djrr.dA, new fdae() { // from class: afpx
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
                        @Override // defpackage.fdae
                        public final Object invoke() throws IOException {
                            vvw vvwVar = ((afpq) afprVar).a;
                            afqm afqmVar2 = afqmVar;
                            eieh eiehVarA = afqmVar2.f.a("MultiShare SendButtonUiAdapterImpl#onSend");
                            try {
                                if (afqmVar2.r.c()) {
                                    try {
                                        dzub dzubVarD = afqmVar2.p.d();
                                        afqmVar2.g.c();
                                        auvw.k(afqmVar2.b, null, null, new afqg(afqmVar2, auvw.k(afqmVar2.c, null, null, new afqk(afqmVar2, dzubVarD, cqdr.a(), vvwVar, null), 3), null), 3);
                                    } catch (Throwable th) {
                                        afqmVar2.r.d();
                                        throw th;
                                    }
                                } else {
                                    ((eksl) afqm.a.e()).q("Failed to acquire send mutex");
                                }
                                fczl.a(eiehVarA, null);
                                return fctx.a;
                            } finally {
                            }
                        }
                    }, (fdae) null, (String) null, true, new djev(aqhbVar2.a(), 1), 28);
                }
                if (!(afprVar instanceof afpp)) {
                    throw new fctg();
                }
                return new djew(djrr.dA, new fdae() { // from class: afpy
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        eksp ekspVar = afqm.a;
                        return fctx.a;
                    }
                }, (fdae) null, ((afpp) afprVar).a, false, new djev(aqhbVar2.a(), 1), 20);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.afpv
    public final fdvc a() {
        return this.x;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Recipient recipient, fcxy fcxyVar) throws Throwable {
        afqf afqfVar;
        if (fcxyVar instanceof afqf) {
            afqfVar = (afqf) fcxyVar;
            int i = afqfVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                afqfVar.c = i - Integer.MIN_VALUE;
            } else {
                afqfVar = new afqf(this, fcxyVar);
            }
        }
        Object objC = afqfVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = afqfVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarM = this.j.m(ekgb.r(recipient), null);
            eijuVarM.getClass();
            fdkf fdkfVarE = auvw.e(eijuVarM);
            afqfVar.c = 1;
            objC = fdkfVarE.c(afqfVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        objC.getClass();
        return objC;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:65:0x01d2 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:84:0x0158 */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0220, code lost:
    
        if (r0.a(r15, r4, r2) != r3) goto L79;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0124 A[Catch: ajlf -> 0x00af, TryCatch #1 {ajlf -> 0x00af, blocks: (B:24:0x0069, B:33:0x00a9, B:46:0x0100, B:48:0x011b, B:52:0x0124, B:54:0x012b), top: B:83:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r11v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v18, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v3, types: [afpw] */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Conversation conversation, vvw vvwVar, fhaz fhazVar, fcxy fcxyVar) throws Throwable {
        afql afqlVar;
        vvw vvwVar2;
        Conversation conversation2;
        ?? r5;
        vvw vvwVar3;
        fhaz fhazVar2;
        amie amieVar;
        vvw vvwVar4;
        Conversation conversation3;
        final String str;
        Object objA;
        ajlu ajluVar;
        afpw afpwVar;
        fhaz fhazVar3;
        ajna ajnaVar;
        vup vupVar;
        ajlw ajlwVar;
        amie amieVar2;
        amie amieVar3;
        Conversation conversation4;
        eiju eijuVarB;
        vup vupVar2;
        if (fcxyVar instanceof afql) {
            afqlVar = (afql) fcxyVar;
            int i = afqlVar.i;
            if ((i & Integer.MIN_VALUE) != 0) {
                afqlVar.i = i - Integer.MIN_VALUE;
            } else {
                afqlVar = new afql(this, fcxyVar);
            }
        }
        Object objC = afqlVar.g;
        fcyl fcylVar = fcyl.a;
        int i2 = afqlVar.i;
        try {
        } catch (ajlf e) {
            e = e;
            vvwVar2 = 1;
        }
        if (i2 == 0) {
            fctl.b(objC);
            eksl ekslVar = (eksl) a.e();
            ekslVar.X(cqnc.r, conversation.d().b());
            ekslVar.q("Send message");
            try {
                amie amieVarA = ((amif) this.t.b()).a();
                cmfo cmfoVar = (cmfo) this.w.b();
                r5 = conversation;
                try {
                    afqlVar.a = r5;
                    vvwVar3 = vvwVar;
                    try {
                        afqlVar.j = vvwVar3;
                        fhazVar2 = fhazVar;
                        afqlVar.b = fhazVar2;
                        afqlVar.c = amieVarA;
                        afqlVar.i = 1;
                        Object objC2 = cmfoVar.c(afqlVar);
                        if (objC2 != fcylVar) {
                            amieVar = amieVarA;
                            objC = objC2;
                            vvwVar4 = vvwVar3;
                            conversation3 = r5;
                            cqsz cqszVar = (cqsz) objC;
                            vup vupVar3 = new vup(cqszVar.e, cqszVar.c, cqszVar.d);
                            ajlu ajluVarA = conversation3.a();
                            ajlw ajlwVarB = conversation3.b();
                            ajna ajnaVar2 = ajna.BEST_AVAILABLE;
                            str = vvwVar4.a;
                            if (str != null) {
                                str = null;
                                if (str == null) {
                                }
                                afqlVar.a = conversation3;
                                afqlVar.j = vvwVar4;
                                afqlVar.b = fhazVar2;
                                afqlVar.c = amieVar;
                                afqlVar.d = vupVar3;
                                afqlVar.e = ajlwVarB;
                                afqlVar.f = ajluVarA;
                                afqlVar.k = ajnaVar2;
                                afqlVar.l = afpwVar;
                                afqlVar.i = 2;
                                objA = fdjy.a(new afqb(vvwVar4, this, null), afqlVar);
                                if (objA != fcylVar) {
                                }
                            }
                        }
                    } catch (ajlf e2) {
                        e = e2;
                        vvwVar2 = vvwVar3;
                        conversation2 = r5;
                        ((eksl) ((eksl) a.j()).g(e)).q("Failed to send message from sharing.");
                        cujd cujdVar = this.s;
                        String string = this.e.getString(R.string.failed_to_send_messages);
                        string.getClass();
                        cujdVar.a(string);
                        afpi afpiVar = (afpi) this.v.b();
                        ConversationId conversationIdD = conversation2.d();
                        afqlVar.a = null;
                        afqlVar.j = null;
                        afqlVar.b = null;
                        afqlVar.c = null;
                        afqlVar.d = null;
                        afqlVar.e = null;
                        afqlVar.f = null;
                        afqlVar.k = null;
                        afqlVar.l = null;
                        afqlVar.i = 5;
                    }
                } catch (ajlf e3) {
                    e = e3;
                    vvwVar3 = vvwVar;
                    vvwVar2 = vvwVar3;
                    conversation2 = r5;
                    ((eksl) ((eksl) a.j()).g(e)).q("Failed to send message from sharing.");
                    cujd cujdVar2 = this.s;
                    String string2 = this.e.getString(R.string.failed_to_send_messages);
                    string2.getClass();
                    cujdVar2.a(string2);
                    afpi afpiVar2 = (afpi) this.v.b();
                    ConversationId conversationIdD2 = conversation2.d();
                    afqlVar.a = null;
                    afqlVar.j = null;
                    afqlVar.b = null;
                    afqlVar.c = null;
                    afqlVar.d = null;
                    afqlVar.e = null;
                    afqlVar.f = null;
                    afqlVar.k = null;
                    afqlVar.l = null;
                    afqlVar.i = 5;
                }
            } catch (ajlf e4) {
                e = e4;
                r5 = conversation;
            }
            return fcylVar;
        }
        if (i2 == 1) {
            amie amieVar4 = (amie) afqlVar.c;
            fhaz fhazVar4 = (fhaz) afqlVar.b;
            vvwVar4 = afqlVar.j;
            ?? r11 = afqlVar.a;
            fctl.b(objC);
            amieVar = amieVar4;
            fhazVar2 = fhazVar4;
            conversation3 = r11;
            cqsz cqszVar2 = (cqsz) objC;
            vup vupVar32 = new vup(cqszVar2.e, cqszVar2.c, cqszVar2.d);
            ajlu ajluVarA2 = conversation3.a();
            ajlw ajlwVarB2 = conversation3.b();
            ajna ajnaVar22 = ajna.BEST_AVAILABLE;
            str = vvwVar4.a;
            if (str != null || str.length() <= 0) {
                str = null;
            }
            afpw afpwVar2 = str == null ? new amwf() { // from class: afpw
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.amwf
                public final /* synthetic */ ekgb a() {
                    int i3 = ekgb.d;
                    return ekoe.a;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.amwf, defpackage.amvr
                public final /* synthetic */ String b() {
                    return "text/plain";
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.amwf
                public final String c() {
                    eksp ekspVar = afqm.a;
                    return str;
                }
            } : null;
            afqlVar.a = conversation3;
            afqlVar.j = vvwVar4;
            afqlVar.b = fhazVar2;
            afqlVar.c = amieVar;
            afqlVar.d = vupVar32;
            afqlVar.e = ajlwVarB2;
            afqlVar.f = ajluVarA2;
            afqlVar.k = ajnaVar22;
            afqlVar.l = afpwVar2;
            afqlVar.i = 2;
            objA = fdjy.a(new afqb(vvwVar4, this, null), afqlVar);
            if (objA != fcylVar) {
                ajluVar = ajluVarA2;
                afpwVar = afpwVar2;
                objC = objA;
                vvwVar2 = vvwVar4;
                fhazVar3 = fhazVar2;
                ajnaVar = ajnaVar22;
                vupVar = vupVar32;
                ajlwVar = ajlwVarB2;
                conversation2 = conversation3;
                amieVar2 = amieVar;
                eiju eijuVarK = ajluVar.k(ajnaVar, afpwVar, (ekgb) objC, null, null, amieVar2, elny.MULTI_SHARE_SEND, fhazVar3, null);
                eijuVarK.getClass();
                afqlVar.a = conversation2;
                afqlVar.j = vvwVar2;
                afqlVar.b = amieVar2;
                afqlVar.c = vupVar;
                afqlVar.d = ajlwVar;
                afqlVar.e = null;
                afqlVar.f = null;
                afqlVar.k = null;
                afqlVar.l = null;
                afqlVar.i = 3;
                objC = fdxs.c(eijuVarK, afqlVar);
                if (objC != fcylVar) {
                }
            }
            return fcylVar;
        }
        if (i2 == 2) {
            afpw afpwVar3 = afqlVar.l;
            ajna ajnaVar3 = afqlVar.k;
            ?? r9 = afqlVar.f;
            ?? r112 = afqlVar.e;
            vupVar = (vup) afqlVar.d;
            amieVar = (amie) afqlVar.c;
            fhaz fhazVar5 = (fhaz) afqlVar.b;
            vvwVar2 = afqlVar.j;
            r5 = afqlVar.a;
            try {
                fctl.b(objC);
                afpwVar = afpwVar3;
                ajnaVar = ajnaVar3;
                ajluVar = r9;
                ajlwVar = r112;
                fhazVar3 = fhazVar5;
                conversation2 = r5;
                amieVar2 = amieVar;
            } catch (ajlf e5) {
                e = e5;
                conversation2 = r5;
                ((eksl) ((eksl) a.j()).g(e)).q("Failed to send message from sharing.");
                cujd cujdVar22 = this.s;
                String string22 = this.e.getString(R.string.failed_to_send_messages);
                string22.getClass();
                cujdVar22.a(string22);
                afpi afpiVar22 = (afpi) this.v.b();
                ConversationId conversationIdD22 = conversation2.d();
                afqlVar.a = null;
                afqlVar.j = null;
                afqlVar.b = null;
                afqlVar.c = null;
                afqlVar.d = null;
                afqlVar.e = null;
                afqlVar.f = null;
                afqlVar.k = null;
                afqlVar.l = null;
                afqlVar.i = 5;
            }
            try {
                eiju eijuVarK2 = ajluVar.k(ajnaVar, afpwVar, (ekgb) objC, null, null, amieVar2, elny.MULTI_SHARE_SEND, fhazVar3, null);
                eijuVarK2.getClass();
                afqlVar.a = conversation2;
                afqlVar.j = vvwVar2;
                afqlVar.b = amieVar2;
                afqlVar.c = vupVar;
                afqlVar.d = ajlwVar;
                afqlVar.e = null;
                afqlVar.f = null;
                afqlVar.k = null;
                afqlVar.l = null;
                afqlVar.i = 3;
                objC = fdxs.c(eijuVarK2, afqlVar);
                if (objC != fcylVar) {
                    amieVar3 = amieVar2;
                    conversation4 = conversation2;
                    eijuVarB = ajlwVar.b((ajlx) objC);
                    eijuVarB.getClass();
                    afqlVar.a = conversation4;
                    afqlVar.j = vvwVar2;
                    afqlVar.b = amieVar3;
                    afqlVar.c = vupVar;
                    afqlVar.d = null;
                    afqlVar.i = 4;
                    if (fdxs.c(eijuVarB, afqlVar) != fcylVar) {
                    }
                }
            } catch (ajlf e6) {
                e = e6;
                ((eksl) ((eksl) a.j()).g(e)).q("Failed to send message from sharing.");
                cujd cujdVar222 = this.s;
                String string222 = this.e.getString(R.string.failed_to_send_messages);
                string222.getClass();
                cujdVar222.a(string222);
                afpi afpiVar222 = (afpi) this.v.b();
                ConversationId conversationIdD222 = conversation2.d();
                afqlVar.a = null;
                afqlVar.j = null;
                afqlVar.b = null;
                afqlVar.c = null;
                afqlVar.d = null;
                afqlVar.e = null;
                afqlVar.f = null;
                afqlVar.k = null;
                afqlVar.l = null;
                afqlVar.i = 5;
            }
            return fcylVar;
        }
        if (i2 == 3) {
            ajlwVar = (ajlw) afqlVar.d;
            vup vupVar4 = (vup) afqlVar.c;
            amie amieVar5 = (amie) afqlVar.b;
            vvw vvwVar5 = afqlVar.j;
            ?? r113 = afqlVar.a;
            fctl.b(objC);
            vupVar = vupVar4;
            amieVar3 = amieVar5;
            vvwVar2 = vvwVar5;
            conversation4 = r113;
            eijuVarB = ajlwVar.b((ajlx) objC);
            eijuVarB.getClass();
            afqlVar.a = conversation4;
            afqlVar.j = vvwVar2;
            afqlVar.b = amieVar3;
            afqlVar.c = vupVar;
            afqlVar.d = null;
            afqlVar.i = 4;
            if (fdxs.c(eijuVarB, afqlVar) != fcylVar) {
                vupVar2 = vupVar;
                conversation2 = conversation4;
                vvh vvhVar = (vvh) this.u.b();
                fcvp fcvpVar = fcvp.a;
                vvhVar.g(new vvg(vvwVar2, null, fcvpVar, fcvpVar), amieVar3, vupVar2);
                eksl ekslVar2 = (eksl) a.e();
                ekslVar2.X(cqnc.r, conversation2.d().b());
                ekslVar2.q("Finish sending message");
            }
            return fcylVar;
        }
        if (i2 == 4) {
            vupVar2 = (vup) afqlVar.c;
            amieVar3 = (amie) afqlVar.b;
            vvw vvwVar6 = afqlVar.j;
            ?? r8 = afqlVar.a;
            try {
                fctl.b(objC);
                vvwVar2 = vvwVar6;
                conversation2 = r8;
                vvh vvhVar2 = (vvh) this.u.b();
                fcvp fcvpVar2 = fcvp.a;
                vvhVar2.g(new vvg(vvwVar2, null, fcvpVar2, fcvpVar2), amieVar3, vupVar2);
                eksl ekslVar22 = (eksl) a.e();
                ekslVar22.X(cqnc.r, conversation2.d().b());
                ekslVar22.q("Finish sending message");
            } catch (ajlf e7) {
                e = e7;
                vvwVar2 = vvwVar6;
                conversation2 = r8;
                ((eksl) ((eksl) a.j()).g(e)).q("Failed to send message from sharing.");
                cujd cujdVar2222 = this.s;
                String string2222 = this.e.getString(R.string.failed_to_send_messages);
                string2222.getClass();
                cujdVar2222.a(string2222);
                afpi afpiVar2222 = (afpi) this.v.b();
                ConversationId conversationIdD2222 = conversation2.d();
                afqlVar.a = null;
                afqlVar.j = null;
                afqlVar.b = null;
                afqlVar.c = null;
                afqlVar.d = null;
                afqlVar.e = null;
                afqlVar.f = null;
                afqlVar.k = null;
                afqlVar.l = null;
                afqlVar.i = 5;
            }
        } else {
            if (i2 != 5) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        return fctx.a;
    }
}
